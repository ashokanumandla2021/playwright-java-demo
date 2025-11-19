# Playwright Java Automation Framework

This is a robust test automation framework built using **Playwright** with **Java**, incorporating **Cucumber** for BDD, **JUnit 5** as the test runner, and **Allure** for reporting.

## Features

*   **Playwright**: Fast and reliable browser automation.
*   **Cucumber (BDD)**: Write tests in plain English using Gherkin syntax.
*   **Page Object Model (POM)**: Maintainable and reusable code structure.
*   **Configuration Management**: Easy environment switching via YAML.
*   **Logging**: Integrated SLF4J and Logback for detailed execution logs.
*   **Allure Reporting**: Comprehensive test reports with screenshots on failure.
*   **Parallel Execution**: Supported via Cucumber/JUnit 5 configuration.

## Prerequisites

*   Java JDK 17+
*   Maven 3.8+

## Installation

1.  Clone the repository:
    ```bash
    git clone https://github.com/ashokanumandla2021/playwright-java-demo.git
    ```
2.  Navigate to the project directory:
    ```bash
    cd playwright-java-demo
    ```
3.  Install dependencies:
    ```bash
    mvn clean install -DskipTests
    ```

## Configuration

Configure the test execution in `src/test/resources/config.yaml`:

```yaml
browser: chromium # Options: chromium, firefox, webkit
headless: false   # Set to true for headless mode
baseUrl: https://www.saucedemo.com/
timeout: 30000    # Default timeout in milliseconds
```

## Running Tests

Run all tests using Maven:

```bash
mvn clean test
```

## Viewing Reports

Generate and view the Allure report:

```bash
mvn allure:serve
```

## Project Structure

*   `src/test/java/com/example/playwright/pages`: Page Object classes.
*   `src/test/java/com/example/playwright/steps`: Cucumber Step Definitions.
*   `src/test/java/com/example/playwright/hooks`: Setup and Teardown logic.
*   `src/test/java/com/example/playwright/config`: Configuration management.
*   `src/test/resources/features`: Cucumber Feature files.
