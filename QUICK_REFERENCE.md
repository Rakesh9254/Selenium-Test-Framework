# 🚀 Quick Reference Guide - Selenium Test Framework

## 📋 Project Overview
- **Name**: OrangeHRM Selenium Test Framework
- **Type**: Hybrid Automation Framework (UI + API + DB)
- **Location**: `/Users/rakesh/Desktop/Selenium-Test-Framework-main`
- **Java**: 17
- **Build Tool**: Maven
- **Testing Framework**: TestNG

---

## 🏃 Quick Start

### 1. Prerequisites
```bash
# Check Java version
java -version         # Should be 17+

# Check Maven
mvn -version          # Should be 3.6.0+
```

### 2. Run Tests
```bash
# Navigate to project
cd /Users/rakesh/Desktop/Selenium-Test-Framework-main

# Run all tests
mvn clean test

# View report
open src/test/resources/ExtentReport/ExtentReport.html
```

### 3. Check Results
- **Console Output**: Shows test pass/fail status
- **ExtentReports**: HTML report with screenshots and details
- **Logs**: Check target/surefire-reports/ for XML reports

---

## 📁 Important Files

| File | Purpose |
|------|---------|
| `pom.xml` | Maven dependencies and build config |
| `src/test/resources/testng.xml` | Test suite configuration |
| `src/main/resources/config.properties` | Application configuration |
| `src/main/java/com/orangehrm/base/BaseClass.java` | WebDriver initialization |
| `src/test/java/com/orangehrm/test/ApiTest.java` | API testing example |
| `src/test/resources/ExtentReport/ExtentReport.html` | Test report (generated) |

---

## ⚙️ Configuration

### config.properties
```properties
# Location: src/main/resources/config.properties

seleniumGrid=false                    # Local vs Grid execution
browser=chrome                        # chrome, firefox, edge
implicitWait=30                       # Implicit wait (seconds)
url_local=http://localhost/orangehrm  # Application URL
username=orangehrm_hverma             # Test credentials
password=Passw0rd@7654321
```

### testng.xml
```xml
<!-- Location: src/test/resources/testng.xml -->
<!-- Contains test suite definition with browsers and test classes -->
<!-- Parallel execution with 8 threads -->
<!-- Custom TestListener for reporting -->
```

---

## 🧪 Test Classes

| Class | Type | Browser | Status |
|-------|------|---------|--------|
| **ApiTest** | API Testing | Chrome | ✅ Working |
| **LoginPageTest** | UI Test | Firefox | ⚠️ Needs App |
| **HomePageTest** | UI Test | Firefox | ⚠️ Needs App |
| **DBVerificationTest** | DB Test | Firefox | ⚠️ Needs App |
| **DummyClass** | Demo | Edge | ⚠️ Not Installed |
| **DummyClass2** | Demo | Edge | ⚠️ Not Installed |

---

## 🔧 Common Commands

### Run Specific Test
```bash
# Run only ApiTest
mvn clean test -Dtest=ApiTest

# Run only LoginPageTest  
mvn clean test -Dtest=LoginPageTest
```

### Clean Build
```bash
# Clean and rebuild
mvn clean

# Rebuild
mvn compile
```

### Skip Tests During Build
```bash
# Build without running tests
mvn clean install -DskipTests
```

### View Test Reports
```bash
# Open HTML report in browser
open src/test/resources/ExtentReport/ExtentReport.html

# Or manually navigate to:
# /Users/rakesh/Desktop/Selenium-Test-Framework-main/src/test/resources/ExtentReport/ExtentReport.html
```

---

## 📊 Test Execution Status

### ✅ ApiTest (PASSED)
```
Endpoint: https://jsonplaceholder.typicode.com/users/1
Validations:
  ✅ Status Code = 200
  ✅ Username = "Bret"
  ✅ Email = "Sinciere@april.biz"
Duration: < 1 second
```

### ❌ Other Tests (FAILED - Application Not Running)
```
Reason: OrangeHRM application not running on localhost
Fix: Start application or update url_local in config.properties
```

---

## 🐛 Troubleshooting

