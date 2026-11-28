# HemoLink – Test Execution Report

## 1. Purpose and Reporting Rules
This report records actual testing performed for HemoLink. Automated unit results, user-confirmed manual system results, and screenshot evidence are distinguished. A PASS result reported by the user is not described as independently screenshot-verified until the evidence file is attached and reviewed.

## 2. Test Environment

| Item | Details |
|---|---|
| Project | HemoLink – Blood Donor Finder and Emergency Request System |
| Backend | Java / Spring Boot |
| Java runtime shown in automated test log | Java 23.0.2 |
| Java compilation target | Java 21 |
| Build tool | Maven Wrapper |
| Test framework | JUnit 5 / Spring Boot Test / Mockito |
| Database | MySQL 9.2, as shown in local test log |
| Active profile | `local` |
| Execution date recorded for automated tests | 28 November 2026 |
| Manual system-test date | 29 November 2026 (conversation confirmation; exact session timestamps not separately recorded) |
| Automated command | `.\mvnw.cmd test` (Windows PowerShell) |
| Manual environment | Locally running HemoLink web application; browser/version and machine details not recorded |

The automated log showed connection to local `hemolink_db`. Do not infer browser or machine specifications that were not captured.

## 3. Automated Test Execution Summary

| Run / ID | Test class | Level | Count | Result | Notes |
|---|---|---|---:|---|---|
| AUTO-UT-01 | `HemolinkApplicationTests` | Spring application-context test | 1 | PASS | Context loaded successfully. |
| AUTO-UT-02 | `BloodCompatibilityTest` | Unit | 6 | PASS | Compatibility rules and null-input behavior. |
| AUTO-UT-03 | `RequestStatusPolicyTest` | Unit | 17 | PASS | Request status transition policy. |
| AUTO-UT-04 | `TrendCalculatorTest` | Unit | 10 | PASS | Trend period/date-bucket calculations. |
| AUTO-UT-05 | `EligibilityAdvisorTest` | Unit | 19 | PASS | Eligibility advisory logic. |
| AUTO-UT-06 | `DonorMatchingServiceTest` | Unit | 8 | PASS after correction | Notification mock setup corrected; retest user-confirmed. |
| **Total** | **6 classes** | | **61** | **61 passed** | **0 failures, 0 errors, 0 skipped** |

### 3.1 Final Automated Summary

| Measure | Final result |
|---|---:|
| Test classes | 6 |
| Tests executed | 61 |
| Passed | 61 |
| Failed assertions | 0 |
| Errors | 0 |
| Skipped | 0 |
| Final build | BUILD SUCCESS (user-confirmed after correction) |

### 3.2 Initial Run and Retest

| Stage | Tests run | Passed | Failures | Errors | Result |
|---|---:|---:|---:|---:|---|
| Initial run | 61 | 59 | 0 | 2 | BUILD FAILURE |
| Retest after mock setup correction | 61 | 61 | 0 | 0 | BUILD SUCCESS (user-confirmed) |

The two initial errors occurred in `DonorMatchingServiceTest` because the mocked notification service returned `null` when `build(...)` had not been stubbed. The test setup was corrected to return a `Notification` object. This is classified as a test setup issue, not a confirmed production defect. See `defect-report.md`.

### 3.3 Detailed Blood Compatibility Results

| Coverage | Expected behavior | Actual result | Status |
|---|---|---|---|
| Compatibility lookup for all eight recipient groups | Return configured compatible donor groups. | All eight group lookups passed. | PASS |
| Compatible donor-recipient pair | Return true. | Test passed. | PASS |
| Incompatible donor-recipient pair | Return false. | Test passed. | PASS |
| Null donor | Return false. | Test passed. | PASS |
| Null recipient in `canDonate` | Return false. | Test passed. | PASS |
| Null recipient in `compatibleDonorGroups` | Throw `IllegalArgumentException`. | Test passed. | PASS |

These tests verify configured software rules only, not clinical compatibility.

## 4. Manual System Testing – Execution Results

The following results were confirmed by the user during manual walkthroughs in the locally running application. The assigned team member must capture and attach evidence. All evidence IDs below are currently **pending upload**.

