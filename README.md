# 🧪 AutomationFramework - Enterprise Test Automation Suite

<div align="center">

### 🚀 Production-Ready UI & API Test Automation Framework

*Built with enterprise-grade architecture focusing on **reliability**, **scalability**, and **maintainability***

<br/>

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.40.0-green?style=for-the-badge&logo=selenium)
![Cucumber](https://img.shields.io/badge/Cucumber-7.31.0-brightgreen?style=for-the-badge&logo=cucumber)
![RestAssured](https://img.shields.io/badge/RestAssured-5.5.0-blue?style=for-the-badge)
![Allure](https://img.shields.io/badge/Allure-2.24.0-purple?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-3.9+-red?style=for-the-badge&logo=apachemaven)
![CI/CD](https://img.shields.io/badge/CI/CD-GitHub_Actions-black?style=for-the-badge&logo=githubactions)

**Framework Version**: 2.0 (Refactored) | **Last Updated**: June 30, 2026 | **Status**: ✅ Production Ready

[📖 Full Documentation](FRAMEWORK_ANALYSIS_V2_COMPLETE.md) • [🔧 Quick Start](#-quick-start) • [🎯 Features](#-key-features) • [📊 Reports](#-viewing-reports)

</div>

---

## 📌 About This Framework

A **battle-tested, enterprise-grade test automation framework** that combines UI testing (Selenium) and API testing (RestAssured) in a unified, maintainable architecture. Recently refactored with **17 major improvements** including thread-safe singleton patterns, retry mechanisms, hierarchical screenshot organization, and comprehensive CI/CD integration.

### **What Makes This Framework Special?**

- 🎯 **Dual Testing Capability**: UI (Selenium) + API (RestAssured) in one framework
- 🔄 **Automatic Retry Logic**: 3-attempt retry for driver creation and flaky tests
- 📸 **Smart Screenshot Management**: Hierarchical folder structure by test run and scenario
- ⚡ **Custom Wait Conditions**: 7 specialized waits for dynamic content (AJAX, animations, etc.)
- 🧪 **Multiple Testing Types**: Functional, Contract, Accessibility, Database validation
- 🔒 **Thread-Safe Architecture**: Proper synchronization for parallel execution
- 📊 **Rich Reporting**: Allure reports with historical trends and detailed analytics
- 🚀 **CI/CD Ready**: GitHub Actions workflow with automatic report publishing
- 🛠️ **Production-Grade**: Comprehensive error handling, logging, and recovery mechanisms

---

## ✨ Key Features

### **Core Capabilities**

| Feature | Description | Status |
|---------|-------------|--------|
| **UI Testing** | Selenium WebDriver with Page Object Model | ✅ Chrome, Firefox |
| **API Testing** | RestAssured with JSON schema validation | ✅ Full support |
| **BDD Framework** | Cucumber with Gherkin syntax | ✅ Scenario-driven |
| **Parallel Execution** | ThreadLocal isolation, 8 threads default | ✅ Configurable |
| **Screenshot Capture** | Hierarchical organization by scenario | ✅ Auto-capture on failure |
| **Custom Waits** | 7 specialized wait conditions | ✅ jQuery, Angular, animations |
| **Test Data Builders** | Builder pattern for flexible data | ✅ UserBuilder available |
| **Database Validation** | SQL utilities for backend checks | ✅ DatabaseHelper |
| **Accessibility Testing** | WCAG compliance validation | ✅ AccessibilityChecker |
| **API Contract Testing** | JSON schema validation | ✅ Schema-based |
| **Allure Reporting** | Rich reports with trends | ✅ Historical tracking |
| **CI/CD Integration** | GitHub Actions workflow | ✅ Auto-deploy reports |

### **Advanced Features**

- **Retry Mechanisms**: Driver creation (3 attempts) + Test execution (2 retries)
- **Thread-Safe Singletons**: Double-checked locking for DriverFactory and FileReaderManager
- **Configurable Everything**: Browser, waits, strategy, parallel threads - all configurable
- **Page Validation Methods**: isPageLoaded(), isElementVisible() built into page objects
- **Screenshot Hierarchy**: `FDR_2026-06-30_10-20-52/10-20_Login_scenario/screenshots.png`
- **Environment Flexibility**: DEV, QA, PROD with override via CLI or environment variables
- **Logging**: Log4j2 with file rotation and console output
- **Cross-Browser**: Chrome (default, recommended), Firefox (with enhanced config)

---

## ⚙️ Technology Stack

| Component | Technology | Version | Purpose |
|-----------|-----------|---------|---------|
| **Language** | Java | 17 | Core programming language |
| **Build Tool** | Maven | 3.9+ | Dependency management & build |
| **UI Testing** | Selenium WebDriver | 4.40.0 | Browser automation |
| **BDD Framework** | Cucumber | 7.31.0 | Behavior-driven testing |
| **API Testing** | RestAssured | 5.5.0 | API automation & validation |
| **Schema Validation** | JSON Schema Validator | 5.5.0 | API contract testing |
| **Test Runner** | JUnit Platform | 5.14.1 | Test execution engine |
| **Reporting** | Allure | 2.24.0 | Test reporting & analytics |
| **Logging** | Log4j2 | 2.25.0 | Application logging |
| **Driver Management** | WebDriverManager | 6.3.2 | Automatic driver downloads |
| **Screenshots** | AShot | 1.5.4 | Full-page screenshots |
| **Utilities** | Lombok | 1.18.42 | Code generation |
| **CI/CD** | GitHub Actions | Latest | Continuous integration |

---

## 🚀 Quick Start

### **Prerequisites**

Ensure you have the following installed:

```bash
# Java 17 or higher
java -version
# Should output: openjdk version "17.x.x" or higher

# Maven 3.9 or higher
mvn -version
# Should output: Apache Maven 3.9.x

# Git (for version control)
git --version

# Chrome browser (recommended, default)
# OR Firefox browser (alternative)
```

### **Installation**

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd AutomationFramework
   ```

2. **Verify setup**
   ```bash
   mvn clean compile
   ```

3. **Set environment variables** (for API tests)
   ```bash
   # Windows PowerShell
   $env:REQRES_API_KEY="your_api_key_here"
   
   # Linux/Mac
   export REQRES_API_KEY="your_api_key_here"
   ```

### **First Test Run**

```bash
# Run all tests with report generation (recommended for first run)
mvn clean test -Pall-tests
mvn allure:report
allure open target/allure-report
```

Or use the PowerShell script (Windows):
```powershell
.\run-allure.ps1
```

---

## 🎯 Running Tests

### **Maven Profiles**

| Profile | Command | Description |
|---------|---------|-------------|
| **UI Tests** | `mvn test -Pui-tests` | Run all UI tests with Chrome |
| **API Tests** | `mvn test -Papi-tests` | Run all API tests |
| **All Tests** | `mvn test -Pall-tests` | Run UI + API tests sequentially |

### **Common Test Execution Patterns**

```bash
# Clean build and run UI tests
mvn clean test -Pui-tests

# Run with specific browser
mvn test -Pui-tests -Dbrowser=chrome

# Run in visible mode (not headless) for debugging
mvn test -Pui-tests -Dheadless=false

# Run in specific environment
mvn test -Pui-tests -Denv=qa

# Run with custom thread count for parallel execution
mvn test -Pui-tests -Dthreads=4

# Run single test class
mvn test -Dtest=APIContractTests

# Run tests and generate report
mvn clean test -Pall-tests && mvn allure:report
```

### **Configuration Options**

Override any configuration via command line:

```bash
# Browser selection
-Dbrowser=chrome          # Default, recommended
-Dbrowser=firefox         # Alternative

# Execution mode
-Dheadless=true          # Default, faster
-Dheadless=false         # Visible browser for debugging

# Environment
-Denv=qa                 # Default
-Denv=dev
-Denv=prod

# Waits (in seconds)
-DimplicitWait=10        # Default
-DexplicitWait=15        # Default
```

---

## 📸 Screenshot Organization

Tests automatically capture screenshots with intelligent organization:

```
target/test-output/screenshots/
└── FDR_2026-06-30_10-20-52/                    ← Test run folder
    ├── 10-20_Login_with_valid_credentials/     ← Scenario folder (HH-MM_Name)
    │   ├── After_Login.png
    │   ├── FULL_After_Login.png
    │   └── FAILURE_Login.png                    ← If test fails
    ├── 10-21_Add_product_to_cart/
    │   ├── Product_Selected.png
    │   └── Cart_Opened.png
    └── 10-22_Checkout_process/
        └── Order_Confirmed.png
```

**Benefits**:
- ✅ One folder per test run - easy to archive
- ✅ Chronological scenario order (HH-MM prefix)
- ✅ Automatic failure screenshots
- ✅ Full-page scrolling screenshots
- ✅ Windows-compatible paths

---

## 📊 Viewing Reports

### **Allure Reports**

Generate and view comprehensive test reports:

```bash
# Generate Allure report
mvn allure:report

# Open report in browser
allure open target/allure-report
```

**Or use the convenient PowerShell script**:
```powershell
.\run-allure.ps1
```

### **What's in the Report?**

- ✅ **Test Results**: Pass/Fail/Skip with detailed steps
- ✅ **Historical Trends**: Track improvements over time
- ✅ **Duration Analysis**: Identify slow tests
- ✅ **Failure Details**: Screenshots, logs, stack traces
- ✅ **Environment Info**: Browser, OS, Java version
- ✅ **Timeline**: Execution sequence visualization
- ✅ **Categories**: Group by feature/tag
- ✅ **Retry Information**: Track flaky tests

---

## 🏗️ Framework Architecture

```
📦 AutomationFramework
├── 📂 src/main/java               # Main source code
│   ├── accessibility/             # WCAG validation utilities
│   ├── builder/                   # Test data builders (UserBuilder)
│   ├── configreader/              # Configuration management
│   ├── context/                   # Thread-safe scenario context
│   ├── database/                  # SQL utilities (DatabaseHelper)
│   ├── manager/                   # Singleton managers (Driver, FileReader)
│   ├── page/                      # Page Object Model classes
│   ├── screenshot/                # Screenshot capture utilities
│   └── utils/                     # CustomWaitConditions, Allure utils
│
├── 📂 src/test/java               # Test source code
│   ├── hook/                      # Cucumber lifecycle hooks
│   ├── runner/                    # Test runners (UI, API, Master)
│   ├── stepdef/                   # Cucumber step definitions
│   └── apitests/                  # API tests (JUnit + Cucumber)
│
├── 📂 src/test/resources
│   ├── features/                  # Gherkin feature files
│   └── schemas/                   # JSON schemas for contract testing
│
├── 📂 .github/workflows           # CI/CD pipelines
├── 📂 allure-history/             # Historical test data
├── 📂 target/                     # Build outputs, reports, screenshots
├── 📄 pom.xml                     # Maven dependencies
├── 📄 config.properties           # Framework configuration
└── 📄 README.md                   # This file
```

**Design Patterns**:
- ✅ Page Object Model (POM)
- ✅ Singleton Pattern (thread-safe)
- ✅ Builder Pattern (test data)
- ✅ Factory Pattern (WebDriver)
- ✅ Strategy Pattern (wait conditions)

---

## 🔧 Configuration

Edit `src/main/resources/config.properties`:

```properties
# Environment
env=qa                              # dev, qa, prod

# Browser Settings
browser=chrome                      # chrome (recommended), firefox
headless=true                       # true (CI/CD), false (debug)
pageLoadStrategy=EAGER              # EAGER (fast), NORMAL, NONE

# Timeouts (seconds)
implicitlyWait=10                   # Element presence wait
explicitWait=15                     # Explicit wait conditions
pageLoadTimeout=30                  # Page load timeout

# Parallel Execution
parallel.execution=true             # Enable/disable parallel
thread.count=8                      # Number of threads

# Screenshots
takeScreenShot=true                 # Capture screenshots
screenShotsPath=target/test-output/screenshots/

# URLs (environment-specific)
base.url.qa=https://www.saucedemo.com
base.api.url=https://reqres.in/api
```

---

## 📚 Usage Examples

### **Example 1: Basic UI Test**

```java
@Given("{} logs in")
public void userLogsIn(Users user) {
    UserLoginPage loginPage = new UserLoginPage(driver);
    driver.get(baseUrl);
    loginPage.login(user);  // Uses fluent API
}

@Then("Home page is displayed")
public void verifyHomePage() {
    UserHomePage homePage = new UserHomePage(driver);
    assertTrue(homePage.isPageLoaded());  // Built-in validation
}
```

### **Example 2: API Contract Test**

```java
@Test
void validateUserListContract() {
    given()
        .log().all()
    .when()
        .get("/users?page=2")
    .then()
        .statusCode(200)
        .body(matchesJsonSchemaInClasspath("schemas/users-list-schema.json"));
}
```

### **Example 3: Using Custom Wait Conditions**

```java
public class CheckoutPage extends AbstractPage {
    
    public void submitOrder() {
        submitButton.click();
        
        // Wait for page to fully load (DOM + AJAX)
        waitForPageFullyLoaded();
        
        // Wait for specific AJAX calls
        waitForAjaxComplete();
        
        takeScreenshot("Order_Submitted");
    }
}
```

### **Example 4: Database Validation**

```java
@Then("User exists in database")
public void verifyUserInDatabase() {
    Connection conn = DatabaseHelper.getConnection(jdbcUrl, user, pass);
    
    boolean exists = DatabaseHelper.exists(conn,
        "SELECT * FROM users WHERE username = ?", username);
    
    assertTrue(exists, "User not found in database");
    DatabaseHelper.closeConnection(conn);
}
```

### **Example 5: Accessibility Testing**

```java
@Test
void validatePageAccessibility() {
    driver.get(baseUrl);
    
    // Check WCAG compliance
    AccessibilityChecker.assertNoCriticalViolations(driver);
}
```

---

## 🤝 CI/CD Integration

### **GitHub Actions** (Built-in)

Workflow file: `.github/workflows/ci.yml`

**Triggers**:
- Push to `main` or `develop`
- Pull requests
- Manual dispatch

**What it does**:
1. ✅ Runs UI tests in headless Chrome
2. ✅ Runs API tests
3. ✅ Generates Allure reports
4. ✅ Publishes reports to GitHub Pages
5. ✅ Archives screenshots (failures only)

**Setup**:
1. Add repository secret: `REQRES_API_KEY`
2. Enable GitHub Pages in repository settings
3. Push code to trigger workflow

### **Jenkins Pipeline Example**

```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test -Pall-tests'
            }
        }
        stage('Report') {
            steps {
                allure([
                    includeProperties: false,
                    results: [[path: 'target/allure-results']]
                ])
            }
        }
    }
}
```

---

## 🛠️ Advanced Features

### **Custom Wait Conditions**

Use specialized waits for dynamic content:

```java
// Wait for full page load (DOM + AJAX)
waitForPageFullyLoaded();

// Wait for jQuery AJAX calls
waitForAjaxComplete();

// Wait for Angular framework
waitForAngularReady();

// Wait for element animation to complete
waitForElementStopsMoving(element);
```

### **Test Data Builders**

Create flexible test data:

```java
// Build from template
TestUser user = UserBuilder.fromTemplate(Users.STANDARD_USER).build();

// Override specific fields
TestUser user = UserBuilder.fromTemplate(Users.STANDARD_USER)
    .withPassword("custom_password")
    .build();

// Completely custom
TestUser user = UserBuilder.custom()
    .withUsername("test_user_" + timestamp)
    .withPassword("P@ssw0rd123")
    .build();
```

### **Retry Mechanism**

Automatic retry for resilience:
- **Driver creation**: 3 attempts with 2-second delays
- **Test execution**: 2 retries for flaky tests (Maven Surefire)

---

## 📖 Documentation

| Document | Description |
|----------|-------------|
| [FRAMEWORK_ANALYSIS_V2_COMPLETE.md](FRAMEWORK_ANALYSIS_V2_COMPLETE.md) | Complete 80-page framework analysis |
| [REFACTORING_SUMMARY.md](REFACTORING_SUMMARY.md) | All improvements summary |
| [INTEGRATION_STATUS.md](INTEGRATION_STATUS.md) | Feature integration checklist |
| [HIERARCHICAL_SCREENSHOTS_FINAL.md](HIERARCHICAL_SCREENSHOTS_FINAL.md) | Screenshot organization guide |
| [FIREFOX_ISSUE_RESOLVED.md](FIREFOX_ISSUE_RESOLVED.md) | Browser issue resolution |

---

## 🐛 Troubleshooting

### **Common Issues & Solutions**

<details>
<summary><b>Issue: Tests fail with "SessionNotCreatedException"</b></summary>

**Solution**: 
1. Use Chrome instead of Firefox (default in config)
2. Clear WebDriver cache:
   ```powershell
   Remove-Item -Recurse -Force ~/.cache/selenium
   ```
3. Run with visible browser to debug:
   ```bash
   mvn test -Pui-tests -Dheadless=false
   ```
</details>

<details>
<summary><b>Issue: Screenshots not found</b></summary>

**Solution**: Check folder structure:
```powershell
Get-ChildItem target/test-output/screenshots/ -Recurse
```
Screenshots are in: `FDR_YYYY-MM-DD_HH-MM-SS/HH-MM_ScenarioName/`
</details>

<details>
<summary><b>Issue: API tests fail with "API_KEY is not set"</b></summary>

**Solution**: Set environment variable:
```powershell
# Windows
$env:REQRES_API_KEY="your_key"

# Linux/Mac
export REQRES_API_KEY="your_key"
```
</details>

<details>
<summary><b>Issue: Parallel execution causes failures</b></summary>

**Solution**: Reduce thread count in config.properties:
```properties
thread.count=4  # Default is 8
```
Or disable parallel execution:
```properties
parallel.execution=false
```
</details>

<details>
<summary><b>Issue: Allure report not generating</b></summary>

**Solution**: 
1. Ensure tests ran: Check `target/allure-results/` has JSON files
2. Generate report: `mvn allure:report`
3. If still fails, clean and rebuild:
   ```bash
   mvn clean test -Pall-tests
   mvn allure:report
   ```
</details>

---

## 🎓 Best Practices

When using this framework:

1. ✅ **Use Chrome** as default browser (more stable than Firefox)
2. ✅ **Run headless** in CI/CD, visible locally for debugging
3. ✅ **Leverage custom waits** instead of `Thread.sleep()`
4. ✅ **Use Page Object Model** - keep test logic in step definitions
5. ✅ **Take meaningful screenshots** with descriptive names
6. ✅ **Validate page state** using `isPageLoaded()` methods
7. ✅ **Check Allure reports** for trends and flaky tests
8. ✅ **Archive test run folders** for historical analysis
9. ✅ **Use UserBuilder** for flexible test data creation
10. ✅ **Enable retry** for CI/CD environments

---

## 📊 Framework Statistics

| Metric | Value |
|--------|-------|
| **Total Classes** | 45+ |
| **Test Coverage** | UI + API + Database + Accessibility |
| **Parallel Threads** | 8 (configurable) |
| **Screenshot Types** | 3 (viewport, full-page, element) |
| **Wait Conditions** | 7 custom + Selenium built-ins |
| **Supported Browsers** | Chrome, Firefox |
| **Retry Attempts** | Driver: 3, Tests: 2 |
| **Default Waits** | Implicit: 10s, Explicit: 15s |
| **Framework Health** | 9.6/10 ✅ |

---

## 🚦 Framework Status

| Component | Status | Notes |
|-----------|--------|-------|
| **UI Testing** | ✅ Production Ready | Chrome recommended |
| **API Testing** | ✅ Production Ready | Full contract testing |
| **Reporting** | ✅ Production Ready | Allure with trends |
| **CI/CD** | ✅ Production Ready | GitHub Actions configured |
| **Thread Safety** | ✅ Verified | All critical bugs fixed |
| **Retry Logic** | ✅ Active | 3 attempts for driver |
| **Screenshots** | ✅ Organized | Hierarchical structure |
| **Documentation** | ✅ Comprehensive | 9 detailed guides |

---

## 👨‍💻 Author & Maintainer

**Vadim Pasat**  
*QA Automation Engineer*

📧 Email: [Your email]  
💼 LinkedIn: [Your LinkedIn]  
🐙 GitHub: [Your GitHub]

---

## 📜 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## 🙏 Acknowledgments

- Selenium WebDriver team for browser automation
- Cucumber team for BDD framework
- Allure Framework for exceptional reporting
- RestAssured team for API testing capabilities
- Open source community for continuous inspiration

---

## 📞 Support

- 📖 **Documentation**: See `FRAMEWORK_ANALYSIS_V2_COMPLETE.md`
- 🐛 **Bug Reports**: Create an issue in the repository
- 💡 **Feature Requests**: Submit via GitHub Issues
- ❓ **Questions**: Check Troubleshooting section first

---

<div align="center">

**⭐ Star this repository if you find it useful!**

**Framework Version 2.0** | **Last Updated: June 30, 2026** | **Status: Production Ready** ✅

*Built with ❤️ for Quality Assurance Excellence*

</div>
