<div align="center">

# 🛒 Selenium E-Commerce Automation Framework

**A Java-based web UI automation testing framework built with Selenium WebDriver, TestNG, and Maven following the Page Object Model (POM) pattern.**

[![Java 17](https://img.shields.io/badge/Java-17-orange?logo=openjdk)](https://www.oracle.com/java/)
[![Selenium 4](https://img.shields.io/badge/Selenium-4-green?logo=selenium)](https://www.selenium.dev/)
[![TestNG 7](https://img.shields.io/badge/TestNG-7-red)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-Build%20Tool-blue?logo=apachemaven)](https://maven.apache.org/)
[![Automation Testing](https://img.shields.io/badge/Automation-Testing-brightgreen)](#test-coverage)
[![Status](https://img.shields.io/badge/Status-Active-success)](#)

</div>

---

## 📌 Project Overview

The **Selenium E-Commerce Automation Framework** automates and validates core user workflows on [SauceDemo](https://www.saucedemo.com/), from user authentication through cart management and checkout. Built with **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**, it uses the **Page Object Model (POM)** to keep locators, page actions, and test assertions clean and maintainable.

### 🎯 Project Objectives

- Automate critical e-commerce user journeys end-to-end.
- Verify functional behavior and UI state transitions with structured assertions.
- Maintain reusable page objects, driver setup, and configuration utilities.
- Generate clear execution reports with automatic failure screenshots.

---

## 🛠️ Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Java 17** | Core programming language |
| **Selenium WebDriver** | Browser automation and element interaction |
| **TestNG** | Test orchestration, suite execution, and assertions |
| **Maven** | Dependency management and build lifecycle |
| **WebDriverManager** | Automated browser driver setup |
| **ExtentReports** | Interactive HTML test execution reporting |
| **Page Object Model (POM)** | Maintainable UI abstraction and test design pattern |
| **Git & GitHub** | Version control and repository hosting |

---

## ✨ Key Features

- **Page Object Model (POM):** Separates page locators and actions (`LoginPage`, `ProductsPage`, `CartPage`, `CheckoutPage`) from test classes.
- **End-to-End E-Commerce Coverage:** Automates authentication, product listing/sorting, cart updates, and checkout flows.
- **TestNG Suite Management:** Organizes test execution via `testng.xml` with lifecycle hooks and assertions.
- **Explicit Waits:** Improves element synchronization and reduces flakiness caused by dynamic UI updates.
- **ExtentReports Integration:** Produces rich HTML reports summarizing pass/fail status and execution details.
- **Automatic Failure Screenshots:** Captures browser screenshots on test failures and embeds them into the ExtentReport entry.
- **Centralized Configuration:** Reads target URL, browser type, and wait timeouts from `config.properties`.
- **Reusable `DriverFactory`:** Encapsulates WebDriver creation and teardown independently of test logic.

---

## 🧪 Test Coverage

The suite currently covers **12 automated test cases** across four functional modules:

| Module | Automated Scenarios |
| :--- | :--- |
| 🔐 **Login** | Valid user authentication and access to inventory |
| 📦 **Products** | Inventory page verification, item display, and price sorting |
| 🛒 **Shopping Cart** | Adding items, verifying cart contents, and removing items |
| 💳 **Checkout** | Checkout navigation, customer details validation, subtotal verification, and order completion |

### Latest Test Run Summary

| Total Tests | Passed | Failed | Skipped |
| :---: | :---: | :---: | :---: |
| **12** | **12** | **0** | **0** |

<details>
<summary><strong>View Maven / TestNG execution output</strong></summary>

```text
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0

[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

</details>

---

## 🏗️ Project Structure

```text
selenium-ecommerce-automation/
├── src/
│   ├── main/
│   └── test/
│       ├── java/
│       │   └── com/qaautomation/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       ├── config/
│       │       │   └── ConfigReader.java
│       │       ├── drivers/
│       │       │   └── DriverFactory.java
│       │       ├── pages/
│       │       │   ├── LoginPage.java
│       │       │   ├── ProductsPage.java
│       │       │   ├── CartPage.java
│       │       │   └── CheckoutPage.java
│       │       ├── reports/
│       │       │   └── ExtentReportManager.java
│       │       └── tests/
│       │           ├── LoginTest.java
│       │           ├── ProductsTest.java
│       │           ├── CartTest.java
│       │           └── CheckoutTest.java
│       └── resources/
│           └── config.properties
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

---

## ⚙️ Installation & Setup

### Prerequisites

- **Java JDK 17+**
- **Apache Maven**
- **Google Chrome**
- **Git**

### Run Locally

1. **Clone the repository**

   ```bash
   git clone [https://github.com/SNDulnara/selenium-ecommerce-automation.git](https://github.com/SNDulnara/selenium-ecommerce-automation.git)
   ```

2. **Move into the project folder**

   ```bash
   cd selenium-ecommerce-automation
   ```

3. **Execute the test suite**

   ```bash
   mvn clean test
   ```

---

## ⚙️ Configuration

Update environment settings in `src/test/resources/config.properties` without changing test code:

```properties
# Application Configuration
baseUrl=[https://www.saucedemo.com/](https://www.saucedemo.com/)

# Browser Configuration
browser=chrome

# Wait Configuration
implicitWait=10
explicitWait=10
```

---

## 📊 Test Reporting & Failure Screenshots

- **HTML Report:** Generated after test runs at `test-output/ExtentReport.html`, showing test statuses, logs, and failure stack traces.
- **Failure Screenshots:** On a test failure, a screenshot is saved to `test-output/screenshots/` and attached directly to the corresponding test in `ExtentReport.html`.

> **Note:** Both `test-output/ExtentReport.html` and `test-output/screenshots/` are generated locally during runs and excluded from Git via `.gitignore`.

---

## 🔑 Test Application Credentials

| Field | Value |
| :--- | :--- |
| **Target URL** | `https://www.saucedemo.com/` |
| **Username** | `standard_user` |
| **Password** | `secret_sauce` |

---

## 🚀 Future Improvements

- [ ] Add cross-browser execution support (e.g., Firefox, Edge, headless mode)
- [ ] Set up CI/CD test execution with GitHub Actions
- [ ] Introduce data-driven testing (e.g., CSV/JSON/TestNG `@DataProvider`)
- [ ] Expand negative and edge-case test coverage
- [ ] Enhance structured logging and failure diagnostics

---

## 👩‍💻 Author

**SNDulnara** — IT Undergraduate | Aspiring Software QA Engineer

- **GitHub:** [@SNDulnara](https://github.com/SNDulnara)
- **Repository:** [selenium-ecommerce-automation](https://github.com/SNDulnara/selenium-ecommerce-automation)

---

<div align="center">

Built to demonstrate practical skills in **Software Quality Assurance** and **Test Automation**.

⭐ If you find this repository helpful, consider giving it a star!

</div>