### 4.1 ST-01 – Critical Blood Request and Immediate Donor Matching
**Related requirements:** FR-07, FR-11, FR-12, FR-13, NFR-03  
**Test data:** A+; 2 units; Critical; same city as test donor; Test Hospital; future required date.
| Check | Actual result reported | Status |
|---|---|---|
| Request submitted | Successful. | PASS |
| Request status | Correct status displayed. | PASS |
| Immediate matching | Compatible active donors appeared immediately. | PASS |
| Donor notification | Matched donor received in-app notification. | PASS |
| Anonymous requester results | Donor identity/contact remained hidden. | PASS |
| No admin approval delay | Matching did not wait for admin approval. | PASS |
**Overall:** PASS (user-confirmed). Evidence pending: ST01-E01 to ST01-E04.

### 4.2 ST-02 – Normal Blood Request and Admin Approval
**Related requirements:** FR-07, FR-11, FR-13, FR-16  
**Test data:** B+; 1 unit; Normal; same city as test donor; Test Hospital; future required date.
| Check | Actual result reported | Status |
|---|---|---|
| Request submitted | Successful. | PASS |
| Initial status | Pending. | PASS |
| Matching before approval | Not started. | PASS |
| Notification before approval | Not sent. | PASS |
| Admin approval | Approved successfully; status changed to Approved. | PASS |
| Matching after approval | Started after approval. | PASS |
| Notification after approval | Donor received in-app notification. | PASS |
**Overall:** PASS (user-confirmed). Evidence pending: ST02-E01 to ST02-E07.

### 4.3 ST-03 – Donor Response and Eligibility Advisory
**Related requirements:** FR-06, FR-14, FR-19
| Check | Actual result reported | Status |
|---|---|---|
| Health-check form | Displayed before acceptance. | PASS |
| Advisory result | Not Advised displayed. | PASS |
| Acknowledgement | Donor could acknowledge and proceed. | PASS |
| Acceptance | Recorded successfully. | PASS |
| Decline | Separate donor account recorded Declined. | PASS |
| Duplicate response | Second response was prevented. | PASS |
**Overall:** PASS (user-confirmed). Evidence pending: ST03-E01 to ST03-E06.

### 4.4 ST-04 – Donor Consent and Contact Information Disclosure
**Related requirements:** FR-15, NFR-03, FR-09
| Check | Actual result reported | Status |
|---|---|---|
| Before consent | Donor contact details hidden. | PASS |
| After acceptance and explicit consent | Requester could see donor contact details. | PASS |
| Requester isolation | One requester could not access another requester's request. | PASS |
| Health-information privacy | DOB, weight, and health-check answers were not visible to requester. | PASS |
**Overall:** PASS (user-confirmed). Evidence pending: ST04-E01 to ST04-E05.

### 4.5 ST-05 – Donation Outcome Reporting and Request Fulfillment
**Related requirements:** FR-18, FR-19
User confirmed: Completed outcome accepted a valid date and positive units; Not Occurred used zero units; duplicate outcomes and units exceeding remaining requested amount were prevented; request became Fulfilled when completed donation units reached requested units.
**Overall:** PASS (user-confirmed). Evidence pending: ST05-E01 to ST05-E04.

### 4.6 ST-06 – Request Closure and Status Restrictions
**Related requirements:** FR-09, FR-16, FR-19
User confirmed: admin closed a request with a reason; closed requests no longer accepted donor responses or donation updates; fulfilled/rejected requests could not be reopened or modified through normal actions.
**Overall:** PASS (user-confirmed). Evidence pending: ST06-E01 to ST06-E03.

### 4.7 ST-07 – Administrator Donor Management
**Related requirements:** FR-17, FR-11, FR-14
User confirmed: donor deactivation with reason; deactivated donor excluded from matching and unable to respond; admin reactivation; activation/deactivation history retained.
**Overall:** PASS (user-confirmed). Evidence pending: ST07-E01 to ST07-E04.

### 4.8 ST-08 – Notifications
**Related requirements:** FR-13, NFR-03
User confirmed: relevant notifications generated; recipient-only visibility; unread count/read-unread behavior; opening marks read and navigates; mark-all-as-read works; private health information is not exposed.
**Overall:** PASS (user-confirmed). Evidence pending: ST08-E01 to ST08-E05.

