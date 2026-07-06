# 🚀 RestAssured-ServiceLayer-Framework

A robust REST API Automation Framework built using Java, Rest Assured, TestNG, and Maven following industry-standard design patterns and best practices.

This framework supports:

* User Authentication APIs
* Profile Management APIs
* Request & Response Logging
* Serialization & Deserialization
* Custom Filters & Listeners
* CI/CD using GitHub Actions

---

# 📌 Project Overview

This project automates REST APIs for:

* User Registration
* User Login
* Forgot Password
* Get User Profile
* Update User Profile

The framework is designed to be:

* Scalable
* Reusable
* Maintainable
* CI/CD Ready

---

# 🛠️ Tech Stack

| Technology       | Usage                           |
| ---------------- | ------------------------------- |
| Java 11          | Programming Language            |
| Maven            | Build Tool                      |
| Rest Assured     | API Automation                  |
| TestNG           | Test Framework                  |
| Jackson Databind | Serialization & Deserialization |
| Log4j2           | Logging                         |
| SLF4J            | Logging Facade                  |
| Apache POI       | Data Handling                   |
| Git & GitHub     | Version Control                 |
| GitHub Actions   | CI/CD Pipeline                  |

---

# 📂 Framework Features

## ✅ API Automation

* REST API Testing using Rest Assured
* CRUD API Validation
* Status Code Validation
* Response Body Validation

## ✅ Serialization & Deserialization

* Request payload creation using POJO classes
* Response mapping into Java objects

## ✅ Logging

* Request Logging
* Response Logging
* Headers Logging
* Payload Logging

## ✅ Filters

Custom Rest Assured filters for:

* Request Logging
* Response Logging
* Debugging

## ✅ TestNG Integration

* Assertions
* Test Execution
* Test Listeners
* Reporting Support

## ✅ CI/CD

* Automated execution using GitHub Actions
* Maven build integration
* Test suite execution on every push

---

# 📁 Project Structure

```bash
src
 ├── main
 │
 └── test
      ├── java
      │     ├── com.api
      │     │     ├── filters
      │     │     ├── listeners
      │     │     ├── payloads
      │     │     ├── services
      │     │     ├── tests
      │     │     └── utils
      │
      └── resources
            ├── testng.xml
            └── log4j2.xml
```

---

# 🔥 Implemented Test Scenarios

| Test Case          | Description                  |
| ------------------ | ---------------------------- |
| createAccount      | Register new user            |
| loginTest          | Login API validation         |
| loginTest1         | Alternative login validation |
| forgetPasswordTest | Forgot password API          |
| getProfileTest     | Fetch user profile           |
| verifyLogin        | Verify login response        |
| updateProfileTest  | Update profile details       |

---

# 📊 Sample Execution Output

```text
Request Payload :
{
  "username":"manishkumarkf13@gmail.com",
  "password":"8802403589"
}

Status Code : 200

Response :
{
  "token":"***",
  "type":"Bearer",
  "id":5197
}
```

---

# ▶️ How to Run the Project

## Clone Repository

```bash
git clone https://github.com/your-username/SwiftAPIautomationFramework.git
```

## Navigate to Project

```bash
cd SwiftAPIautomationFramework
```

## Run Tests

```bash
mvn clean test
```

---

# ⚙️ GitHub Actions CI/CD

This project uses GitHub Actions for Continuous Integration.

## 📄 Workflow File

Create:

```bash
.github/workflows/api-test.yml
```

Add the following configuration:

```yaml
name: API Automation Tests

on:
  push:
    branches:
      - master
  pull_request:
    branches:
      - master

jobs:
  test:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout Repository
        uses: actions/checkout@v4

      - name: Setup Java
        uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '11'

      - name: Build and Run Tests
        run: mvn clean test
```

---

# 📈 Test Execution Result

```text
Tests run: 7
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

---

# 🧪 Key Concepts Used

* Rest Assured Filters
* POJO Classes
* Serialization
* Deserialization
* Builder Design Pattern
* Logging Framework
* Authorization Token Handling
* TestNG Listeners
* Maven Surefire Plugin

---

# 🔐 Authentication Handling

Bearer token authentication is implemented for secured APIs.

```java
.header("Authorization", "Bearer " + token)
```

---



# 👨‍💻 Author

## Manish Kumar

Software Tester | API Automation Tester

### Skills

* Rest Assured
* Selenium
* Java
* TestNG
* Postman
* Maven
* GitHub Actions

---

# ⭐ Support

If you like this project, give it a ⭐ on GitHub.
