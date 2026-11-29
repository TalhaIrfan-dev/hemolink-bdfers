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
| Execution date recorded for initial unit tests | 28 November 2026 |
| Controller test batches completed | 29 November 2026 (user-confirmed) |
| Manual system-test date | 29 November 2026 (conversation confirmation; exact session timestamps not separately recorded) |
| Automated command | `.\mvnw.cmd test` (Windows PowerShell) |
| Manual environment | Locally running HemoLink web application; browser/version and machine details not recorded |

The automated log showed connection to local `hemolink_db`. Do not infer browser or machine specifications that were not captured.

## 3. Automated Test Execution Summary

### 3.1 Unit and application-context tests

| Run / ID | Test class | Count | Result | Notes |
|---|---|---:|---|---|
| AUTO-UT-01 | `HemolinkApplicationTests` | 1 | PASS | Application context loaded successfully. |
| AUTO-UT-02 | `BloodCompatibilityTest` | 6 | PASS | Configured compatibility rules and null-input behavior. |
| AUTO-UT-03 | `RequestStatusPolicyTest` | 17 | PASS | Request status transition policy. |
| AUTO-UT-04 | `TrendCalculatorTest` | 10 | PASS | Trend period/date-bucket calculations. |
| AUTO-UT-05 | `EligibilityAdvisorTest` | 19 | PASS | Advisory eligibility logic. |
| AUTO-UT-06 | `DonorMatchingServiceTest` | 8 | PASS after correction | Notification mock setup corrected; retest user-confirmed. |
| **Subtotal** | **6 classes** | **61** | **61 passed** | **0 failures, 0 errors, 0 skipped** |

### 3.2 Controller / Spring MVC tests

The following controller tests use Spring MVC test slices (`@WebMvcTest` / MockMvc) to verify controller routes, model/redirect behavior, validation, and access restrictions. They are controller/web-layer tests; they do not by themselves prove full database or end-to-end integration.

| Run / ID | Test class | Count | Main coverage | Result |
|---|---|---:|---|---|
| AUTO-MVC-01 | `AuthControllerTest` | 5 | Registration/login entry pages, authentication redirects, and access-denied response. | PASS (user-confirmed) |
| AUTO-MVC-02 | `BloodRequestControllerTest` | 5 | Request form/list/details, valid submission, and close action. | PASS (user-confirmed) |
| AUTO-MVC-03 | `DonorRequestControllerTest` | 4 | Donor request list and response/consent/donation-report actions. | PASS (user-confirmed) |
| AUTO-MVC-04 | `DonorProfileControllerTest` | 5 | Donor profile display/update and availability update. | PASS (user-confirmed) |
| AUTO-MVC-05 | `AccountControllerTest` | 5 | Account settings, profile update, password change, and validation. | PASS (user-confirmed) |
| AUTO-MVC-06 | `AdminControllerTest` | 4 | Admin dashboard, access restriction, request queue, and trend response. | PASS (user-confirmed) |
| AUTO-MVC-07 | `DonorAdminControllerTest` | 4 | Donor administration, access restriction, deactivation, and reactivation. | PASS (user-confirmed) |
| AUTO-MVC-08 | `DonorAvailabilityControllerTest` | 3 | Donor availability summary page/data and unauthenticated access. | PASS (user-confirmed) |
| AUTO-MVC-09 | `DonorHistoryControllerTest` | 2 | Donor donation-history page and unauthenticated access. | PASS (user-confirmed) |
| AUTO-MVC-10 | `GuidanceSettingsControllerTest` | 3 | Guidance settings page/update and role restriction. | PASS (user-confirmed) |
| AUTO-MVC-11 | `MatchingControllerTest` | 3 | Matching results, refresh action, and blocked refresh behavior. | PASS (user-confirmed) |
| AUTO-MVC-12 | `NotificationControllerTest` | 4 | Notification list/filter, mark-all-read, and open/read behavior. | PASS (user-confirmed) |
| **Subtotal** | **12 classes** | **47** | | **47 passed** |

### 3.3 Cumulative unit and controller/MVC result across confirmed batches

