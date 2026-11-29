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


### 6.4 ST-04 – Donor Consent and Contact Information Disclosure

| Check | Actual result reported | Status |
|---|---|---|
| Verify contact details before consent | Contact details remained hidden before donor consent. | PASS |
| Verify disclosure after donor acceptance and explicit consent | Requester could see donor contact details after consent. | PASS |
| Verify requester isolation | A requester could not access another requester's request. | PASS |
| Verify health-information privacy | Requester could not see donor health information such as date of birth, weight, or health-check answers. | PASS |

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.5 ST-05 – Donation Outcome Reporting and Request Fulfillment

The user confirmed that completed donation outcomes accepted a valid date and positive units; Not Occurred outcomes used zero units; duplicate outcomes and units exceeding the remaining request amount were prevented; and the request became Fulfilled when completed donation units met the requested amount.

**Overall result:** PASS (user-confirmed). Detailed screenshots / transaction evidence remain pending.

### 6.6 ST-06 – Request Closure and Status Restrictions

The user confirmed that an administrator could close a request with a reason, closed requests no longer accepted donor responses or donation updates, and fulfilled/rejected requests could not be reopened or modified through normal actions.

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.7 ST-07 – Administrator Donor Management

The user confirmed donor deactivation with a reason, exclusion of deactivated donors from matching, prevention of responses by deactivated donors, reactivation, and retention of activation/deactivation history.

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.8 ST-08 – Notifications

The user confirmed notification generation for relevant events, recipient-only visibility, unread counts and read/unread status, opening a notification marking it read and navigating to the relevant record, mark-all-as-read, and protection of private donor health information.

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.9 ST-09 – Account Settings and Data Isolation

The user confirmed that users could update their name and phone number, login email remained read-only, password changes worked, users could not modify another user's account, and requester/donor dashboards showed only their own relevant records.

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.10 ST-10 – Administrator Dashboard and Access Control

The user confirmed correct administrator dashboard summary counts, request filtering and pagination, approve/reject/close actions with reasons, restriction of administrator pages/actions from regular users, and correct Critical / Pending Normal request queues.

**Overall result:** PASS (user-confirmed). Screenshot evidence remains pending.

### 6.11 System-Test Evidence Register – Additional Scenarios

| Evidence ID | Required screenshot / evidence | Status |
|---|---|---|
| ST04-E01 | Requester view before donor consent (contact hidden) | Pending upload |
| ST04-E02 | Donor explicit consent action | Pending upload |
| ST04-E03 | Requester view after consent (contact visible) | Pending upload |
| ST04-E04 | Requester blocked from another user's request | Pending upload |
| ST04-E05 | Requester-visible donor details showing no private health data | Pending upload |
| ST05-E01 | Completed donation outcome with date and units | Pending upload |
| ST05-E02 | Not Occurred outcome | Pending upload |
| ST05-E03 | Duplicate / excessive units validation | Pending upload |
| ST05-E04 | Request fulfilled after required units reached | Pending upload |
| ST06-E01 | Admin closure with reason | Pending upload |
| ST06-E02 | Closed / final status action restrictions | Pending upload |
| ST07-E01 | Donor deactivation with reason | Pending upload |
| ST07-E02 | Deactivated donor excluded from matching / response | Pending upload |
| ST07-E03 | Donor reactivation and history | Pending upload |
| ST08-E01 | Recipient notification and unread state | Pending upload |
| ST08-E02 | Read navigation and mark-all-as-read | Pending upload |
| ST08-E03 | Notification privacy | Pending upload |
| ST09-E01 | Account profile update and read-only email | Pending upload |
| ST09-E02 | Password change | Pending upload |
| ST09-E03 | Own-account / dashboard data isolation | Pending upload |
| ST10-E01 | Admin dashboard summary | Pending upload |
| ST10-E02 | Request filters and pagination | Pending upload |
| ST10-E03 | Admin decision with reason and queue views | Pending upload |
| ST10-E04 | Regular-user denial of admin-only access | Pending upload |

**Evidence note:** ST-04 to ST-10 results are based on the user's direct confirmations during this walkthrough. The screenshots listed above have not yet been supplied and must be attached before final submission.

### 6.12 System-Test Evidence Register – ST-01 to ST-03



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

The ten system-test scenarios ST-01 to ST-10 have been reported as passing by the user. The following work remains before D6 can be considered fully evidenced and complete:

