# DEPI Graduation Project – Software Testing

Multi-platform QA project for the **LambdaTest E-Commerce Playground** (an OpenCart-based
demo storefront), covering manual testing, UI automation, API testing, database testing,
BDD documentation, reporting, and CI/CD.

> **Status at a glance:** Manual testing and the existing (AutomationExercise) API test suite
> are complete, executed, and have real recorded results. Database validation, the
> Fake-Store-API-aligned Postman collection, and the Selenium UI automation framework are
> newly built and structurally complete, but **not yet executed** — this continuation phase
> was done in an offline environment with no network access to the live systems under test.
> See `reports/Test_Completion_Report.pdf` for the full, honest exit-criteria evaluation.

## Project Overview

This repository documents and implements the testing effort for the LambdaTest E-Commerce
Playground as defined in `TestPlan.pdf`. It combines work carried out over the life of the
project: an initial round of manual and API testing (executed, with real results and logged
defects), followed by a continuation phase that filled in the previously-missing database
testing, BDD specifications, Selenium automation framework, Postman collection, execution
reporting, CI/CD pipeline, and final documentation.

## Testing Scope

1. Manual Testing → LambdaTest E-Commerce Playground
2. UI Automation → LambdaTest E-Commerce Playground
3. API Testing → AutomationExercise API (existing) and Fake Store API (Test-Plan-specified)
4. Database Testing → OpenCart Database
5. Reporting
6. GitHub
7. CI/CD

## Applications Under Test

| System | URL |
|---|---|
| Storefront (Manual + UI Automation) | https://ecommerce-playground.lambdatest.io/ |
| API (Test-Plan-specified) | https://fakestoreapi.com |
| API (existing test suite) | https://automationexercise.com/api/ |
| Database | OpenCart MySQL schema |

See `api-testing/API_Scope_Note.md` for why two different APIs appear in this project and how
they're kept separate.

## Tools & Technologies

- **Manual testing / bug tracking:** Excel, Jira
- **API testing:** Postman/newman, Excel
- **Database testing:** MySQL / SQL
- **UI automation:** Java 11, Selenium WebDriver, TestNG, Maven, Page Object Model,
  WebDriverManager, ExtentReports
- **BDD documentation:** Gherkin feature files
- **CI/CD:** GitHub Actions

## Project Structure

```
DEPI-Software-Testing-Project/
│
├── README.md
├── TestPlan.pdf
│
├── manual-testing/
│   ├── Manual_Test_Cases.xlsx
│   └── Bug_Reports.xlsx
│
├── api-testing/
│   ├── API_Test_Cases.xlsx            (AutomationExercise API - existing, executed)
│   ├── API_Bug_Reports.xlsx
│   ├── API_Scope_Note.md              (explains the two-API situation)
│   └── postman/
│       ├── DEPI_API_Testing_Collection.json   (Fake Store API - new)
│       └── DEPI_API_Environment.json
│
├── database-testing/
│   ├── DB_Validation_Scenarios.xlsx
│   └── SQL_Queries_OpenCart.sql
│
├── automation/
│   ├── pom.xml
│   ├── testng.xml
│   ├── README.md                      (setup, run instructions, known limitations)
│   └── src/
│       ├── main/java/{base,config,pages,utils}/
│       └── test/java/{tests,listeners}/
│
├── bdd/
│   └── features/                      (login, registration, product_search,
│                                        add_product_to_cart, cart_management,
│                                        checkout, navigation)
│
├── reports/
│   ├── Automation_Test_Case_Mapping.xlsx
│   ├── Full_Execution_Report.xlsx
│   └── Test_Completion_Report.pdf
│
├── .github/
│   └── workflows/
│       └── selenium-tests.yml
│
└── documentation/
    └── jira.pdf
```

## Manual Testing

269 manual test cases across Login, Register, Homepage, Cart, Checkout, Blog, Blog Detail,
Compare, Wishlist, and Account — already executed, with 205 passed / 61 failed / 3
inconclusive. See `manual-testing/Manual_Test_Cases.xlsx` and `manual-testing/Bug_Reports.xlsx`.

