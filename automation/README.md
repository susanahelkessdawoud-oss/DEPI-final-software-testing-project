# DEPI E-Commerce Playground - Selenium Automation Framework

Java + Selenium WebDriver + TestNG automation framework for
[https://ecommerce-playground.lambdatest.io/](https://ecommerce-playground.lambdatest.io/),
built as part of the DEPI Software Testing graduation project.

## Tech stack

- Java 11
- Selenium WebDriver 4.21
- TestNG 7.10
- Maven
- WebDriverManager (automatic driver binaries - no manual chromedriver/geckodriver setup)
- ExtentReports (HTML execution report with screenshots on failure)
- Page Object Model design pattern

## Project structure

```
automation/
├── pom.xml
├── testng.xml
├── .gitignore
├── src/
│   ├── main/java/
│   │   ├── base/       BaseTest (driver + report lifecycle), DriverFactory
│   │   ├── config/     ConfigReader (loads config.properties)
│   │   ├── pages/      Page Objects (HomePage, LoginPage, RegistrationPage,
│   │   │               SearchResultsPage, ProductPage, CartPage, CheckoutPage)
│   │   └── utils/      WaitUtils (explicit waits), ScreenshotUtils
│   └── test/java/
│       ├── tests/      LoginTests, RegistrationTests, SearchTests,
│       │               CartTests, CheckoutTests
│       └── listeners/  TestListener (ExtentReports + screenshot-on-fail wiring)
└── src/test/resources/config.properties
```

## How to run locally

1. Install Java 11+ and Maven.
2. From the `automation/` directory:
   ```bash
   mvn clean test
   ```
   Maven Surefire will pick up `testng.xml` automatically (configured in `pom.xml`).
3. Reports:
   - TestNG's own HTML/XML output: `test-output/`
   - ExtentReports HTML report: `test-output/ExtentReport.html`
   - Failure screenshots: `test-output/screenshots/`

To run headless (e.g. on a machine without a display), set `headless=true` in
`src/test/resources/config.properties`, or override the `browser`/`headless`
values used by `DriverFactory`.

## How CI/CD works

See `.github/workflows/selenium-tests.yml` at the repository root. On every
push/PR it checks out the repo, sets up Java + Maven, runs `mvn test` in
headless Chrome, and uploads the ExtentReports HTML and TestNG output as
build artifacts.

## Manual-to-automation traceability

See `reports/Automation_Test_Case_Mapping.xlsx` (repository root) for which
manual test cases in `manual-testing/Manual_Test_Cases.xlsx` are covered by
which automated test method, and which manual cases are **not yet**
automated.

## Known limitations (read before running)

This framework was written and continued in a sandboxed, offline development
environment with **no network access to the live LambdaTest E-Commerce
Playground site** and no local Chrome/Selenium Grid available. As a direct
result:

- **The suite has not been executed.** No pass/fail result in this project's
  reports for these automated tests should be read as "it worked" — every
  status is recorded as "Not Executed" until someone runs it against the
  real site.
- **Locators are best-effort, not verified.** Selectors in the page objects
  (e.g. `#input-email`, `#button-cart`) follow the standard OpenCart 3.x/4.x
  theme structure that the LambdaTest playground is built on, but they have
  not been checked against the live DOM. Expect to adjust a handful of
  locators after the first real run — this is normal for a first automation
  pass and does not indicate a design problem with the framework.
- **`mvn compile` has not been run** in this environment either, because
  Maven Central is not reachable from the sandbox. The code has been
  reviewed carefully for correctness, but treat the very first local build
  as the actual compilation check.

Recommended first step when you pick this up: run `mvn clean test
-Dtest=LoginTests` locally, fix any locator mismatches revealed by that one
class, then expand outward to the rest of the suite.
