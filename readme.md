# Homework19 - SauceDemo Automation

## 📋 Project Overview

This is an automated API and Web testing framework built with **RestAssured** **Cucumber**, **Selenium WebDriver**, and **Java** using **Gradle** build system. The framework tests API from [dummyapi](https://dummyapi.io/) and the login and checkout functionality of [SauceDemo](https://www.demoblaze.com/) application using the **Page Object Model (POM)** design pattern.

## 🛠 Technology Stack

- **Java**: 24
- **Gradle**: 8.14.3
- **Cucumber**: 7.18.0
- **Selenium WebDriver**: 4.15.0
- **JUnit**: 5.10.0
- **WebDriverManager**: 5.5.3 
- **AssertJ**: 3.24.2
- **RestAssured**: 5.4.0

## 🚀 Getting Started

### Prerequisites

1. **Java 24** - Install from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
2. **IntelliJ IDEA**
3. **Chrome Browser** (default)

### Setup Instructions

1. **Clone the repository:**

2. **Import in IntelliJ IDEA:**

3. **Install required plugins in IntelliJ:**

4. **Verify setup:**
   ```bash
   ./gradlew build
   ```

##  Running Tests

### Command Line Options

#### Run all tests:
```bash
./gradlew test
```

#### Run API tests:
```bash
./gradlew runUserApiTest
```

#### Run Web tests:

```bash
./gradlew WebTest
```

```bash
./gradlew cucumberTest
```

#### Run with different browsers:
```bash
# Chrome (default)
./gradlew cucumberTest

# Chrome
./gradlew cucumberTest -Dbrowser=firefox
```

#### Run in headless mode:
```bash
./gradlew cucumberTest -Dheadless=true
```

### IDE Options

#### Run from IntelliJ IDEA:
1. **Run API test**: Right-click on `UserApiTest.java` → Run 'UserApiTest'
2. **Run Web test**: Right-click on `TestRunner.java` → Run 'TestRunner'
3. **Run specific feature**: Right-click on `login.feature` → Run Feature

## 📊 Test Reports

After running tests, reports are generated in:
- **Web HTML Report**: `build/cucumber-reports/html-report/index.html`
- **API HTML Report**: `build/reports/tests/runUserApiTest/index.html`

## 🎯 Test Coverage

### Web Test Scenarios Covered:

#### ✅ Positive Test Cases:
- **Successful login** with valid credentials (Normal_Username/P@ssw0rd)
- **Successful view products on homepage** after successful login
- **Successful logout** after successful login
- **Successful navigate to different product categories** after successful login
- **add product to cart** after login
- **Home page verification** after successful login

#### ❌ Negative Test Cases:
- Login with **invalid Credentials**

#### End to End Test Case:
- Complete **end-to-end purchase flow**

### Test Credentials:
- **Username**: `Normal_Username`
- **Password**: `P@ssw0rd`
- **URL**: https://www.demoblaze.com/

### API Test Scenarios Covered:

#### ✅ Positive Test Cases:
- **Get All Users** - Should return user list
- **Get User by ID** - Should return specific user
- **Get Users with Limit** - Should return limited results
- **Create New User** - Should create user successfully
- **Get User Posts** - Should return user's posts
- **Update User** - Should update user successfully
- **Delete User** - Should delete user successfully
- **Get List of Tags** - Should return tag list

#### ❌ Negative Test Cases:
- **Get User with Invalid ID** - Should return error

### Test Credentials:
- **app-id**: `63a804408eb0cb069b57e43a`
- **URL**: https://dummyapi.io/data/v1


## 🏗 Framework Architecture

### Page Object Model (POM)
The framework uses POM design pattern with two main page classes:

- **LoginPage.java**: Handles all login page interactions
    - Elements: username field, password field, login button, error messages
    - Methods: enterUsername(), enterPassword(), clickLoginButton(), getWelcomeMessage()

- **HomePage.java**: Handles all home page interactions
    - Elements: phonesCategory, laptopsCategory, monitorsCategory
    - Methods: areProductCategoriesVisible(), areProductsDisplayed(), navigateToCart()

### Step Definitions
- **LoginStepDefinitions.java**: Maps Gherkin steps to Java methods
    - Uses WebDriver setup/teardown with @Before/@After hooks
    - Implements all step definitions for login scenarios

### Feature Files
- **login.feature**: Written in Gherkin syntax (English)
    - Background step for common setup
    - Scenarios tagged with @positive, @negative, @e2e, @smoke

## 🔧 Configuration

### Browser Configuration
Default browser is Firefox. To change:
```bash
# Firefox
./gradlew test -Dbrowser=firefox

# Chrome 
./gradlew test -Dbrowser=chrome
```

### WebDriver Management
- Uses **WebDriverManager** for automatic driver management
- No need to download and manage driver executables manually
- Supports Chrome and Firefox browsers

### Timeouts
- **Implicit Wait**: 10 seconds
- **Explicit Wait**: 10 seconds
- **Page Load Timeout**: 30 seconds

### WebDriver issues:
- Ensure Chrome/Firefox browser is installed
- Check internet connection for WebDriverManager downloads

### Test timeouts:
- Increase wait times in page object classes
- Check if website is accessible
- Verify element locators are correct