## API Testing

Two bodies of work, kept intentionally separate — see `api-testing/API_Scope_Note.md`:

- **AutomationExercise API** (`api-testing/API_Test_Cases.xlsx`) — 29 cases, already executed
  (10 passed / 19 failed), with defects in `api-testing/API_Bug_Reports.xlsx`.
- **Fake Store API** (`api-testing/postman/`) — new Postman collection (19 requests across
  Products, Carts, Users, Authentication, Negative Tests) aligned with the Test Plan. Not yet
  executed in this environment.

## Database Testing

`database-testing/DB_Validation_Scenarios.xlsx` (23 scenarios) and
`database-testing/SQL_Queries_OpenCart.sql` cover customer, product, category, cart, order,
CRUD, and data-integrity checks against the OpenCart schema. Not yet executed — see the
"Read_Me" sheet in that workbook for why and how to run it.

## Selenium Automation

A Page-Object-Model framework under `automation/` covering Login, Registration, Product
Search, Add-to-Cart, Cart management, and Checkout (16 automated test methods). See
`automation/README.md` for setup/run instructions and known limitations (locators are
unverified against the live DOM; the suite has not been executed here).

## BDD

Gherkin feature files under `bdd/features/` for Login, Registration, Product Search,
Add Product to Cart, Cart Management, Checkout, and Navigation, written from the existing
manual test cases.

## Bug Tracking

- UI defects: `manual-testing/Bug_Reports.xlsx`
- API defects: `api-testing/API_Bug_Reports.xlsx`
- Jira reference: `documentation/jira.pdf`

Two defects are specifically cross-referenced by the new BDD scenarios and automated
regression tests: **adding an out-of-stock product to the cart**, and **updating cart
quantity to zero without removing the item**.

## Test Execution

See `reports/Full_Execution_Report.xlsx` (Summary + Raw_Data sheets) for the consolidated,
formula-driven pass/fail/not-executed breakdown across every testing type in this project, and
`reports/Automation_Test_Case_Mapping.xlsx` for manual-to-automation traceability.

## Reports

- `reports/Full_Execution_Report.xlsx`
- `reports/Automation_Test_Case_Mapping.xlsx`
- `reports/Test_Completion_Report.pdf` — includes the exit-criteria evaluation against
  TestPlan.pdf (**exit criteria are currently "Not fully satisfied"** — see the report for why).

## CI/CD — GitHub Actions

`.github/workflows/selenium-tests.yml` checks out the repo, sets up Java + Maven + Chrome, runs
the TestNG suite headlessly, and uploads the TestNG and ExtentReports HTML reports as build
artifacts. It has been authored but not yet run on a real GitHub Actions runner from this
environment — validate it on your first push.

## How to Run Automation

```bash
cd automation
mvn clean test
```
See `automation/README.md` for headless mode, report locations, and locator caveats.

## How to Run API Tests

Import `api-testing/postman/DEPI_API_Testing_Collection.json` and
`api-testing/postman/DEPI_API_Environment.json` into Postman (or run via `newman`), select the
DEPI API Environment, and run the collection.

## Database Validation

Run the statements in `database-testing/SQL_Queries_OpenCart.sql` against a real OpenCart
MySQL database, then record actual results and status in
`database-testing/DB_Validation_Scenarios.xlsx`.

## GitHub Actions

See "CI/CD" above and `.github/workflows/selenium-tests.yml`.

## Team

QC engineers listed in `TestPlan.pdf`: Aya Hany Mohamed Fahim, Ahmed Hussien Sayed, Merna Mostafa Sobhy and Susanah Elkess Dawoud.

**Susanah Elkess Dawoud:** manual test cases for the Login module (see `manual-testing/Manual_Test_Cases.xlsx`).

## Note on the presentation

The team's graduation presentation describes testing of automationexercise.com. This repository is the latest version of the project files we have and targets the LambdaTest E-Commerce Playground.