| Measure | Result |
|---|---:|
| Unit/application-context test classes | 6 |
| Controller/MVC test classes | 12 |
| Unit/application-context and controller/MVC classes | 18 |
| Unit/application-context tests passed | 61 |
| Controller/MVC tests passed | 47 |
| **Subtotal before integration tests** | **108 tests across 18 classes** |
| Failed assertions in final confirmed batches | 0 |
| Errors in final confirmed batches | 0 |
| Skipped in final confirmed batches | 0 |

**Important execution qualification:** 108 is the cumulative total from separately executed and user-confirmed unit/application-context and controller/MVC batches. It is not a claim that one final `mvn test` command was run after all classes were present. Integration results are recorded separately below.

### 3.4 Controller batch history and corrections

| Stage | Tests run | Passed | Failures | Errors | Result |
|---|---:|---:|---:|---:|---|
| Initial eight-class batch | 28 | 22 | 0 | 6 | Test setup/rendering errors |
| Retest after response-fixture corrections | 28 | 26 | 0 | 2 | Remaining Thymeleaf helper bean missing from test slices |
| Final batch after importing application helper/configuration | 28 | 28 | 0 | 0 | PASS (user-confirmed) |

The initial six errors were caused by null mocked view data being rendered by Thymeleaf. The remaining two errors were caused by the `display` helper bean not being included in the `@WebMvcTest` slices. Test fixtures and test-slice imports were corrected; production application code was not changed to address these test setup issues. See `defect-report.md`.

### 3.5 Initial unit-test run and retest

| Stage | Tests run | Passed | Failures | Errors | Result |
|---|---:|---:|---:|---:|---|
| Initial unit-test run | 61 | 59 | 0 | 2 | BUILD FAILURE |
| Retest after notification mock correction | 61 | 61 | 0 | 0 | BUILD SUCCESS (user-confirmed) |

The two initial errors occurred in `DonorMatchingServiceTest` because the mocked notification service returned `null` when `build(...)` had not been stubbed. The test setup was corrected to return a `Notification` object. This is a test setup issue, not a confirmed production defect.

### 3.6 Detailed Blood Compatibility Results

| Coverage | Expected behavior | Actual result | Status |
|---|---|---|---|
| Compatibility lookup for all eight recipient groups | Return configured compatible donor groups. | All eight group lookups passed. | PASS |
| Compatible donor-recipient pair | Return true. | Test passed. | PASS |
| Incompatible donor-recipient pair | Return false. | Test passed. | PASS |
| Null donor | Return false. | Test passed. | PASS |
| Null recipient in `canDonate` | Return false. | Test passed. | PASS |
| Null recipient in `compatibleDonorGroups` | Throw `IllegalArgumentException`. | Test passed. | PASS |

These tests verify configured software rules only, not clinical compatibility.


### 3.7 Service-level and MVC/Security integration test execution

**Execution date:** 29 November 2026 (user-provided terminal output and follow-up confirmation).  
**Command used:**
```powershell
.\mvnw.cmd "-Dtest=RequestMatchingIntegrationTest,NormalRequestApprovalWorkflowIntegrationTest,DonorAcceptanceIntegrationTest,SecurityIntegrationTest,DonationReportingIntegrationTest" test
```

The first combined run compiled the test sources and executed 13 methods. Twelve passed; one assertion failed because `redirectedUrlPattern()` was used for the exact redirect `/login`. The test assertion was corrected to use `redirectedUrl("/login")`. The user subsequently confirmed that all tests passed on rerun. The rerun's full terminal output was not supplied in the record, so this result is recorded as user-confirmed rather than independently log-verified.

| Test class | Methods | Confirmed result |
|---|---:|---|
| `RequestMatchingIntegrationTest` | 2 | PASS |
| `NormalRequestApprovalWorkflowIntegrationTest` | 2 | PASS |
| `DonorAcceptanceIntegrationTest` | 3 | PASS |
| `SecurityIntegrationTest` | 3 | PASS after redirect assertion correction |
| `DonationReportingIntegrationTest` | 3 | PASS |
| **Confirmed integration subtotal** | **13** | **13 passed, 0 failed, 0 errors, 0 skipped** |

