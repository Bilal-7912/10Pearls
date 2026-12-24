# QA Automation Workspace

This workspace brings the QA deliverables together: Assignments 1–4 and 6–8. Assignment 5 was not supplied.

| Folder | Scope | Contents |
|---|---|---|
| [`assignment-1-requirement-analysis/`](assignment-1-requirement-analysis/) | Assignment 1 | Requirements analysis and BDD feature specifications. |
| [`assignment-2-test-plan-and-test-cases/`](assignment-2-test-plan-and-test-cases/) | Assignment 2 | Test plan, test cases, and execution report. |
| [`assignment-3-bug-reporting/`](assignment-3-bug-reporting/) | Assignment 3 | Bug reports and release notes workbook. |
| [`assignment-4-api-testing/`](assignment-4-api-testing/) | Assignment 4 | JSONPlaceholder Postman collection/environment and JMeter `.jmx` plan. |
| [`assignment-6-cypress-automation/`](assignment-6-cypress-automation/) | Assignment 6 | SauceDemo Cypress POM tests, fixtures, and custom commands. |
| [`assignment-7-selenium-automation/`](assignment-7-selenium-automation/) | Assignment 7 | SauceDemo Selenium WebDriver, TestNG, Maven, and POM tests. |
| [`assignment-8-playwright-automation/`](assignment-8-playwright-automation/) | Assignment 8 | Daraz Pakistan Playwright POM test for search, brand/price filters, product result and detail, and free shipping. |

## Verification status

- Direct HTTP assertions against JSONPlaceholder passed 7/7 (GET all/single/by-user, negative GET, POST, PUT, DELETE). Latest response times and the 10-request sequential HTTP-client preview (min 348.6 ms, avg 376.2 ms, max 419.7 ms, 0% errors) are saved in [`assignment-4-api-testing/reports/direct-api-verification.json`](assignment-4-api-testing/reports/direct-api-verification.json). This is not a browser preview or JMeter result.
- Cypress CLI verification completed: 11 tests passed, 0 failed (7 login tests, 4 product tests). Product suite includes the Bike Light add-to-cart, Remove button and cart badge count assertion.
- Earlier SauceDemo browser checks verified login error messages, valid login, inventory content and loaded images, Backpack details, product sorting, and logout.
- Selenium/TestNG CLI verification completed: 11 tests, 0 failures/errors/skips (`mvn clean test`, Maven 3.9.11, Java 17).
- JMeter 5.6.3 CLI run completed from the supplied `.jmx`: 250 samples, average 308 ms, min 102 ms, max 854 ms, 0 errors (10 threads, 5-second ramp-up, 5 loops). Generated artifacts are in [`assignment-4-api-testing/reports/`](assignment-4-api-testing/reports/).
- Daraz Playwright CLI verification completed: 1 end-to-end scenario passed against the live site, including search, live brand and price filters, nonzero result count, and product detail navigation. The selected product did not show a free-shipping label; the test records this conditional availability.

## Run the automation suites

From `assignment-6-cypress-automation/`, run `npm ci` then `npm run cy:run`. Latest run: 11 passed, 0 failed.

From `assignment-7-selenium-automation/`, run `mvn clean test` with Java 17+ and Maven installed. Latest run: 11 passed, 0 failed.

From `assignment-8-playwright-automation/`, run `npm ci`, `npx playwright install chromium`, then `npm test`.

From `assignment-4-api-testing/`, import the Postman collection and environment into Postman. Run `jmeter -n -t jmeter/JSONPlaceholder_Load_Test.jmx -l results.jtl -e -o report` from that folder to generate a JMeter report (the output folder must not already exist). The folder path above is relative to the workspace root.

## Submission checklist

- [x] Assignments 1–4 and 6–8 are present in the consolidated workspace.
- [x] Cypress suite completed: 11 passed, 0 failed.
- [x] API functional checks completed directly; timings and scope are recorded above.
- [x] Selenium/TestNG CLI suite: 11 passed, 0 failed/errors/skipped.
- [x] JMeter CLI load test and HTML report generated; 250 samples, 0 errors.
- [x] Daraz Playwright project and live end-to-end test completed: 1 passed.
- [ ] Assignment 5: no source materials were supplied.
- [x] Consolidated workspace pushed to the GitHub `main` branch.

Assignments 1–3 were copied from the user-provided [10Pearls repository](https://github.com/Bilal-7912/10Pearls), commit `81f240a`. Their original portfolio README is retained as [`10Pearls-README-source.md`](10Pearls-README-source.md). This consolidated workspace is tracked on the existing `master` branch; its configured remote URL has been retained. Reports describe the most recent verified session above; update this section after running the CLI suites and JMeter plan.

## Credential hygiene

A GitHub personal access token was included in the chat message used to request this clone. It was not used or written to this workspace. Revoke that token in GitHub settings and create a replacement only if needed; use a credential manager or Git credential helper rather than putting tokens in URLs or shell history.