### 4.9 ST-09 – Account Settings and Data Isolation
**Related requirements:** FR-20, FR-21, FR-09
User confirmed: name and phone can be updated; login email remains read-only; password can be changed; users cannot modify another user's account; requester/donor dashboards show only their own relevant records.
**Overall:** PASS (user-confirmed). Evidence pending: ST09-E01 to ST09-E05.

### 4.10 ST-10 – Administrator Dashboard and Access Control
**Related requirements:** FR-03, FR-16, FR-17
User confirmed: admin dashboard summary counts correct; request filtering/pagination works; approve/reject/close actions with reasons work; regular users are blocked from admin-only pages/actions; Critical and Pending Normal queues are correct.
**Overall:** PASS (user-confirmed). Evidence pending: ST10-E01 to ST10-E05.

## 5. Screenshot and Test Evidence Register

Store evidence under `docs/testing/evidence/`. Use exact filenames. Current status for all screenshots is **Pending upload**; do not change to Attached until the file exists and has been checked.

### 5.1 Automated Evidence

| Evidence ID | Filename | Evidence required | Status |
|---|---|---|---|
| AUTO-E01 | `AUTO-E01.png` | Final Maven output showing 61 tests, 0 failures, 0 errors, BUILD SUCCESS. | Pending upload |
| AUTO-E02 | `AUTO-E02.png` | Test summary showing six classes and per-class counts, if available. | Pending upload |


### 5.2 System-Test Evidence

| Evidence ID | Filename | Evidence required | Status |
|---|---|---|---|
| ST01-E01 | `ST01-E01.png` | Critical request submission/confirmation. | Pending upload |
| ST01-E02 | `ST01-E02.png` | Critical request status. | Pending upload |
| ST01-E03 | `ST01-E03.png` | Immediate anonymous matching results. | Pending upload |
| ST01-E04 | `ST01-E04.png` | Donor in-app notification for Critical request. | Pending upload |
| ST02-E01 | `ST02-E01.png` | Normal request submission. | Pending upload |
| ST02-E02 | `ST02-E02.png` | Initial Pending status. | Pending upload |
| ST02-E03 | `ST02-E03.png` | No matching while Pending. | Pending upload |
| ST02-E04 | `ST02-E04.png` | No donor notification while Pending, if the UI can evidence it. | Pending upload |
| ST02-E05 | `ST02-E05.png` | Admin approval / Approved status. | Pending upload |
| ST02-E06 | `ST02-E06.png` | Matching after approval. | Pending upload |
| ST02-E07 | `ST02-E07.png` | Donor notification after approval. | Pending upload |
| ST03-E01 | `ST03-E01.png` | Health-check form. | Pending upload |
| ST03-E02 | `ST03-E02.png` | Not Advised guidance. | Pending upload |
| ST03-E03 | `ST03-E03.png` | Acknowledgement and continue action. | Pending upload |
| ST03-E04 | `ST03-E04.png` | Accepted donor response. | Pending upload |
| ST03-E05 | `ST03-E05.png` | Declined donor response. | Pending upload |
| ST03-E06 | `ST03-E06.png` | Duplicate response prevention. | Pending upload |
| ST04-E01 | `ST04-E01.png` | Requester view before consent; contact hidden. | Pending upload |
| ST04-E02 | `ST04-E02.png` | Donor explicit consent action. | Pending upload |
| ST04-E03 | `ST04-E03.png` | Requester view after consent; permitted contact visible. | Pending upload |
| ST04-E04 | `ST04-E04.png` | Another requester blocked from accessing request. | Pending upload |
| ST04-E05 | `ST04-E05.png` | Requester-visible details showing no private health information. | Pending upload |
| ST05-E01 | `ST05-E01.png` | Completed donation outcome with date and units. | Pending upload |
| ST05-E02 | `ST05-E02.png` | Not Occurred outcome. | Pending upload |
| ST05-E03 | `ST05-E03.png` | Duplicate/excessive-units validation. | Pending upload |
| ST05-E04 | `ST05-E04.png` | Request Fulfilled after required units reached. | Pending upload |
| ST06-E01 | `ST06-E01.png` | Admin closure with reason. | Pending upload |
| ST06-E02 | `ST06-E02.png` | Closed/final status displayed. | Pending upload |
| ST06-E03 | `ST06-E03.png` | Donor response/donation update blocked after closure. | Pending upload |
| ST07-E01 | `ST07-E01.png` | Donor deactivation with reason. | Pending upload |
| ST07-E02 | `ST07-E02.png` | Deactivated donor excluded from matching / response blocked. | Pending upload |
| ST07-E03 | `ST07-E03.png` | Donor reactivation. | Pending upload |
| ST07-E04 | `ST07-E04.png` | Activation/deactivation history. | Pending upload |
| ST08-E01 | `ST08-E01.png` | Recipient notification list. | Pending upload |
| ST08-E02 | `ST08-E02.png` | Unread notification and unread count. | Pending upload |
| ST08-E03 | `ST08-E03.png` | Opened notification marked read and navigation. | Pending upload |
| ST08-E04 | `ST08-E04.png` | Mark all as read. | Pending upload |
| ST08-E05 | `ST08-E05.png` | Notification content without private health information. | Pending upload |
| ST09-E01 | `ST09-E01.png` | Profile update and read-only login email. | Pending upload |
| ST09-E02 | `ST09-E02.png` | Password change confirmation (do not show password). | Pending upload |
| ST09-E03 | `ST09-E03.png` | Own requester dashboard records. | Pending upload |
| ST09-E04 | `ST09-E04.png` | Own donor dashboard records. | Pending upload |
| ST09-E05 | `ST09-E05.png` | Unauthorized attempt to modify another account blocked. | Pending upload |
| ST10-E01 | `ST10-E01.png` | Admin dashboard summary. | Pending upload |
| ST10-E02 | `ST10-E02.png` | Request filtering and pagination. | Pending upload |
| ST10-E03 | `ST10-E03.png` | Admin decision with reason. | Pending upload |
| ST10-E04 | `ST10-E04.png` | Regular user denied admin-only access. | Pending upload |
| ST10-E05 | `ST10-E05.png` | Critical and Pending Normal queues. | Pending upload |

