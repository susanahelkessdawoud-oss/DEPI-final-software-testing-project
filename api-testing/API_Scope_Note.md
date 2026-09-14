# API Testing Scope Note

## The discrepancy

`TestPlan.pdf` names the **Fake Store API** (`https://fakestoreapi.com`) as the API under test.

However, the existing `API_Test_Cases.xlsx` and `API_Bug_Reports.xlsx` files — all 29 test cases
across the `LogIn`, `UpdateAccount+DetailAccount`, `Product+PartOfBrands`, and
`PartOfBrands+PartOfLogin` sheets — were written and executed against a **different** API:
the **AutomationExercise API** (`https://automationexercise.com/api/...`), covering endpoints
like `verifyLogin`, `updateAccount`, `getUserDetailByEmail`, `productsList`, `brandsList`, and
`searchProduct`.

## Why this file exists

Per the continuation instructions, this existing work is **not deleted, replaced, or silently
merged** with new Fake Store API material. The two APIs test different systems and are kept
as clearly separate bodies of work:

- `API_Test_Cases.xlsx`, `API_Bug_Reports.xlsx` → **AutomationExercise API** (historical/current
  project work, already executed by the team — 29 test cases, real Pass/Fail results already
  recorded by the testers).
- `postman/DEPI_API_Testing_Collection.json`, `postman/DEPI_API_Environment.json` → **Fake Store
  API**, built fresh to align the project with the Test Plan's stated API scope.

## Recommendation for the final project

To make the project fully consistent with the Test Plan going forward:

1. Keep the AutomationExercise test cases and bug reports as-is — they represent real, already-
   executed work and should not be discarded or reframed as something they're not.
2. Treat the new Fake Store API Postman collection as the **Test-Plan-aligned** API testing
   deliverable going forward.
3. If a future test-plan revision is written, either (a) update the Test Plan to acknowledge
   AutomationExercise as an additional/legacy API target, or (b) explicitly retire the
   AutomationExercise suite once Fake Store API coverage is equivalent.
4. Do not report AutomationExercise results as if they were Fake Store API results, or vice
   versa, in any execution or completion report — this document exists specifically to prevent
   that conflation.

## Execution status of the new Fake Store API collection

The Postman collection created for this phase (`DEPI_API_Testing_Collection.json`) has **not
been executed**. This project was continued in a sandboxed offline environment with no network
route to `fakestoreapi.com`. The collection is ready to run via Postman or `newman` the moment
network access is available — see `reports/Full_Execution_Report.xlsx` for the explicit
"Not Executed" status recorded for every Fake Store API case, and `Test_Completion_Report.pdf`
for how this affects the exit-criteria evaluation.
