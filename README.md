# 🧪 IoT QA Automation Framework

A **hybrid QA automation framework** combining **RestAssured** (API testing) and **Selenium WebDriver** (UI testing) with **Cucumber BDD** and **Gherkin**, designed for IoT platform testing.

> Built by [Hajer Khaterchi](https://www.linkedin.com/in/khaterchi-hajer-825353126) — QA Engineer | ISTQB Certified

---

## 🏗️ Framework Architecture

```
iot-qa-framework/
├── src/test/
│   ├── java/com/iot/qa/
│   │   ├── api/
│   │   │   ├── runners/        # API Test Runner (TestNG + Cucumber)
│   │   │   └── steps/          # API Step Definitions (RestAssured)
│   │   ├── ui/
│   │   │   ├── pages/          # Page Object Model (POM)
│   │   │   ├── runners/        # UI Test Runner
│   │   │   └── steps/          # UI Step Definitions (Selenium)
│   │   ├── config/             # ConfigManager (centralized config)
│   │   └── utils/              # ApiClient, DriverManager
│   └── resources/
│       ├── features/
│       │   ├── api/            # Gherkin feature files – API
│       │   └── ui/             # Gherkin feature files – UI
│       └── config.properties   # Environment configuration
├── testng.xml                  # TestNG suite
└── pom.xml                     # Maven dependencies
```

---

## ⚙️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 11 |
| API Testing | RestAssured 5.x |
| UI Testing | Selenium WebDriver 4.x |
| BDD | Cucumber 7 + Gherkin |
| Test Framework | TestNG |
| Build Tool | Maven |
| Driver Management | WebDriverManager |
| Reporting | Extent Reports + Cucumber HTML |
| CI/CD Ready | Jenkins / GitHub Actions |

---

## 🚀 Getting Started

### Prerequisites
- Java 11+
- Maven 3.8+
- Chrome or Firefox browser

### Clone the repository
```bash
git clone https://github.com/haaaajer/iot-qa-framework.git
cd iot-qa-framework
```

### Run all tests
```bash
mvn test
```

### Run only API tests
```bash
mvn test -Dcucumber.filter.tags="@api"
```

### Run only UI tests
```bash
mvn test -Dcucumber.filter.tags="@ui"
```

### Run smoke tests only
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

---

## 📋 Test Coverage

### API Tests — IoT Device Management
| Tag | Scenario |
|---|---|
| `@smoke` | Retrieve list of IoT devices |
| `@smoke` | Retrieve a single device by ID |
| `@regression` | Register a new IoT device (POST) |
| `@regression` | Update an IoT device (PUT) |
| `@regression` | Delete an IoT device (DELETE) |
| `@negative` | Retrieve non-existent device (404) |

### UI Tests — IoT Dashboard
| Tag | Scenario |
|---|---|
| `@smoke` | Successful login |
| `@smoke` | Failed login with invalid credentials |
| `@regression` | View device inventory |
| `@regression` | Sort devices by name |
| `@regression` | Logout |

---

## 📊 Reports

After running tests, reports are generated in:
```
target/cucumber-reports/api-report.html
target/cucumber-reports/ui-report.html
target/extent-reports/
```

---

## 🔑 Key Design Patterns

- **Page Object Model (POM)** — UI pages are encapsulated in dedicated classes
- **Singleton ConfigManager** — centralized configuration, no hardcoded values
- **ThreadLocal DriverManager** — thread-safe for parallel execution
- **BDD Gherkin** — test scenarios readable by non-technical stakeholders
- **Tag-based execution** — `@smoke`, `@regression`, `@api`, `@ui`, `@negative`

---

## 👩‍💻 Author

**Hajer Khaterchi** — Software Quality Engineer  
📧 hajerkhaterchi93@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/khaterchi-hajer-825353126)  
🐙 [GitHub](https://github.com/haaaajer)
