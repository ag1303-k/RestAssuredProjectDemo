# REST Assured API Testing Framework

A comprehensive REST Assured API testing framework with TestNG, Maven, Logging, and HTML Reporting.

## Framework Architecture

This framework follows the **Service-Object Model** pattern:

```
RestAssuredProjectDemo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/apiframework/
│   │   │       ├── pojo/              # POJO classes (Data Models)
│   │   │       │   ├── User.java
│   │   │       │   ├── Address.java
│   │   │       │   └── Post.java
│   │   │       ├── services/          # Service classes (API methods)
│   │   │       │   ├── BaseService.java
│   │   │       │   ├── UserService.java
│   │   │       │   └── PostService.java
│   │   │       ├── utils/             # Utility classes
│   │   │       │   ├── ConfigReader.java
│   │   │       │   ├── ExtentReportManager.java
│   │   │       │   └── JsonUtil.java
│   │   │       └── listeners/         # TestNG listeners
│   │   │           └── TestListener.java
│   │   └── resources/
│   │       ├── config.properties      # Configuration file
│   │       └── log4j2.xml            # Logging configuration
│   └── test/
│       └── java/
│           └── com/apiframework/tests/  # Test classes
│               ├── BaseTest.java
│               ├── UserAPITest.java
│               └── PostAPITest.java
├── logs/                              # Log files
├── test-output/                       # TestNG and Extent Reports
├── testng.xml                         # TestNG suite configuration
└── pom.xml                            # Maven dependencies
```

## Technologies Used

- **Java 21** - Programming Language
- **Maven** - Build Tool & Dependency Management
- **REST Assured 5.4.0** - API Testing Library
- **TestNG 7.8.0** - Test Framework
- **Log4j2 2.22.0** - Logging Framework
- **Extent Reports 5.1.1** - HTML Reporting
- **Jackson 2.16.0** - JSON Processing

## Framework Components Explained

### 1. POJO Classes (Plain Old Java Objects)
**Location:** `src/main/java/com/apiframework/pojo/`

**Purpose:** Represent the data structure of API requests and responses.

**Example:**
```java
User user = new User();
user.setName("John Doe");
user.setEmail("john@example.com");
```

### 2. Service Classes
**Location:** `src/main/java/com/apiframework/services/`

**Purpose:** Contains reusable API methods (GET, POST, PUT, DELETE).

**Example:**
```java
UserService userService = new UserService();
Response response = userService.getUserById(1);
```

### 3. Test Classes
**Location:** `src/test/java/com/apiframework/tests/`

**Purpose:** Contains actual test cases with assertions.

**Example:**
```java
@Test
public void testGetAllUsers() {
    Response response = userService.getAllUsers();
    Assert.assertEquals(response.getStatusCode(), 200);
}
```

### 4. Utilities
- **ConfigReader:** Reads configuration from properties file
- **ExtentReportManager:** Manages HTML report generation
- **JsonUtil:** JSON serialization/deserialization

### 5. Listeners
- **TestListener:** Captures test execution events and generates reports

## How to Run Tests

### Prerequisites
- Java 21 or higher
- Maven 3.6+

### Step 1: Install Dependencies
```bash
mvn clean install
```

### Step 2: Run Tests via TestNG XML
```bash
mvn test
```

### Step 3: Run Specific Test Class
```bash
mvn test -Dtest=UserAPITest
```

### Step 4: View Reports
After execution, reports will be generated at:
- **Extent HTML Report:** `test-output/ExtentReports/API_Test_Report_<timestamp>.html`
- **TestNG Report:** `test-output/index.html`
- **Logs:** `logs/automation.log`
