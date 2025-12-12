# Travel Automation Framework

This project is an automation framework for a travel website using Java, Maven, TestNG, and Selenium. It follows the Page Object Model (POM) design pattern to ensure maintainability and scalability of the test code.

## Project Structure

```
travel-automation-framework
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── travel
│   │   │           ├── base
│   │   │           │   └── BaseTest.java
│   │   │           ├── pages
│   │   │           │   ├── HomePage.java
│   │   │           │   ├── FlightSearchPage.java
│   │   │           │   └── FlightDetailsPage.java
│   │   │           └── utils
│   │   │               └── BrowserUtils.java
│   └── test
│       ├── java
│       │   └── com
│       │       └── travel
│       │           └── tests
│       │               ├── FlightSearchTest.java
│       │               └── GoogleNavigationTest.java
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   ```

2. **Navigate to the project directory**:
   ```
   cd travel-automation-framework
   ```

3. **Install Maven dependencies**:
   ```
   mvn clean install
   ```

4. **Configure WebDriver**:
   Ensure that the appropriate WebDriver (e.g., ChromeDriver, GeckoDriver) is installed and set in your system's PATH.

## Usage

- To run the flight search tests, execute:
  ```
  mvn test -Dtest=FlightSearchTest
  ```

- To run the Google navigation tests, execute:
  ```
  mvn test -Dtest=GoogleNavigationTest
  ```

## Additional Information

- The framework is designed to be extensible. You can add more test cases and page objects as needed.
- Ensure that the travel website is accessible during test execution.
- Modify the test data in the `FlightSearchTest` class as per your requirements.

For any issues or contributions, please raise an issue or submit a pull request.