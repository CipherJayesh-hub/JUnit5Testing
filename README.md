# JUnit 5 Testing Practice 🚀

This repository contains **practical JUnit 5 test cases written in Java**, covering core to advanced testing concepts.  
It is designed for **learning, revision, and interview preparation**.

---

## 📌 Project Objective
- Practice JUnit 5 annotations with real logic
- Write clean, maintainable unit tests
- Understand exception, parameterized, and conditional testing
- Build a GitHub portfolio for Java testing skills

---

## 🧪 Technologies Used
- Java (JDK 8+)
- JUnit 5 (Jupiter)
- Maven
- IntelliJ IDEA
- Git & GitHub

---

## 📂 Project Structure
JUnit5Testing/
 ├── pom.xml        
 ├── src/
 │   ├── main/java/com/Assertion/
 │   └── test/java/com/Assertion/
 ├── .gitignore
 └── README.md

---

## ✅ JUnit 5 Concepts Covered

### 🔹 Basic
- `@Test`
- `@BeforeEach`
- `@AfterEach`
- Assertions:
  - `assertEquals`
  - `assertTrue`
  - `assertFalse`
  - `assertArrayEquals`

### 🔹 Exception & Performance
- `assertThrows`
- `assertTimeout`

### 🔹 Advanced
- `@ParameterizedTest`
- `@ValueSource`
- `@CsvSource`
- `@Nested`
- `@Disabled`
- `@RepeatedTest`
- `@TestMethodOrder`
- Conditional execution:
  - `Assumptions`
  - OS / JRE based execution

---

## 🧩 Implemented Test Scenarios
- Calculator operations testing
- String utility validation
- Exception handling (division by zero)
- Array sorting verification
- Login & authentication scenarios
- Bank account operations
- Fake dependency testing
- Mini login use-case with multiple JUnit features

---

## ▶️ How to Run Tests

### Using IntelliJ IDEA
1. Right-click on `src/test/java`
2. Select **Run All Tests**

### Using Maven
```bash
mvn test
