# HemoLink – Test Execution Report

## 1. Purpose

This report records the test execution performed for HemoLink. Results are limited to tests that have actually been run. Passing an automated unit test does not by itself prove that the complete end-to-end feature has passed system testing.

## 2. Test Environment

| Item | Details |
|---|---|
| Project | HemoLink – Blood Donor Finder and Emergency Request System |
| Backend | Java 21 / Spring Boot |
| Build tool | Maven Wrapper |
| Test framework | JUnit 5 / Spring Boot Test |
| Database | MySQL, as configured in the local application |
| Execution date | 28 November 2026 |
| Execution command | `.\mvnw.cmd test` (Windows PowerShell) |

Machine details and exact browser/version were not recorded for these automated test runs.

## 3. Execution Summary

| Run | Test class / method | Test level | Result | Notes |
|---|---|---|---|---|
| 1 | `HemolinkApplicationTests.contextLoads()` | Spring application-context test | PASS | Spring application context loaded successfully. One test was reported with zero failures and zero errors. |
| 2 | `BloodCompatibilityTest` | Unit testing | PASS | The team reported that the test class passed. It contains six test methods covering all eight recipient blood groups, compatible and incompatible donation combinations, null donor/recipient inputs, and a null-recipient exception. |

The exact aggregate Maven test count and elapsed time for Run 2 have not been copied into this report. Add them from the Maven `Tests run` summary if the terminal output is available.

## 4. Detailed Results – Blood Compatibility

| Coverage | Expected behavior | Actual result | Status |
|---|---|---|---|
| Compatibility lookup for all eight recipient groups | Return the donor groups defined in the project's compatibility table | Test passed for all eight groups | PASS |
| Compatible donation | Return `true` for a compatible donor-recipient pair | Test passed | PASS |
| Incompatible donation | Return `false` for an incompatible donor-recipient pair | Test passed | PASS |
| Null donor | Return `false` | Test passed | PASS |
| Null recipient in `canDonate` | Return `false` | Test passed | PASS |
| Null recipient in `compatibleDonorGroups` | Throw `IllegalArgumentException` | Test passed | PASS |

## 5. Defects and Observations

- No failure was reported in the two automated test runs recorded above.
- No defect was identified by these tests.
- The application-context test confirms startup/context loading only; it does not verify all user workflows.
- Blood compatibility unit tests verify the application's predefined lookup rules only. They do not replace clinical blood typing or hospital cross-matching.
- Ensure the `BloodCompatibilityTest.java` source file is committed and pushed so the executed test is retained in the repository.

## 6. Remaining Work

The following planned tests have not yet been recorded as executed:

- Request status transition policy.
- Trend calculation and eligibility advisory.
- Service and repository integration tests.
- Controller, role-based access, and security tests.
- End-to-end system testing and user acceptance testing.
- Non-functional testing, including performance and responsive layout checks.

## 7. Evidence

Attach the Maven terminal output or screenshot for each run when preparing the final submission. Evidence should show the command, test count, failures/errors, and build result.

---

**Status:** Initial automated testing completed; full Deliverable 6 execution remains in progress.
