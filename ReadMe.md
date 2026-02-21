

SauceDemo BDD Automation Framework

**QA Automation Engineer – Take Home Assignment**

---

Overview

This repository contains a scalable BDD automation framework designed to validate core user flows of:

👉 [https://www.saucedemo.com/](https://www.saucedemo.com/)

The framework focuses on:

* Clean architecture and separation of concerns
* Stable locator strategy
* Explicit wait handling to prevent flakiness
* Config-driven execution
* Screenshot on failure
* Structured test data handling
* Database validation integration design
* Clean, maintainable, and scalable code

---

# 🏗 Framework Structure

```
/features     → Gherkin .feature files
/steps        → Step definitions (no locators)
/pages        → Page Objects (locators + actions)
/support      → Driver factory, Hooks, DB utility, Wait logic
/utils        → Config reader, Data manager
/config       → Environment configuration
/testdata     → JSON-based test data (users, checkout info)
/runner       → Test execution runner
```

---

# ⚙️ Tech Stack

* Java
* Selenium 4
* Cucumber (BDD)
* TestNG
* Maven
* Extent Reports
* Log4j2

---

# 🚀 Setup Instructions

## 1️⃣ Clone the Repository

```
git clone <repository_url>
```

---

## 2️⃣ Install Dependencies

```
mvn clean install
```

---

## 3️⃣ Run Tests

```
mvn test
```

Or run `TestRunner.java` from your IDE.

---

# 🌍 Configuration

Configuration is controlled via:

`src/test/resources/config.properties`

Example:

```
url=https://www.saucedemo.com/
browser=chrome
headless=false

db.url=jdbc:mysql://localhost:3306/testdb
db.user=testuser
db.password=testpassword
```

### Change Browser

```
browser=chrome | firefox | edge
```

### Run in Headless Mode

```
headless=true
```

---

# 📂 Test Data Strategy

All user and checkout data is externalized in:

```
/testdata/users.json
```

Data is dynamically loaded using a centralized `DataManager`.

Benefits:

* No hard-coded credentials
* Easy fixture maintenance
* Supports environment-based data switching

---

# 🧪 Implemented BDD Scenarios

---

## 1️⃣ Happy Path – End-to-End Purchase

**Flow:**

Login → Add Product → Cart → Checkout → Order Complete

**Validations:**

* Products page visible after login
* Cart badge updates correctly
* Checkout complete page visible

---

## 2️⃣ Negative Scenario – Invalid Login

**Validations:**

* Authentication error message displayed
* User remains on login page

---

# 🎯 Locator Strategy for Adding “Sauce Labs Backpack”

## ✅ Primary Robust Strategy (Implemented)

```java
By.xpath("//div[@class='inventory_item_name' and text()='Sauce Labs Backpack']")
```

This locator:

* Uses stable business attribute (product name)
* Does not depend on DOM index
* Is resilient to layout changes
* Avoids brittle chained XPath
* Ensures correct product selection even if order changes

The locator is then scoped to the corresponding "Add to Cart" button within the same product container.

---

## ⚠ Preferred Fallback Strategy

If available, this is stronger:

```java
By.cssSelector("button[data-test='add-to-cart-sauce-labs-backpack']")
```

Why this is ideal:

* Test-friendly attribute
* Independent from layout changes
* More stable than text-based locators

---

## ❌ Strategies Avoided

* Index-based locators
  `(//button[@class='btn'])[1]`

* Absolute XPaths

* Deep DOM traversal chains

These approaches are brittle and prone to failure after UI changes.

---

# ⏱ Wait Strategy & Test Stability

The framework uses centralized explicit waits in `BasePage`.

Key principles:

* No hard-coded sleeps
* Wait for visibility before assertions
* Wait for element to be clickable before clicking
* Retry logic implemented for DB consistency

This prevents race conditions and reduces flakiness.

---

# 🗃 Database Validation Integration

Although SauceDemo does not provide DB access, a production-ready DB utility is implemented to demonstrate integration design.

---

## 📦 DB Utility Features

* Config-driven DB connection
* Proper error handling
* Try-with-resources (automatic cleanup)
* Query and Update execution
* Retry mechanism for eventual consistency

---

## 🧠 UI + DB Validation Example (Pseudocode)

```java
String orderId = checkoutCompletePage.getOrderId();

String query = "SELECT status FROM orders WHERE order_id = '" + orderId + "'";

List<List<String>> result =
    DbUtils.executeQueryWithRetry(query, 3, 2000);

Assert.assertEquals(result.get(0).get(0), "COMPLETED");
```

---

## 🔁 Handling Eventual Consistency

If DB updates are asynchronous:

* Retry up to 3 times
* Small polling interval
* Fail gracefully after timeout

---

## 🧪 Isolation Strategy

* Unique identifiers per test execution
* Targeted DB cleanup query
* No cross-test dependency

---

# 📊 Reporting

The framework generates:

* Cucumber HTML Report → `/target/`
* Extent HTML Report → `/reports/`
* Screenshots on failure (embedded + stored locally)

---

# 🛠 Engineering Design Decisions

---

## 1️⃣ Why This Framework Structure?

* Strict separation of concerns
* Scalable for large suites
* Centralized utilities
* Clean maintainability
* Encourages reuse and modularity

---

## 2️⃣ How Does the Wait Strategy Prevent Flakiness?

* Explicit wait before interaction
* Eliminates timing dependency
* Ensures DOM readiness before actions
* Avoids brittle Thread.sleep()

---

## 3️⃣ How Does Locator Strategy Improve Stability?

* Business-driven identifiers (text/data-test)
* Avoids positional dependency
* Resistant to DOM reorder
* Minimal reliance on styling attributes

---

## 4️⃣ How Would This Scale to 50+ Scenarios?

* Reusable Page Objects
* Common Step libraries
* Tag-based execution (@smoke, @regression)
* ThreadLocal driver for parallel execution
* Environment-based data fixtures
* Modular test data architecture