### 5.3 Evidence Handling Rules
- Capture genuine application/terminal output; do not fabricate or edit results.
- Use synthetic data and conceal passwords, personal phone numbers, and private health data.
- A single screenshot may support multiple evidence IDs only if it clearly proves each listed point; record that mapping explicitly.
- If a state cannot be shown in a screenshot (for example, absence of a notification), use a reproducible test record or supporting log where appropriate.
- Keep the original evidence filename and ID stable.

## 6. Defects and Observations
- Initial automated run: two errors in `DonorMatchingServiceTest` caused by an unstubbed Mockito notification-service mock returning `null`.
- Test setup was corrected to return a `Notification`; user confirmed subsequent full run passed.
- Classified as test setup issue, not a confirmed production defect; see `DEF-TEST-001`.
- Application-context test confirms context loading only.
- Compatibility unit tests do not replace clinical cross-matching.
- Ten manual scenarios are user-confirmed; screenshot evidence remains pending.
- Do not infer that all FR/NFR requirements have passed from these selected tests.

## 7. Remaining Work Before D6 Closure
1. Attach AUTO-E01 and retain the final Maven output.
2. Execute/capture the ST-01 to ST-10 evidence register and update each evidence status/link.
3. Complete the outstanding integration scenarios IT-01 to IT-04 or document why they are not applicable/not completed.
4. Complete formal UAT with participant/date/tasks/feedback/outcome.
5. Execute non-functional checks: performance target (5,000 donor records and 20 runs if still applicable), usability, responsive design, maintainability review, and browser compatibility.
6. Review every functional test case and RTM mapping; distinguish PASS, PARTIAL, NOT RUN, FAIL and BLOCKED.
7. Update defect report if new issues are found; retest corrections and retain evidence.
8. Perform final evidence-link and document-consistency review.

## 8. Overall Status
**Automated testing:** six classes, 61 tests, 61 passed, zero failures, zero errors, zero skipped (user-confirmed final run).  
**Manual system testing:** ST-01 to ST-10 reported passed by the user; screenshots pending.  
**Defect record:** one test setup issue corrected and retested; no confirmed production application defect reported in these walkthroughs.  
**Deliverable 6:** still in progress until screenshot evidence, remaining integration/UAT/NFR work, and final traceability review are completed.
