# 📦 StockGuard – Order & Inventory Management System

A REST API backend built using Java 21, Spring Boot, and MySQL to manage products, customers, orders, and inventory.

It supports automatic stock deduction during order placement, stock restoration during cancellation, input validation, and automated API testing using the Karate Framework.

---

## 🛠️ 1. Technologies Used

#### | Technology | Version | Purpose |

| Java | 21 | Backend development |

| Spring Boot | 4.2.0 | REST API development |

| Spring Web | Handle HTTP requests |

| Spring Data JPA  | Database operations |

| MySQL | 8.0 | Database |

| Maven | Maven Wrapper | Build and dependency management |

| Postman | Latest | API testing |

| Karate Framework  | Automated API testing |

| JUnit 5  | Test execution |

---

## 📂 2. Project Folder Structure

```text
StockGuard/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── [project-package]/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       ├── dto/
│   │   │       └── exception/
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       ├── java/
│       └── resources/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

### Folder Description

#### | Folder / File | Purpose |

| `controller/` | Handles incoming REST API requests. |

| `service/` | Contains application business logic. |

| `repository/` | Handles database operations. |

| `entity/` | Contains database entity classes. |

| `dto/` | Transfers request and response data. |

| `exception/` | Handles application exceptions. |

| `resources/` | Stores application configuration. |

| `application.properties` | Contains database and application settings. |

| `src/test/` | Contains automated test files. |

| `pom.xml` | Manages dependencies and build configuration. |

| `mvnw.cmd` | Runs Maven commands on Windows. |

| `README.md` | Project setup and usage instructions. |

> **Note:** The folder structure represents the described architecture. Confirm package and test folder names against the actual repository.

---

## ⚙️ 3. Prerequisites

Install the following before running the project:

- Java JDK 21
- MySQL Server 8.0
- IntelliJ IDEA (Recommended)
- Postman (For API testing)
- DBeaver or MySQL Workbench (For database management)

### Verify Java Installation

Open PowerShell and execute:

```powershell
java -version
```

---

## 📥 4. Project Setup

### Step 1 – Clone the Repository

```powershell
git clone <YOUR_REPOSITORY_URL>
```

### Step 2 – Open the Project

1. Open IntelliJ IDEA.
2. Select **File → Open**.
3. Select the StockGuard project folder.
4. Wait for Maven dependencies to load.

### Step 3 – Open the Terminal

Open the terminal in IntelliJ IDEA.

Make sure the terminal is pointing to the project root directory (the directory containing `pom.xml` and `mvnw.cmd`).

### Step 4 – Verify Maven Wrapper

```powershell
.\mvnw.cmd -version
```

---

## 🗄️ 5. Database Configuration

### Step 1 – Start MySQL

Open MySQL Workbench or DBeaver and connect to your MySQL server.

### Step 2 – Create the Database

Execute the following SQL command:

```sql
CREATE DATABASE stockguard_db;
```

### Step 3 – Configure Database Properties

Open:

```text
src/main/resources/application.properties
```

Update the database configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/stockguard_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

Keep the remaining existing project properties unchanged unless configuration changes are required.

> ⚠️ **Important:** Replace the username and password with your local MySQL credentials. Never commit actual passwords to GitHub.

### Step 4 – Verify Database

1. Open MySQL Workbench or DBeaver.
2. Refresh the database schemas.
3. Confirm that `stockguard_db` is available.

---

## ▶️ 6. Run the Application

Open PowerShell in the project root directory.

### Step 1 – Clean the Previous Build

```powershell
.\mvnw.cmd clean
```

### Step 2 – Build the Project

```powershell
.\mvnw.cmd install
```

This downloads required dependencies, compiles the application, and executes the configured build lifecycle.

### Step 3 – Start the Spring Boot Application ❗IMPORTANT❗

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 4 – Verify Application Startup

Check the IntelliJ terminal or PowerShell output.

Look for a message similar to:

```text
Started StockGuardApplication
```

> The exact application class name may differ.

### Step 5 – Access the Application

Default Spring Boot URL (if no custom port is configured):

```text
http://localhost:8080
```

Use the actual API endpoint paths documented in the next section.

### Stop the Application

Press:

```text
Ctrl + C
```

in the terminal running the application.

---

## 🔗 7. API Testing Using Postman

### Step 1 – Open Postman

Create a new HTTP request.

### Step 2 – Use the Application Base URL

```text
http://localhost:8080
```

### Step 3 – Test the API Endpoints

The following are the documented API modules:

| Module | Base Endpoint | Purpose |
|---|---|---|
| Products | `/api/products` | Product CRUD operations |
| Customers | `/api/customers` | Customer registration and lookup |
| Orders | `/api/orders` | Order placement and cancellation |

> **Note:** Use the actual HTTP methods and endpoint mappings defined in the controller classes.

### Step 4 – Verify API Responses

Check the response status and JSON body in Postman.

**Common HTTP Status Codes**

| Status Code | Meaning |

| `200` | Request successful |

| `201` | Resource created |

| `400` | Invalid request or validation failure |

| `404` | Resource not found |

| `500` | Internal server error |

---

## 🧪 8. Run Automated Tests – Karate Framework

Karate tests are used to verify API functionality automatically.

### Step 1 – Open the Project Terminal

Make sure you are in the project root directory.

### Step 2 – Execute Automated Tests

```powershell
.\mvnw.cmd test
```

### Step 3 – Check Test Execution

After execution, review the terminal output.

- **BUILD SUCCESS** – Maven build completed successfully.
- **BUILD FAILURE** – One or more build or test steps failed.

Check the test summary to identify passed and failed test cases.

### Run an Individual Test ❗IMPORTANT❗

Use the following command if the project uses the standard Maven Surefire JUnit test naming and configuration:

```powershell
.\mvnw.cmd -Dtest=YourTestRunnerClassName test
```

Replace `YourTestRunnerClassName` with the actual Karate test runner class name.

---

## 📊 9. View Test Reports

After running automated tests, check the generated reports.

### Default Maven Surefire Report Location

```text
target/
└── surefire-reports/
    ├── TEST-*.xml
    └── *.txt
