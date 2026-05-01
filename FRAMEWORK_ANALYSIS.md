# Selenium Test Framework Analysis

## Project Overview
**Project Name**: OrangeHRM Selenium Test Framework  
**Location**: /Users/rakesh/Desktop/Selenium-Test-Framework-main  
**Framework Type**: Hybrid Test Automation Framework  
**Language**: Java  
**Testing Framework**: TestNG  
**Reporting**: ExtentReports 5.1.2  

---

## 📁 Project Structure

```
Selenium-Test-Framework-main/
├── src/
│   ├── main/java/com/orangehrm/
│   │   ├── base/
│   │   │   └── BaseClass.java              (Base setup/teardown, WebDriver initialization)
│   │   ├── actiondriver/
│   │   │   └── ActionDriver.java           (Reusable actions - click, type, wait, etc.)
│   │   ├── pages/
│   │   │   ├── LoginPage.java              (Login page object model)
│   │   │   └── HomePage.java               (Home page object model)
│   │   ├── utilities/
│   │   │   ├── LoggerManager.java          (Log4j2 logging setup)
│   │   │   ├── ExtentManager.java          (ExtentReports configuration)
│   │   │   ├── ApiUtility.java             (REST API utility methods)
│   │   │   ├── ExcelReaderUtility.java     (Excel data handling)
│   │   │   ├── DBConnection.java           (Database connectivity)
│   │   │   ├── DataProviders.java          (TestNG data providers)
│   │   │   └── RetryAnalyzer.java          (Test retry logic)
│   │   └── listeners/
│   │       └── TestListener.java           (Custom TestNG listener)
│   ├── test/java/com/orangehrm/test/
│   │   ├── ApiTest.java                    (API testing - REST endpoints)
│   │   ├── LoginPageTest.java              (Login functionality tests)
│   │   ├── HomePageTest.java               (Home page functionality tests)
│   │   ├── DBVerificationTest.java         (Database verification tests)
│   │   ├── DummyClass.java                 (Placeholder test class)
│   │   └── DummyClass2.java                (Placeholder test class)
│   └── test/resources/
│       ├── testng.xml                      (TestNG configuration - suite definition)
│       ├── testdata/                       (Excel test data files)
│       └── ExtentReport/                   (Generated HTML reports)
├── src/main/resources/
│   └── config.properties                   (Application configuration)
├── pom.xml                                 (Maven dependencies)
├── Jenkinsfile                             (CI/CD pipeline configuration)
└── docker/                                 (Docker configuration)
```

---

## 🛠️ Tech Stack

### Core Testing
- **Selenium WebDriver**: 4.27.0
- **TestNG**: 7.10.2
- **Java**: 17

### Reporting & Logging
- **ExtentReports**: 5.1.2
- **Apache Log4j2**: 2.24.3

### Data Handling
- **Apache POI**: 5.4.0 (Excel operations)
- **MySQL Connector**: 9.1.0

### API Testing
- **REST Assured**: 5.5.0

### Utilities
- **Commons IO**: 2.18.0

---

## 🏗️ Architecture & Design Patterns

### 1. **Page Object Model (POM)**
- **LoginPage.java**: Login page elements and methods
- **HomePage.java**: Home page elements and methods
- Centralized element locators and interactions

### 2. **Base Class Pattern**
- **BaseClass.java**: Common setup/teardown for all tests
- Thread-safe WebDriver management using ThreadLocal
- Browser initialization (Chrome, Firefox, Edge)
- Headless & Selenium Grid support

### 3. **Action Driver Pattern**
- **ActionDriver.java**: Reusable action methods
- Common operations: click, sendKeys, wait, scroll, etc.
- Reduces code duplication

### 4. **Listener Pattern**
- **TestListener.java**: Custom TestNG listener
- Captures test start/end events
- Integrates with ExtentReports

### 5. **Utility Classes**
- **LoggerManager**: Log4j2 configuration
- **ExtentManager**: Report generation
- **ApiUtility**: REST API operations
- **DBConnection**: Database connectivity

---

## 📋 Test Configuration (testng.xml)

### Suite Structure
```
OrangeHRMSuite (parallel="tests", thread-count="8")
├── OrangeHRMTest_chrome
│   └── ApiTest.java
├── OrangeHRMTest_edge
│   ├── DummyClass.java
│   └── DummyClass2.java
└── OrangeHRMTest_firefox
    ├── DBVerificationTest.java
    ├── LoginPageTest.java
    └── HomePageTest.java
```

### Features
- **Parallel Execution**: Tests run in parallel across 8 threads
- **Multi-Browser**: Chrome, Edge, Firefox
- **Custom Listener**: TestListener integration

---

## ⚙️ Key Configuration (config.properties)

```
seleniumGrid=true                    # Enable/disable Selenium Grid
gridURL=http://localhost:4444/wd/hub # Grid URL
url_local=http://localhost/orangehrm  # Local URL
url_grid=http://host.docker.internal  # Docker URL
browser=chrome                        # Default browser
username=orangehrm_hverma            # Test credentials
password=Passw0rd@7654321
implicitWait=30                       # Implicit wait in seconds
explicitWait=30                       # Explicit wait in seconds
```

---

## 📊 Test Classes Analysis

### 1. **ApiTest.java** ✅
- **Purpose**: API endpoint testing
- **Endpoint**: https://jsonplaceholder.typicode.com/users/1
- **Validations**:
  - Status code = 200
  - Username = "Bret"
  - Email = "Sincere@april.biz"
- **Features**:
  - SoftAssert for multiple validations
  - ExtentReports logging
  - REST API verification

