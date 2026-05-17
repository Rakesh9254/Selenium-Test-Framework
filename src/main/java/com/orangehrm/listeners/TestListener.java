package com.orangehrm.listeners;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import org.openqa.selenium.WebDriver;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class TestListener implements ITestListener, IAnnotationTransformer {

	@Override
	public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
		annotation.setRetryAnalyzer(RetryAnalyzer.class);
	}

	// Triggered when a test starts
	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		// Start logging in Extent Reports
		ExtentManager.startTest(testName);
		ExtentManager.logStep("Test Started: " + testName);
	}

	// Triggered when a Test succeeds
	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		try {
			if (!isApiTest(result)) {
				logUiResult(result, testName, true);
			} else {
				ExtentManager.logStepValidationForAPI("Test End: " + testName + " - ✔ Test Passed");
			}
		} finally {
			if (!isApiTest(result)) {
				BaseClass.closeDriver();
			}
		}
	}

	// Triggered when a Test Fails
	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		String failureMessage = result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown failure";
		try {
			ExtentManager.logStep(failureMessage);
			if (!isApiTest(result)) {
				logUiResult(result, testName, false);
			} else {
				ExtentManager.logFailureAPI("Test End: " + testName + " - ❌ Test Failed");
			}
		} finally {
			if (!isApiTest(result)) {
				BaseClass.closeDriver();
			}
		}
	}

	// Triggered when a Test skips
	@Override
	public void onTestSkipped(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		try {
			ExtentManager.logSkip("Test Skipped " + testName);
		} finally {
			if (!isApiTest(result)) {
				BaseClass.closeDriver();
			}
		}
	}

	private boolean isApiTest(ITestResult result) {
		return result.getTestClass().getName().toLowerCase().contains("api");
	}

	private void logUiResult(ITestResult result, String testName, boolean passed) {
		WebDriver webDriver = BaseClass.getDriverIfPresent();
		if (webDriver == null) {
			ExtentManager.logStep("Test End: " + testName + (passed ? " - ✔ Test Passed" : " - ❌ Test Failed"));
			return;
		}
		if (passed) {
			ExtentManager.logStepWithScreenshot(webDriver, "Test Passed Successfully!",
					"Test End: " + testName + " - ✔ Test Passed");
		} else {
			ExtentManager.logFailure(webDriver, "Test Failed!", "Test End: " + testName + " - ❌ Test Failed");
		}
	}

	// Triggered when a suite Starts
	@Override
	public void onStart(ITestContext context) {
		// Initialize the Extent Reports
		ExtentManager.getReporter();
	}

	// Triggered when the suite ends
	@Override
	public void onFinish(ITestContext context) {
		// Flush the Extent Reports
		ExtentManager.endTest();

	}

}