- Attach the requested screenshots for ST-01 to ST-10 and retain the final successful Maven output.
- Execute and record any remaining planned test cases not covered by these ten walkthrough scenarios.
- Run service/repository integration tests and additional controller/security tests where not already covered by the recorded scenarios.
- Complete formal user acceptance testing and record participant, date, feedback, and outcome.
- Perform and record non-functional testing (performance, usability, responsive layout, and browser compatibility).
- Verify the SRS performance target using 5,000 donor records and 20 matching runs, if this target remains applicable to the submission.
- Review the test-case list and RTM so each requirement is accurately marked as tested, partially tested, or not tested. User-confirmed walkthroughs are not a substitute for retained evidence.

## 8. Evidence – Automated Tests

| Evidence ID | Evidence | Status |
|---|---|---|
| E-01 | Initial Maven output showing 61 tests run, 59 passed, and 2 errors | Available in the captured terminal log |
| E-02 | Corrected `DonorMatchingServiceTest` setup with notification mock stub | Retain the updated test source / commit |
| E-03 | Final Maven output showing 61 tests passed, 0 failures, and 0 errors | Capture and save the successful retest output |

Evidence should show the command, test count, failures/errors, and build result. The successful retest result is currently recorded based on the user's confirmation; attach its terminal output when available.

---

**Status:** Six automated test classes and ten user-confirmed system-test scenarios have been executed. The user confirmed that all 61 tests passed after correcting the donor matching test setup. Screenshot evidence for ST-01 to ST-03, further system tests, integration tests, UAT, and non-functional testing remain outstanding. Full Deliverable 6 execution remains in progress.

## 6.13 Evidence Attachment Update � 29 November 2026

The following evidence files have been captured in `docs/testing/evidence/`. This register supersedes the earlier "Pending upload" labels for files listed here.

| Evidence IDs | Captured evidence |
|---|---|
| AUTO-E01, AUTO-E02, AUTO-E03 | Initial test output, test setup correction, and final successful Maven run |
| ST01-E01 to ST01-E04 | Critical request submission, matching status, donor matched request, and donor notification |
| ST02-E01 to ST02-E07 | Normal request submission, pending state, no matching/notification while pending, admin approval, matching, and donor notification |
| ST03-E01 to ST03-E06 | Health-check form, eligibility guidance, acknowledgement, accepted response, declined response, and duplicate-response UI prevention |
| ST04-E01 to ST04-E05 | Contact hidden before consent, consent confirmation, contact shared, access isolation, and requester-visible donor privacy |
| ST05-E01 to ST05-E04 | Completed donation, not-occurred outcome, duplicate outcome UI prevention, and fulfilled request |
| ST06-E01 to ST06-E02 | Admin closure with reason and closed-request action restrictions |
| ST07-E01 to ST07-E03 | Donor deactivation, response restriction, and reactivation history |
| ST08-E01 to ST08-E03 | Unread notifications, mark-all-as-read, and notification privacy |
| ST09-E01 to ST09-E03 | Profile update, password change confirmation, and account data access restriction |
| ST10-E01 to ST10-E04 | Admin dashboard, request filters, admin rejection with reason, and regular-user admin access denial |

Final automated run on 29 November 2026:
- Command: `.\mvnw.cmd test`
- Runtime: Java 21.0.13.1
- Database: MySQL 8.0.46, `hemolink_db`
- Tests: 61 run, 61 passed, 0 failures, 0 errors, 0 skipped
- Result: `BUILD SUCCESS`
- Final output screenshot: `AUTO-E03.png`

### Evidence limitations and observations

- ST05-E03 demonstrates that a second donation outcome cannot be submitted through the displayed UI. Excessive-units validation was not separately tested.
- ST10-E03 captures an admin rejection with reason. Approval and closure actions were exercised during the walkthrough, but separate screenshot evidence for those actions was not captured.
- ST10-E05 is present as supplemental evidence of the Critical Pending queue. The Normal Pending queue was not available in that screenshot. ST10-E05 was not part of the original evidence register.
- During ST02, the submitted request displayed Sindh Rangers Hospital and a needed-by time of 29 November 2026, although Civil Hospital Sukkur and 2 December 2026 had been intended during test preparation. This is a possible form/input mismatch requiring further reproduction; it is not classified as a confirmed production defect.
- The manual walkthrough evidence records observed UI behavior only. It does not establish completion of all planned functional or non-functional test cases.

