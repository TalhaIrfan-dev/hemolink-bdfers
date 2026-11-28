# HemoLink – Test Execution Report

## 1. Purpose

This report records the test execution performed for HemoLink. Results are limited to tests that have actually been run. Passing an automated unit test does not by itself prove that the complete end-to-end feature has passed system testing.

## 2. Test Environment

| Item | Details |
|---|---|
| Project | HemoLink – Blood Donor Finder and Emergency Request System |
| Backend | Java / Spring Boot |
| Java runtime shown in test log | Java 23.0.2 |
| Java compilation target | Java 21 |
| Build tool | Maven Wrapper |
| Test framework | JUnit 5 / Spring Boot Test |
| Database | MySQL 9.2, as shown in the local test log |
| Active profile | `local` |
| Execution date | 28 November 2026 |
| Execution command | `.\mvnw.cmd test` (Windows PowerShell) |

The test log shows the application connecting to the local `hemolink_db` database. Machine details and exact browser/version were not recorded for these automated test runs.

## 3. Execution Summary

The first full run included all six test classes. Two methods in `DonorMatchingServiceTest` initially errored because the notification-service mock returned `null`. The test setup was corrected and the user confirmed that the subsequent test run passed.

| Run | Test class / method | Test level | Result | Notes |
|---|---|---|---|---|
| 1 | `HemolinkApplicationTests.contextLoads()` | Spring application-context test | PASS | Spring application context loaded successfully. One test, zero failures, and zero errors. |
| 2 | `BloodCompatibilityTest` | Unit testing | PASS | Six test methods covering compatibility rules and null-input behavior. |
| 3 | `RequestStatusPolicyTest` | Unit testing | PASS | Seventeen test methods covering request status transition rules. |
| 4 | `TrendCalculatorTest` | Unit testing | PASS | Ten test methods covering trend period and date-bucket calculations. |
| 5 | `EligibilityAdvisorTest` | Unit testing | PASS | Nineteen test methods covering donor eligibility advisory logic. |
| 6 | `DonorMatchingServiceTest` | Unit testing | PASS after correction | Eight test methods. Two initially errored because the notification mock was not stubbed; the test setup was corrected and the user confirmed the retest passed. |

### 3.1 Final Automated Test Summary

| Measure | Final result |
|---|---:|
| Test classes | 6 |
| Tests executed | 61 |
| Passed | 61 |
| Failed assertions | 0 |
| Errors | 0 |
| Skipped | 0 |
| Final build result | BUILD SUCCESS (confirmed by user after correction) |

The six test classes contain 1 + 6 + 17 + 10 + 19 + 8 = **61 test methods**.

### 3.2 Initial Run and Retest

| Stage | Tests run | Passed | Failures | Errors | Result |
|---|---:|---:|---:|---:|---|
| Initial run | 61 | 59 | 0 | 2 | BUILD FAILURE |
| Retest after test setup correction | 61 | 61 | 0 | 0 | BUILD SUCCESS (user-confirmed) |

The initial Maven output is retained as evidence of the two test errors. The final successful retest output should also be saved or captured for the project submission.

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

- The initial full test run reported two errors in `DonorMatchingServiceTest`. The cause was incomplete Mockito test setup: the mocked notification service returned `null`, and the service attempted to set the notification message.
- A notification mock stub was added to the test setup. The user confirmed that the subsequent test run passed.
- This was a test setup issue, not a confirmed production application defect. It is documented in `defect-report.md` for traceability.
- The application-context test confirms startup/context loading only; it does not verify all user workflows.
- Blood compatibility unit tests verify the application's predefined lookup rules only. They do not replace clinical blood typing or hospital cross-matching.
- The current automated tests cover selected business logic and application startup; they do not establish that every SRS requirement has passed system testing.

## 6. Remaining Work

The following planned tests have not yet been recorded as executed:

- Service and repository integration tests beyond the unit tests listed above.
- Controller, role-based access, and security tests.
- End-to-end system testing of complete requester, donor, and administrator workflows.
- User acceptance testing.
- Non-functional testing, including performance, usability, responsive layout, and browser compatibility checks.
- Performance verification against the SRS target using 5,000 donor records and 20 matching runs.
- Recording actual results and evidence for the remaining planned test cases.

## 7. Evidence

| Evidence ID | Evidence | Status |
|---|---|---|
| E-01 | Initial Maven output showing 61 tests run, 59 passed, and 2 errors | Available in the captured terminal log |
| E-02 | Corrected `DonorMatchingServiceTest` setup with notification mock stub | Retain the updated test source / commit |
| E-03 | Final Maven output showing 61 tests passed, 0 failures, and 0 errors | Capture and save the successful retest output |

Evidence should show the command, test count, failures/errors, and build result. The successful retest result is currently recorded based on the user's confirmation; attach its terminal output when available.

---

**Status:** Six automated test classes have been executed. The user confirmed that all 61 tests passed after correcting the donor matching test setup. Full Deliverable 6 execution remains in progress.
