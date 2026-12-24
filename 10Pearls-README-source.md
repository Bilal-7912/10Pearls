# QA Portfolio - Online Book Store & Bug Reporting

**Author:** Bilal Shabbir

This repository contains the complete deliverables for QA Assignments 1, 2, and 3.

---

## Assignment 1: Online Book Store - QA Requirement Analysis
- **Word Deliverable:** [assignment-1-requirement-analysis/Online_BookStore_Requirement_Analysis.docx](assignment-1-requirement-analysis/Online_BookStore_Requirement_Analysis.docx)
- **Coverage (S1-S6):** Business goal & personas (`S1`), functional requirements `FR-01` to `FR-09` (`S2`), non-functional requirements `NFR-01` to `NFR-05` (`S3`), user stories `US-01` to `US-08` (`S4`), 21 BDD Gherkin scenarios (`S5`), and Sprint 1/2 planning & Definition of Done (`S6`).
- **BDD Feature Specifications (`assignment-1-requirement-analysis/features/`):** Standalone Gherkin `.feature` specifications mirroring `S5` (ready for step-definition binding once the target application is implemented):
  - [assignment-1-requirement-analysis/features/authentication.feature](assignment-1-requirement-analysis/features/authentication.feature) (`FR-01`, `FR-02`)
  - [assignment-1-requirement-analysis/features/catalog_search.feature](assignment-1-requirement-analysis/features/catalog_search.feature) (`FR-03`, `FR-04`, `FR-05`)
  - [assignment-1-requirement-analysis/features/cart_checkout.feature](assignment-1-requirement-analysis/features/cart_checkout.feature) (`FR-06`, `FR-07`, `FR-08`)
  - [assignment-1-requirement-analysis/features/account_management.feature](assignment-1-requirement-analysis/features/account_management.feature) (`FR-08`, `FR-09`)
  - [assignment-1-requirement-analysis/features/non_functional_checks.feature](assignment-1-requirement-analysis/features/non_functional_checks.feature) (`NFR-01` to `NFR-05`)

---

## Assignment 2: Test Plan, Test Cases (Testworthy) & Execution Report
- **High-Level Test Plan (.docx):** [assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Plan.docx](assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Plan.docx) - Covers Introduction, In/Out of Scope, Testing Objectives, Test Environment, Testing Types, Entry/Exit Criteria, Risks & Assumptions, and Test Deliverables.
- **Testworthy Test Cases Export (.csv):** [assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Cases_Testworthy.csv](assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Cases_Testworthy.csv) - 30 test cases (`TC-001` to `TC-030`) organized across 5 suites (`Authentication & Account Management`, `Catalog & Search`, `Shopping Cart`, `Checkout & Order Fulfillment`, `Non-Functional & Security`), classified as `Smoke`, `Regression`, `Negative`, and `Automation Candidate`, with `Pass` (24), `Fail` (4), and `Blocked` (2) execution outcomes.
- **Test Execution Report:** [assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Execution_Report.pdf](assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Execution_Report.pdf) | [assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Execution_Report.docx](assignment-2-test-plan-and-test-cases/Online_BookStore_Test_Execution_Report.docx) - Executive summary, charts, suite breakdown (`80.0%` pass rate), failed/blocked details, and release readiness recommendation.

---

## Assignment 3: Bug Reporting & Release Notes
- **Excel Deliverable (.xlsx):** [assignment-3-bug-reporting/Bug_Reports_and_Release_Notes.xlsx](assignment-3-bug-reporting/Bug_Reports_and_Release_Notes.xlsx)
- **Scope:** Exploratory testing across three public QA practice applications (`Buggy Cars Rating`, `ParaBank`, and `TutorialsNinja OpenCart Demo`), capturing 19 verified defects (`BUG-001` to `BUG-019`) across Functional, UI/Visual, Validation, and Usability categories.
- **Workbook Tabs:**
  - `Release Notes & Summary` - Live formula-driven metrics (`COUNTA`, `COUNTIF`, `COUNTIFS`), charts, severity/category breakdowns, high/critical issue summary, and overall `HOLD` release verdict.
  - `Bug Reports` - Structured defect reports (`Bug ID`, `Application`, `Module / URL`, `Defect Type`, `Title / Summary`, `Description`, `Steps to Reproduce`, `Expected Result`, `Actual Result`, `Severity`, `Priority`, `Environment`, `Status`, `Reported By`, `Reported Date`).
  - `Exploration Coverage` - Functional test coverage matrix across navigation, forms, buttons, search, validations, layout, links, and error handling.