A sixth class, `BloodRequestWorkflowIntegrationTest`, contains one method, `criticalRequestCreationShouldGenerateDonorMatchAndNotification`. It combines real `BloodRequestService`, `DonorMatchingService`, and `NotificationService` implementations with mocked repositories. This method is included in the final 122-test full-suite result.

**Integration scope:** service-level orchestration and selected MVC/Spring Security integration using mocked repositories. No actual MySQL/JPA database integration is demonstrated. Repository operations, persistence, database constraints, and transaction behavior against a real database remain unverified.

### 3.8 Final full-suite Maven execution

**Execution date:** 29 November 2026.  
**Command:** `.\mvnw.cmd test` (Windows PowerShell; whitespace inside the code span is not part of the command).  
**Evidence:** `AUTO-E04.png` (the user-provided terminal screenshot is included in `evidence/`).

| Measure | Final result |
|---|---:|
| Tests run | **122** |
| Passed | **122** |
| Failures | **0** |
| Errors | **0** |
| Skipped | **0** |
| Build | **BUILD SUCCESS** |
| Total execution time | **26.101 seconds** |
| Finished timestamp shown in terminal | `2026-11-29T14:24:57+05:00` |

The final full-suite run includes the previously unconfirmed `BloodRequestWorkflowIntegrationTest` method. The earlier separate-batch figures remain as execution history; the final full-suite result is the authoritative overall automated result.

### 3.9 Updated cumulative automated results

| Measure | Confirmed result |
|---|---:|
| Unit/application-context tests | 61 passed |
| Controller/MVC tests | 47 passed |
| Integration tests | 13 passed |
| **Total automated test methods in final full-suite run** | **122 passed** |
| **Test classes represented in final suite** | **24** (6 unit/application-context + 12 MVC + 6 integration) |
| Confirmed failures/errors/skips in final reported batches | 0 / 0 / 0 |
| `BloodRequestWorkflowIntegrationTest` | 1 method; included in final 122-test run |
| Final full-suite run | **Completed – BUILD SUCCESS** |

The final 122-test result comes from one complete `mvn test` run after the integration test class was added. Earlier unit, MVC, and integration batch results are retained above as historical execution records.

## 4. Manual System Testing – Execution Results