### 2. **LoginPageTest.java**
- **Purpose**: Login functionality verification
- **Tests**: User authentication flow

### 3. **HomePageTest.java**
- **Purpose**: Home page functionality
- **Tests**: Post-login operations

### 4. **DBVerificationTest.java**
- **Purpose**: Database verification
- **Tests**: Data integrity checks

### 5. **DummyClass.java & DummyClass2.java**
- **Purpose**: Placeholder tests for demonstration

---

## 🔍 Utility Classes Overview

### ApiUtility.java
```java
- sendGetRequest(endpoint)           // Send GET request
- sendPostRequest(endpoint, payload) // Send POST request
- validateStatusCode(response, code) // Check HTTP status
- getJsonValue(response, key)        // Extract JSON values
```

### ExtentManager.java
```java
- getReporter()                      // Initialize extent report
- startTest(testName)                // Start test
- endTest()                          // End test
- logStep(message)                   // Info logging
- logStepValidationForAPI(message)   // Pass with API context
- logFailureAPI(message)             // Fail with API context
- attachScreenshot(driver, message)  // Capture screenshot
```

### BaseClass.java
```java
- loadConfig()                       // Load config.properties
- setup(browser)                     // Initialize WebDriver
- launchBrowser(browser)             // Browser setup (local/grid)
- configureBrowser()                 // Apply settings
- tearDown()                         // Cleanup
- getDriver()                        // Thread-safe driver getter
- getActionDriver()                  // Thread-safe action driver
```

---

## 🎯 Key Features

### ✅ Thread Safety
- ThreadLocal<WebDriver> for parallel execution
- ThreadLocal<ActionDriver> for thread isolation
- ThreadLocal<SoftAssert> for assertion isolation

### ✅ Multi-Browser Support
- Chrome (headless)
- Firefox (headless)
- Edge (headless)
- Selenium Grid support

### ✅ Parallel Execution
- 8 parallel threads configured
- Independent test instances
- No resource conflicts

### ✅ Reporting
- ExtentReports with Spark reporter
- Dark theme
- Screenshot attachments
- Pass/Fail/Skip logging

### ✅ Logging
- Log4j2 integration
- Multiple log levels (Info, Error, Debug, Warning)
- File and console output

### ✅ Retry Logic
- RetryAnalyzer for flaky tests
- Configurable retry attempts

### ✅ CI/CD Ready
- Jenkins support (Jenkinsfile included)
- Docker support
- Maven-based build

---

## 🚀 How to Run

### Prerequisites
1. Java 17+ installed
2. Maven installed
3. Optional: Selenium Grid running (if seleniumGrid=true)

### Run All Tests
```bash
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main
mvn clean test
```

### Run Specific Test
```bash
mvn clean test -Dtest=ApiTest
```

### Run with Different Config
```bash
mvn clean test -DseleniumGrid=false
```

### View Report
```
Open: src/test/resources/ExtentReport/ExtentReport.html
```

---

## 📊 Expected Test Results

### ApiTest.java
- **Browser**: Chrome (headless)
- **Validations**: 3 (Status Code, Username, Email)
- **Expected Result**: PASS
- **Report Location**: ExtentReports HTML

### LoginPageTest.java, HomePageTest.java, DBVerificationTest.java
- **Browser**: Firefox (headless)
- **Expected Result**: PASS/FAIL based on implementation
- **Report Location**: ExtentReports HTML

---

## 🔐 Security Features

### Credentials Management
- Stored in config.properties
- Can be overridden via environment variables
- Not hardcoded in test files

### Secure Headless Execution
- No GUI exposure
- CI/CD friendly
- Resource-efficient

---

## 🎓 Best Practices Implemented

1. **DRY Principle**: Reusable actions in ActionDriver
2. **POM**: Separated page logic from test logic
3. **Base Class**: Common setup/teardown centralized
4. **Thread Safety**: ThreadLocal for parallel execution
5. **Logging**: Comprehensive logging for debugging
6. **Reporting**: Visual reports with screenshots
7. **Data Driven**: DataProviders for test data
8. **CI/CD Ready**: Jenkins and Docker support
9. **Retry Logic**: Automatic retry for flaky tests
10. **Multi-Browser**: Cross-browser testing support

---

## 📝 Execution Notes

### Selenium Grid Configuration
- **Status**: Currently ENABLED (seleniumGrid=true)
- **URL**: http://localhost:4444/wd/hub
- **Docker URL**: http://host.docker.internal/orangehrm
- **Note**: For local execution, set seleniumGrid=false

### Threading
- **Parallel Tests**: 8 threads
- **Browser**: Chrome (primary), Firefox, Edge
- **Headless Mode**: Enabled for all browsers

### Report Generation
- **Location**: src/test/resources/ExtentReport/ExtentReport.html
- **Theme**: Dark
- **Features**: Screenshots, pass/fail status, timing

---

## 🔧 Potential Issues & Solutions

### Issue: Grid Connection Timeout
**Solution**: Set `seleniumGrid=false` in config.properties

### Issue: WebDriver Not Initialized
**Solution**: Ensure @BeforeMethod setup() is called before tests

### Issue: Report Not Generated
**Solution**: Check ExtentReport directory permissions

### Issue: Headless Mode Issues
**Solution**: Add `--no-sandbox` and `--disable-dev-shm-usage`

---

## 📌 Files Modified/Created

- ✅ Analysis Document (THIS FILE)
- ✅ Ready for execution

---

**Status**: ✅ Analysis Complete | Ready to Run Tests
**Last Updated**: May 1, 2026