### Issue: Tests Fail with "Connection Refused"
```
Fix: Start OrangeHRM application
Command: docker run -p 80:80 orangehrm_image
```

### Issue: Edge Driver Not Found
```
Fix: Remove Edge tests from testng.xml or install Edge
For macOS: brew install microsoft-edge
```

### Issue: Selenium Grid Connection Timeout
```
Fix: Set seleniumGrid=false in config.properties
Or start Selenium Grid: docker run -d -p 4444:4444 selenium/hub
```

### Issue: Report Not Generated
```
Fix: Check permissions on src/test/resources/ExtentReport/
mkdir -p src/test/resources/ExtentReport/
```

### Issue: Out of Memory
```
Fix: Increase JVM memory
export MAVEN_OPTS="-Xmx2048m -XX:MaxPermSize=512m"
```

---

## 🎯 Architecture Components

### Base Classes
- **BaseClass.java**: WebDriver initialization, setup/teardown
- **ActionDriver.java**: Reusable action methods

### Page Objects
- **LoginPage.java**: Login page elements and methods
- **HomePage.java**: Home page elements and methods

### Utilities
- **ExtentManager.java**: Report generation
- **LoggerManager.java**: Log4j2 logging
- **ApiUtility.java**: REST API operations
- **DBConnection.java**: Database connectivity
- **RetryAnalyzer.java**: Test retry logic

### Listeners
- **TestListener.java**: Custom event handling

---

## 📈 Key Features

1. **Thread-Safe**: ThreadLocal for parallel execution
2. **Multi-Browser**: Chrome, Firefox, Edge support
3. **Headless Mode**: Resource-efficient execution
4. **Reporting**: ExtentReports with screenshots
5. **Logging**: Log4j2 integration
6. **API Testing**: REST Assured support
7. **DB Testing**: MySQL connector included
8. **Data-Driven**: Excel support with Apache POI
9. **CI/CD Ready**: Jenkins and Docker support
10. **Retry Logic**: Automatic retry on failure

---

## 🔐 Security Notes

- Credentials stored in `config.properties` (non-prod only)
- Passwords not hardcoded in tests
- Update credentials for production
- Consider using environment variables or vault

---

## 📞 Support

### If Tests Fail
1. Check if OrangeHRM application is running
2. Verify config.properties settings
3. Check internet connectivity (for API tests)
4. Review ExtentReports HTML for details
5. Check logs in target/surefire-reports/

### For Setup Issues
1. Verify Java 17+ installed
2. Verify Maven 3.6.0+ installed
3. Check network connectivity
4. Verify application credentials
5. Check browser driver availability

---

## 📚 Documentation Files

- **FRAMEWORK_ANALYSIS.md** - Detailed framework architecture
- **TEST_EXECUTION_REPORT.md** - Complete execution report
- **README.md** (this file) - Quick reference guide

---

## ✅ Checklist Before Running

- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] Internet connectivity
- [ ] OrangeHRM application running (for UI tests)
- [ ] config.properties reviewed
- [ ] testng.xml reviewed
- [ ] Sufficient disk space for reports

---

## 🎓 Learning Resources

### POM Pattern
- Page Object Model separates test logic from UI elements
- Located in: `src/main/java/com/orangehrm/pages/`

### TestNG Features
- `@Test`: Mark test methods
- `@BeforeMethod`: Setup before each test
- `@AfterMethod`: Cleanup after each test
- `@DataProvider`: Data-driven testing
- `@Listeners`: Event handling

### Selenium WebDriver
- `WebDriver`: Browser automation interface
- `WebDriverWait`: Explicit waits
- `ThreadLocal`: Thread-safe variable storage

---

## 🚀 Next Steps

1. ✅ Start OrangeHRM application
2. ✅ Run `mvn clean test`
3. ✅ View ExtentReports
4. ✅ Customize tests for your needs
5. ✅ Integrate with CI/CD pipeline

---

**Status**: ✅ Ready to Use  
**Last Updated**: May 1, 2026  
**Framework Version**: 0.0.1-SNAPSHOT