The following results were confirmed by the user during manual walkthroughs in the locally running application. The assigned team member must capture and attach evidence. The screenshot collection for these scenarios has been assigned to a teammate. The files are not yet attached in this package; update each evidence status when the teammate supplies them.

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
User confirmed: name and phone can be updated; login email remains read-only; password can be changed; users cannot modify another user's account; requester/donor dashboards isolate each user's own records. **Requester dashboard charts do not work correctly** and remain unresolved (DEF-APP-003; Won't Fix by team decision). Dashboard chart behavior is not a PASS.
**Overall:** PASS (user-confirmed). Evidence pending: ST09-E01 to ST09-E05.

### 4.10 ST-10 – Administrator Dashboard and Access Control
**Related requirements:** FR-03, FR-16, FR-17
User confirmed: admin request filtering/pagination, approve/reject/close actions with reasons, role restrictions, and Critical/Pending Normal queues work. **Administrator dashboard charts do not work correctly** and remain unresolved (DEF-APP-002; Won't Fix by team decision). The chart portion is therefore **FAIL / known limitation**; the other listed admin workflow checks remain user-confirmed PASS. Evidence pending: ST10-E01 to ST10-E05.

## 5. Screenshot and Test Evidence Register

Store evidence under `docs/testing/evidence/`. Use exact filenames. The full-suite screenshot `AUTO-E04.png` is included with this document package. The remaining automated and ST-01 to ST-10 screenshots have been assigned to a teammate for collection and will be added when received; they are not represented as already attached.

### 5.1 Automated Evidence

| Evidence ID | Filename | Evidence required | Status |
|---|---|---|---|
| AUTO-E01 | `AUTO-E01.png` | Final unit/application-context test output: 61 passed, 0 failures, 0 errors. | Pending upload |
| AUTO-E02 | `AUTO-E02.png` | Per-class summary for the six unit/application-context test classes. | Pending upload |
| AUTO-E03 | `AUTO-E03.png` | Final eight-class controller batch: 28 passed, 0 failures, 0 errors. | Pending upload |
| AUTO-E04 | `AUTO-E04.png` | Final full-suite output: 122 passed, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS. | Included in this package |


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
- DEF-APP-001: Critical request timeline did not work/display correctly; user confirms it was corrected. Exact fix reference and separate retest evidence were not supplied.
- DEF-APP-002: Administrator dashboard charts do not work correctly; unresolved and marked Won't Fix by team decision.
- DEF-APP-003: Requester dashboard charts do not work correctly; unresolved and marked Won't Fix by team decision.
- Initial unit-test run: two errors in `DonorMatchingServiceTest` caused by an unstubbed Mockito notification-service mock returning `null`; corrected and retested.
- Initial controller batch: six rendering errors caused by null mocked view data. After realistic DTO/page fixtures were added, two errors remained because the `display` Thymeleaf helper was missing from two MVC test slices.
- The `DisplayFormat` helper and its `TimeConfig` dependency were imported into those test slices; the final eight-class controller batch passed (28 passed, 0 failures, 0 errors).
- These were test setup/configuration issues, not confirmed production application defects; see `DEF-TEST-001` to `DEF-TEST-003`.
- Application-context and unit tests cover only their respective context/business logic; controller/MVC tests cover web-layer behavior.
- Compatibility unit tests do not replace clinical cross-matching.
- Ten manual scenarios are user-confirmed; their screenshot collection is assigned to a teammate and will be attached when returned.
- Do not infer that all FR/NFR requirements have passed from these selected tests.

## 7. Remaining Work Before D6 Closure
1. Final full-suite execution is complete: 122 passed, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS.
2. AUTO-E04 is included. The teammate-assigned collection of remaining automated and ST-01 to ST-10 screenshots is underway; attach and review those files when received.
3. Complete formal UAT with participant/date/tasks/feedback/outcome.
4. Execute remaining non-functional checks: performance target (5,000 donor records and 20 runs if still applicable), usability, responsive design, maintainability review, and browser compatibility.
5. Review functional test cases and RTM mappings; distinguish PASS, PARTIAL, NOT RUN, FAIL and BLOCKED.
6. Keep DEF-APP-002 and DEF-APP-003 documented as Won't Fix; do not claim dashboard chart verification. Attach evidence of the DEF-APP-001 timeline correction if available.
7. Perform final evidence-link and document-consistency review when the assigned evidence is received.
8. Real MySQL/JPA repository and transaction integration remains outside the current automated test scope.

## 8. Overall Status
**Automated testing:** The final full Maven suite completed with 122 tests run, 122 passed, 0 failures, 0 errors, 0 skipped, and BUILD SUCCESS in 26.101 seconds. The suite includes 24 test classes (6 unit/application-context, 12 MVC/controller, and 6 integration).  
**Manual system testing:** Workflow checks were user-confirmed, but the blanket ST-01 to ST-10 PASS statement is qualified by the known defects: critical request timeline issue resolved (DEF-APP-001); administrator and requester dashboard charts remain unresolved/Won't Fix (DEF-APP-002/003). Screenshot collection is assigned to a teammate and will be attached when returned.  
**Defect record:** three test setup/configuration issues corrected and retested; one integration-test assertion was also corrected from `redirectedUrlPattern()` to `redirectedUrl()` after the application returned `/login`. This was a test assertion correction, not a production defect. Application defects recorded: one resolved critical-request timeline issue and two unresolved dashboard chart issues marked Won't Fix.  
**Deliverable 6:** automated execution is complete. Remaining D6 closure work includes formal UAT, outstanding non-functional verification, review of not-run/partial cases, and attachment/review of the screenshot evidence assigned to a teammate. The screenshot task is assigned and is not being treated as a blocker for continuing the remaining D6 work.
