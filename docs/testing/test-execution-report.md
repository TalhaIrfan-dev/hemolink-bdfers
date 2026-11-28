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

## 6. System Testing – User-Confirmed Results

The following end-to-end checks were performed manually in the locally running HemoLink application. Results are based on the user's direct confirmations during the test walkthrough. Screenshots were requested as evidence but have not yet been supplied in this report; evidence status is therefore pending.

### 6.1 ST-01 – Critical Blood Request and Immediate Donor Matching

| Check | Actual result reported | Status |
|---|---|---|
| Submit Critical blood request | Request submitted successfully. | PASS |
| Verify request status | User confirmed the displayed status was correct. | PASS |
| Verify immediate matching | Compatible active donors appeared immediately. | PASS |
| Verify donor notification | Matched donor received an in-app notification. | PASS |
| Verify anonymous matching results | Requester saw matching results without donor identity/contact details. | PASS |
| Verify no admin approval delay | Matching worked without waiting for admin approval. | PASS |

**Overall result:** PASS (user-confirmed).

### 6.2 ST-02 – Normal Blood Request and Admin Approval

| Check | Actual result reported | Status |
|---|---|---|
| Submit Normal blood request | Request submitted successfully. | PASS |
| Verify initial status | Request displayed Pending. | PASS |
| Verify matching before approval | Matching was not started while Pending. | PASS |
| Verify notification before approval | Donor did not receive a notification while Pending. | PASS |
| Approve request as administrator | Administrator approved the request; status displayed Approved. | PASS |
| Verify matching after approval | Compatible donor matching started after approval. | PASS |
| Verify notification after approval | Donor received the notification after approval. | PASS |

**Overall result:** PASS (user-confirmed).

### 6.3 ST-03 – Donor Response and Eligibility Advisory

| Check | Actual result reported | Status |
|---|---|---|
| Open donor response workflow | Health-check form was available before acceptance. | PASS |
| Submit health-check information | System displayed Not Advised. | PASS |
| Verify advisory acknowledgement | Donor could acknowledge the warning and proceed. | PASS |
| Verify acceptance | Donor acceptance was recorded successfully. | PASS |
| Verify decline | A donor decline was recorded successfully. | PASS |
| Verify duplicate response prevention | A second response for the same donor-request match was prevented. | PASS |

**Overall result:** PASS (user-confirmed).

### 6.4 System-Test Evidence Register

| Evidence ID | Required screenshot / evidence | Status |
|---|---|---|
| ST01-E01 | Critical request submission / confirmation | Pending upload |
| ST01-E02 | Critical request status | Pending upload |
| ST01-E03 | Critical matching results (anonymous) | Pending upload |
| ST01-E04 | Donor in-app notification for Critical request | Pending upload |
| ST02-E01 | Normal request submission | Pending upload |
| ST02-E02 | Normal request Pending status | Pending upload |
| ST02-E03 | No matching while Pending | Pending upload |
| ST02-E04 | No donor notification while Pending | Pending upload |
| ST02-E05 | Administrator approval / Approved status | Pending upload |
| ST02-E06 | Matching after approval | Pending upload |
| ST02-E07 | Donor notification after approval | Pending upload |
| ST03-E01 | Donor health-check form | Pending upload |
| ST03-E02 | Not Advised eligibility guidance | Pending upload |
| ST03-E03 | Acknowledgement and continue action | Pending upload |
| ST03-E04 | Accepted donor response | Pending upload |
| ST03-E05 | Declined donor response | Pending upload |
| ST03-E06 | Duplicate response prevention message/result | Pending upload |

**Evidence note:** PASS statuses record the user's reported observations. Attach corresponding screenshots before final submission. Do not describe pending screenshots as already captured or attached.

## 7. Remaining Work

The following planned tests have not yet been recorded as executed:

- Service and repository integration tests beyond the unit tests listed above.
- Controller, role-based access, and security tests.
- End-to-end system testing of complete requester, donor, and administrator workflows.
- User acceptance testing.
- Non-functional testing, including performance, usability, responsive layout, and browser compatibility checks.
- Performance verification against the SRS target using 5,000 donor records and 20 matching runs.
- Recording actual results and evidence for the remaining planned test cases.

## 8. Evidence – Automated Tests

| Evidence ID | Evidence | Status |
|---|---|---|
| E-01 | Initial Maven output showing 61 tests run, 59 passed, and 2 errors | Available in the captured terminal log |
| E-02 | Corrected `DonorMatchingServiceTest` setup with notification mock stub | Retain the updated test source / commit |
| E-03 | Final Maven output showing 61 tests passed, 0 failures, and 0 errors | Capture and save the successful retest output |

Evidence should show the command, test count, failures/errors, and build result. The successful retest result is currently recorded based on the user's confirmation; attach its terminal output when available.

---

**Status:** Six automated test classes and three user-confirmed system-test scenarios have been executed. The user confirmed that all 61 tests passed after correcting the donor matching test setup. Screenshot evidence for ST-01 to ST-03, further system tests, integration tests, UAT, and non-functional testing remain outstanding. Full Deliverable 6 execution remains in progress.