```

These files are generated when Maven Surefire executes the tests.

### View Reports

1. Open the StockGuard project folder.
2. Navigate to `target/surefire-reports/`.
3. Open the `.txt` files to inspect test execution details.
4. Open the XML files for structured test results.

> **Note:** Karate HTML report locations depend on the Karate version and runner configuration. Check the actual test configuration before documenting a specific HTML report path.

---

## ⚠️ 10. Common Errors and Solutions

#### | Problem | Possible Solution |

| MySQL connection failed | Check whether MySQL Server is running. |

| Access denied for MySQL user | Verify database username and password. |

| Database not found | Create `stockguard_db` in MySQL. |

| Port 8080 already in use | Stop the application using that port or configure another port. |

| Maven build failure | Verify Java 21 and Maven dependencies. |

| Application startup failure | Check the terminal error messages and database connection. |

| Karate test failure | Review test output, runner configuration, and API responses. |

---

## ⚡ 11. Quick Command Reference

Run these commands from the project root directory using Windows PowerShell.

#### | Task | Command |
| Check Java version | `java -version` |

| Check Maven Wrapper | `.\mvnw.cmd -version` |

| Clean project | `.\mvnw.cmd clean` |

| Build project | `.\mvnw.cmd install` |

| Run application | `.\mvnw.cmd spring-boot:run` |

| Run automated tests | `.\mvnw.cmd test` |

| Run individual test | `.\mvnw.cmd -Dtest=YourTestRunnerClassName test` |

---

## 🎯 StockGuard – Order & Inventory Management System

Built with **Java 21, Spring Boot, MySQL, and Karate Framework**.
