# HemoLink – Test Cases

This document is the detailed test-case register for HemoLink. IDs are stable and are used by the Requirements Traceability Matrix (RTM) and Test Execution Report. A PASS status is recorded only where an execution result has been confirmed. Blank status means not yet executed or not yet evidenced.

## 1. User Accounts and Access

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR01-01 | FR-01 | Open registration; enter valid required user details; submit. | Account is created and confirmation is shown. | | Not run |
| TC-FR01-02 | FR-01 | Submit registration with missing required data and with an already-registered email. | Registration is rejected with suitable validation; no duplicate account is created. | | Not run |
| TC-FR02-01 | FR-02 | Use a registered account; log in, navigate to an authorized page, then log out. | Login succeeds; logout ends the authenticated session. | | Not run |
| TC-FR02-02 | FR-02 | Attempt login with an unknown email and an incorrect password. | Login is rejected without exposing sensitive account details. | | Not run |
| TC-FR03-01 | FR-03 | Log in as a regular user and attempt to open an administrator-only route/action. | Access is denied server-side. | Regular user was confirmed unable to access admin-only pages/actions in ST-10. | PASS (user-confirmed; ST-10; evidence pending) |
| TC-FR03-02 | FR-03 | Open permitted pages as administrator and regular user. | Each role can access only its authorized functions. | Admin dashboard/actions and regular-user restrictions were confirmed in ST-10. | PASS (user-confirmed; ST-10; evidence pending) |

## 2. Donor Profile and Eligibility

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR04-01 | FR-04 | As a regular user, create a donor profile with valid required information. | Profile is saved and linked to the signed-in user. | | Not run |
| TC-FR04-02 | FR-04 | Submit a donor profile with missing or invalid required values. | Invalid data is rejected with validation feedback. | | Not run |
| TC-FR05-01 | FR-05 | Change donor availability to Available and revisit the profile. | Updated availability is persisted and displayed. | | Not run |
| TC-FR05-02 | FR-05 | Change donor availability to Unavailable; initiate a new matching workflow. | Unavailable donor is excluded from new matching. | | Not run |
| TC-FR06-01 | FR-06 | Submit health information that meets configured advisory guidance. | Applicable advisory result and explanation are displayed. | | Not run |
| TC-FR06-02 | FR-06 | Submit information producing Not Advised or Requires Review; acknowledge the advisory and continue. | Advisory is displayed; it does not automatically exclude matching or block acceptance. | Not Advised was displayed; acknowledgement allowed donor to continue. | PASS (user-confirmed; ST-03; evidence pending) |

## 3. Blood Requests and Matching

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR07-01 | FR-07 | As requester, submit a request with valid blood group, units, city/location, urgency, hospital and required date. | Request is saved with unique identifier and requester ownership. | Critical and Normal requests were submitted successfully in ST-01/ST-02. | PASS (user-confirmed; evidence pending) |
| TC-FR07-02 | FR-07 | Submit request with a required field missing. | Request is not saved; validation feedback appears. | | Not run |
| TC-FR08-01 | FR-08 | Submit valid request values and revisit the saved request. | Validated values are stored accurately. | | Not run |
| TC-FR08-02 | FR-08 | Submit zero/negative units or invalid required values. | Invalid request is rejected. | | Not run |
| TC-FR09-01 | FR-09 | Log in as requester and open request history. | Only the signed-in requester's requests and statuses are displayed. | Own-request isolation was confirmed in ST-04 and ST-09. | PASS (user-confirmed; evidence pending) |
| TC-FR09-02 | FR-09 | Attempt to open another user's request or perform a prohibited status change. | Unauthorized access or invalid transition is rejected. | A requester could not access another requester's request in ST-04. | PASS (user-confirmed; evidence pending) |
| TC-FR09-03 | FR-09 | Open a Critical request and inspect its request timeline/progress history. | Timeline events and their order/status are displayed correctly. | Timeline previously failed; user reports correction. Separate retest evidence not supplied. | Fixed (user-confirmed; retest evidence pending) |
| TC-FR10-01 | FR-10 | Evaluate a compatible donor/recipient blood-group pair using configured rules. | Pair is identified as compatible according to project rules. | Automated compatibility tests passed; see AUTO-UT-02. | PASS (automated unit coverage; not a complete clinical test) |
| TC-FR10-02 | FR-10 | Evaluate an incompatible donor/recipient blood-group pair. | Incompatible pair is not treated as compatible. | Automated compatibility tests passed; see AUTO-UT-02. | PASS (automated unit coverage; not a clinical confirmation) |
| TC-FR11-01 | FR-11 | Create Critical request with active, available, compatible same-city donor(s). | Matching starts immediately; no admin approval is required before donor response workflow. | Critical request matched compatible active donors immediately without admin approval. | PASS (user-confirmed; ST-01; evidence pending) |
| TC-FR11-02 | FR-11 | Create Normal request and leave it Pending; then approve as admin. | No matching/notification before approval; matching starts after approval. | No matching/notification while Pending; matching and notification began after approval. | PASS (user-confirmed; ST-02; evidence pending) |
| TC-FR11-03 | FR-11 | Compare matching behavior for unavailable/deactivated donors and donors with Not Advised advisory. | Unavailable/deactivated donors are excluded; advisory alone does not filter matching or block response. | Deactivated donor exclusion confirmed in ST-07; advisory non-blocking confirmed in ST-03. | PASS (user-confirmed partial coverage; evidence pending) |
| TC-FR12-01 | FR-12 | Requester opens matching results for own request before donor consent. | Matching/response information is shown without protected donor identity/contact details. | Anonymous matching results were shown in ST-01. | PASS (user-confirmed; ST-01; evidence pending) |
| TC-FR12-02 | FR-12 | Attempt to access another user's results; view own request with no matches if available. | Other user's results are denied; own no-match state is clear. | Other-request access restriction confirmed in ST-04; no-match state not confirmed. | PARTIAL |

## 4. Notifications, Responses, and Contact Privacy

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR13-01 | FR-13 | Trigger a matching/request event for Critical and Normal requests. | Relevant recipient receives in-app notification at the correct workflow stage. | Critical notification arrived immediately; Normal notification arrived only after approval. | PASS (user-confirmed; ST-01/ST-02; evidence pending) |
| TC-FR13-02 | FR-13 | Open own notification, mark all as read, and attempt access to another user's notification. | Own notification becomes read; unread count updates; other user's notification is inaccessible. | Read/unread, unread count, navigation, mark-all-read, and recipient privacy confirmed in ST-08. | PASS (user-confirmed; evidence pending) |
| TC-FR14-01 | FR-14 | Matched donor opens health-check form, submits responses and accepts. | Advisory is displayed and donor response is recorded. | Health-check displayed Not Advised; acknowledgement and acceptance succeeded. | PASS (user-confirmed; ST-03; evidence pending) |
| TC-FR14-02 | FR-14 | Try to proceed without required acknowledgement and submit a second response for same match. | Required acknowledgement is enforced; duplicate response is prevented. | Acknowledgement was required; duplicate response was prevented. | PASS (user-confirmed; ST-03; evidence pending) |
| TC-FR15-01 | FR-15 | Requester views matching result before donor acceptance and consent. | Donor identity/contact remain hidden. | Contact remained hidden before consent in ST-04. | PASS (user-confirmed; evidence pending) |
| TC-FR15-02 | FR-15 | Donor accepts a specific request and explicitly consents to share contact information; requester opens that request. | Only the associated requester can see permitted donor name/contact details after both conditions. | Requester saw contact details after explicit consent in ST-04. | PASS (user-confirmed; evidence pending) |
| TC-FR15-03 | FR-15 | Check requester isolation and health-data privacy; where possible close/reject/fulfill request or deactivate donor after sharing. | Other requesters cannot access the request; no DOB/weight/health answers/advisory are exposed; disclosure is revoked when SRS-defined conditions occur. | Other-request access and health-information privacy confirmed. Revocation after closure/deactivation was not separately confirmed. | PARTIAL |

## 5. Administration and Donation Outcomes

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR16-01 | FR-16 | Admin opens dashboard; filter requests by status, urgency and city; inspect pagination and charts. | Counts, filtered records and dashboard charts reflect stored system data. | Request filtering/pagination confirmed; administrator dashboard charts do not work correctly (DEF-APP-002). | PARTIAL / FAIL for chart behavior; known Won't Fix |
| TC-FR16-02 | FR-16 | Admin attempts rejection/closure without reason, then supplies a reason. | Reason is required; valid decision is recorded with reason. | Admin approve/reject/close actions with reasons confirmed in ST-10; specific missing-reason rejection not separately confirmed. | PARTIAL |
| TC-FR17-01 | FR-17 | Admin searches donor records using available filters and navigates pages. | Matching donor records and pagination are displayed. | Donor deactivation/reactivation confirmed; search/filter/pagination not separately confirmed. | NOT RUN |
| TC-FR17-02 | FR-17 | Admin deactivates donor with reason; verify matching/response restriction; reactivate; inspect history. | Reason/history retained; deactivated donor cannot match/respond; reactivation restores active status. | All listed behaviors confirmed in ST-07. | PASS (user-confirmed; evidence pending) |
| TC-FR18-01 | FR-18 | Donor records Completed outcome with valid date and positive units within remaining request units. | Outcome is saved; completed units update. | Completed outcome and fulfillment behavior confirmed in ST-05. | PASS (user-confirmed; evidence pending) |
| TC-FR18-02 | FR-18 | Record Not Occurred with zero units/no date; attempt duplicate outcome and units above remaining amount. | Valid Not Occurred is stored; duplicate/excess units are rejected. | Not Occurred, duplicate prevention and excessive-unit validation confirmed in ST-05. | PASS (user-confirmed; evidence pending) |
| TC-FR19-01 | FR-19 | Submit invalid form values in relevant workflows. | Invalid values are rejected with feedback. | Selected validation checks confirmed in ST-05; general form validation not comprehensively tested. | PARTIAL |
| TC-FR19-02 | FR-19 | Attempt operation without required role or ownership. | Operation is denied. | Admin-only access and request/account ownership isolation confirmed in ST-04/ST-09/ST-10. | PASS (user-confirmed; evidence pending) |
| TC-FR19-03 | FR-19 | Attempt invalid status transition and duplicate donor response. | Operation is rejected and records remain consistent. | Duplicate donor response and closed/final status restrictions confirmed in ST-03/ST-06. | PASS (user-confirmed; evidence pending) |

## 6. Account Settings and Dashboards

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR20-01 | FR-20 | Open own settings; update name/phone; inspect login email. | Permitted fields save; login email remains read-only. | Name/phone update and read-only email confirmed in ST-09. | PASS (user-confirmed; evidence pending) |
| TC-FR20-02 | FR-20 | Attempt password change with incorrect current password or invalid new password. | Password change is rejected. | Not separately confirmed. | NOT RUN |
| TC-FR20-03 | FR-20 | Change password using correct current password and valid new password; log in again. | New password is saved securely and works for subsequent login. | Password change confirmed in ST-09; hash verification/subsequent login not separately confirmed. | PARTIAL |
| TC-FR21-01 | FR-21 | Regular user opens dashboard with own requests/activity and charts. | Dashboard shows only that user's records and relevant statistics/charts. | Own-record isolation confirmed; requester dashboard charts do not work correctly (DEF-APP-003). | PARTIAL / FAIL for chart behavior; known Won't Fix |
| TC-FR21-02 | FR-21 | User with donor profile opens dashboard. | Donor-specific status, availability, guidance, requests and donation information are shown. | Donor dashboard own-record isolation confirmed in ST-09; each displayed field not separately inspected. | PARTIAL |
| TC-FR21-03 | FR-21 | User without donor profile opens dashboard. | Clear no-donor-profile state appears without fabricated donor data. | Not separately confirmed. | NOT RUN |

## 7. Non-Functional Test Cases

| Test Case ID | Requirement | Preconditions / Input / Steps | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-NFR01-01 | NFR-01 | Seed 5,000 donor records; run matching 20 times; record each duration and environment. | Average matching time meets the SRS target of no more than 2 seconds; dataset/environment are recorded. | Not executed/recorded. | NOT RUN |
| TC-NFR02-01 | NFR-02 | Attempt unauthenticated and unauthorized access to protected pages/actions; verify server-side enforcement. | Protected resources are denied. | Role-based restrictions confirmed in ST-10; comprehensive security test not completed. | PARTIAL |
| TC-NFR02-02 | NFR-02 | Inspect stored password representation and test invalid authentication. | Passwords are stored as BCrypt hashes; invalid login is rejected. | Not separately verified in recorded test evidence. | NOT RUN |
| TC-NFR03-01 | NFR-03 | View matching results before acceptance and explicit consent. | Donor identity/contact remain hidden. | Confirmed in ST-01/ST-04. | PASS (user-confirmed; evidence pending) |
| TC-NFR03-02 | NFR-03 | Inspect requester and notification views for DOB, weight, health answers, eligibility details and other protected donor data. | Private donor health information is not disclosed. | Health information hidden from requester and notification privacy confirmed in ST-04/ST-08. | PASS (user-confirmed; evidence pending) |
| TC-NFR04-01 | NFR-04 | Submit invalid data and, where safe, interrupt an operation; inspect persisted records. | Errors are handled without partial/corrupt data. | Not executed/recorded. | NOT RUN |
| TC-NFR04-02 | NFR-04 | Refresh/reopen a saved request and verify status/data consistency. | Persisted data and status remain consistent. | Status behavior checked in system scenarios, but refresh/persistence not separately recorded. | NOT RUN |
| TC-NFR05-01 | NFR-05 | Ask a representative user to complete common tasks and record time, confusion and feedback. | Main tasks can be completed; observations and participant feedback are recorded. | Formal usability/UAT evidence not supplied. | NOT RUN |
| TC-NFR06-01 | NFR-06 | Open key pages at desktop and mobile viewport sizes; record screenshots. | Layout remains usable without important content being clipped. | Not executed/recorded. | NOT RUN |
| TC-NFR07-01 | NFR-07 | Review source structure, naming, separation of concerns and maintainability checklist. | Code follows project architecture and conventions. | Not formally assessed in D6. | NOT RUN |
| TC-NFR08-01 | NFR-08 | Run main workflows in each declared supported browser/version. | Main workflows work in the browsers tested. | Browser compatibility evidence not supplied. | NOT RUN |

## 8. Boundary Value Analysis and Equivalence Partitioning

Apply these values to the relevant functional cases. Use actual application/SRS limits.

| Input | Equivalence classes / boundary values |
|---|---|
| Required text fields | Empty, whitespace-only, valid, and over configured maximum length |
| Blood units | Zero, negative, positive valid value, and value greater than remaining request amount |
| Dates | Missing, valid past date, today where allowed, and future date |
| Login | Valid account, wrong password, unknown email, empty fields |
| Donor availability | Available and Unavailable |
| Request urgency | Critical and Normal |
| Donor response | Accept, Decline, duplicate attempt |
| Contact disclosure | Not accepted; accepted without consent; accepted with explicit consent |
| Donation outcome | Completed with valid date/positive units; Not Occurred with zero units/no date; invalid combinations |

Do not assume an unspecified maximum/minimum. Record the actual boundary values used.

## 9. Automated Unit-Test Register

The following six automated test classes were executed. The individual method names for all 61 methods are not reproduced here because the complete source method inventory was not supplied for this document revision. The class-level register records the verified scope and actual aggregate outcome without inventing method-level cases.

| Automated Test ID | Test class | Test methods | Recorded coverage | Expected result | Actual result | Status |
|---|---|---:|---|---|---|---|
| AUTO-UT-01 | `HemolinkApplicationTests` | 1 | Spring application context loads. | Context starts without test error. | 1 passed. | PASS |
| AUTO-UT-02 | `BloodCompatibilityTest` | 6 | Compatibility lookup for eight recipient groups; compatible/incompatible pairs; null donor/recipient behavior; exception for null recipient lookup. | Compatibility rules and null handling match defined behavior. | 6 passed. | PASS |
| AUTO-UT-03 | `RequestStatusPolicyTest` | 17 | Request status transition policy. | Allowed transitions are accepted and prohibited transitions rejected. | 17 passed. | PASS |
| AUTO-UT-04 | `TrendCalculatorTest` | 10 | Trend period and date-bucket calculations. | Trend calculations and date buckets follow configured rules. | 10 passed. | PASS |
| AUTO-UT-05 | `EligibilityAdvisorTest` | 19 | Donor eligibility advisory logic. | Advisory outcomes follow configured rules and remain advisory. | 19 passed. | PASS |
| AUTO-UT-06 | `DonorMatchingServiceTest` | 8 | Donor matching service behavior, including Critical Pending matching and duplicate candidate handling. | Matching behavior and duplicate prevention follow service rules. | 8 passed after test mock setup correction. | PASS |

**Automated total:** 6 classes, 61 test methods, 61 passed, 0 assertion failures, 0 errors, 0 skipped (user-confirmed final Maven run). These are automated test results, not proof that all end-to-end requirements pass.

## 10. Automated Controller / Web-Layer Test Register

These tests use Spring MVC test slices and MockMvc. They verify controller-level behavior and selected view rendering; they are not a substitute for full service/repository integration tests.

| Test ID | Test class | Count | Main coverage | Recorded result |
|---|---|---:|---|---|
| AUTO-MVC-01 | `AuthControllerTest` | 5 | Registration/login entry pages, authentication redirects, and access-denied response. | PASS (user-confirmed) |\n| AUTO-MVC-02 | `BloodRequestControllerTest` | 5 | Request form/list/details, valid submission, and close action. | PASS (user-confirmed) |\n| AUTO-MVC-03 | `DonorRequestControllerTest` | 4 | Donor request list and response/consent/donation-report actions. | PASS (user-confirmed) |\n| AUTO-MVC-04 | `DonorProfileControllerTest` | 5 | Donor profile display/update and availability update. | PASS (user-confirmed) |\n| AUTO-MVC-05 | `AccountControllerTest` | 5 | Account settings, profile update, password change, and validation. | PASS (user-confirmed) |\n| AUTO-MVC-06 | `AdminControllerTest` | 4 | Admin dashboard, access restriction, request queue, and trend response. | PASS (user-confirmed) |\n| AUTO-MVC-07 | `DonorAdminControllerTest` | 4 | Donor administration, access restriction, deactivation, and reactivation. | PASS (user-confirmed) |\n| AUTO-MVC-08 | `DonorAvailabilityControllerTest` | 3 | Donor availability summary page/data and unauthenticated access. | PASS (user-confirmed) |\n| AUTO-MVC-09 | `DonorHistoryControllerTest` | 2 | Donor donation-history page and unauthenticated access. | PASS (user-confirmed) |\n| AUTO-MVC-10 | `GuidanceSettingsControllerTest` | 3 | Guidance settings page/update and role restriction. | PASS (user-confirmed) |\n| AUTO-MVC-11 | `MatchingControllerTest` | 3 | Matching results, refresh action, and blocked refresh behavior. | PASS (user-confirmed) |\n| AUTO-MVC-12 | `NotificationControllerTest` | 4 | Notification list/filter, mark-all-read, and open/read behavior. | PASS (user-confirmed) |\n
**Controller test total:** 12 classes, 47 tests passed across the recorded batches. The final eight-class batch accounted for 28 tests and was confirmed passed.

## 11. Manual System Test Scenarios (ST-01 to ST-10)

The ten scenarios below are the manual end-to-end walkthroughs reported by the user as passed. Detailed evidence files are still to be collected by the assigned team member. Each scenario must be executed against the running application; do not fabricate screenshots or mark a new execution as passed based solely on this document.

### ST-01 – Critical Blood Request and Immediate Donor Matching
**Related requirements:** FR-07, FR-11, FR-12, FR-13, NFR-03  
**Preconditions:** Requester is registered/logged in; at least one active, available, compatible donor exists in the same city; donor account can receive notifications.  
**Test data:** Blood group A+; units 2; urgency Critical; city matching test donor; hospital `Test Hospital`; future required date; details `System testing – ST-01`.  
**Steps and expected results:**
1. Submit the Critical request. Expected: request is saved successfully.
2. Open request details. Expected: request status is correct according to the Critical workflow.
3. Inspect matching results. Expected: compatible active donors are matched immediately.
4. Inspect donor account notifications. Expected: matched donor receives an in-app notification.
5. Inspect requester matching results. Expected: results are anonymous; donor identity/contact remain hidden before acceptance and consent.
6. Verify no admin approval is required to start matching. Expected: matching is not delayed by admin review.
**Recorded result:** User confirmed all six checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST01-E01 to ST01-E04.

### ST-02 – Normal Blood Request and Admin Approval
**Related requirements:** FR-07, FR-11, FR-13, FR-16  
**Preconditions:** Requester, administrator, and compatible active donor accounts exist.  
**Test data:** Blood group B+; units 1; urgency Normal; city matching test donor; hospital `Test Hospital`; future required date; details `System testing – ST-02`.  
**Steps and expected results:**
1. Submit Normal request. Expected: request is created.
2. Inspect initial status. Expected: Pending.
3. Check matching while Pending. Expected: no matching is started.
4. Check donor notification while Pending. Expected: no donor notification is sent.
5. Approve as administrator. Expected: status becomes Approved.
6. Inspect matching. Expected: matching starts after approval.
7. Inspect donor notification. Expected: donor receives notification after approval.
**Recorded result:** User confirmed all seven checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST02-E01 to ST02-E07.

### ST-03 – Donor Response and Eligibility Advisory
**Related requirements:** FR-06, FR-14, FR-19  
**Preconditions:** Donor has a matching request and can access the donor response workflow. Use a separate donor account for the decline path.  
**Steps and expected results:**
1. Open the response workflow. Expected: health-check form appears before acceptance.
2. Submit test health information that produces Not Advised. Expected: advisory result and guidance appear.
3. Review the acknowledgement option and acknowledge. Expected: donor may proceed after acknowledgement; advisory does not itself block acceptance.
4. Accept the request. Expected: acceptance is recorded.
5. Use the separate donor account to decline a matching request. Expected: Declined response is recorded.
6. Attempt a duplicate response for the same donor-request match. Expected: duplicate is prevented.
**Recorded result:** User confirmed all six checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST03-E01 to ST03-E06.

### ST-04 – Donor Consent and Contact Information Disclosure
**Related requirements:** FR-15, NFR-03, FR-09  
**Preconditions:** Requester and matched donor accounts exist; donor can accept and consent for a particular request.  
**Steps and expected results:**
1. Before donor consent, requester opens matching result. Expected: donor contact details are hidden.
2. Donor accepts the relevant request and explicitly consents to share contact details. Expected: acceptance and consent are distinct actions/states.
3. Original requester reopens the request. Expected: only permitted donor name/contact details become visible after both acceptance and consent.
4. Attempt to access another requester's request. Expected: access is denied / request is not visible.
5. Inspect requester-visible donor information. Expected: DOB, weight, health-check answers, and eligibility guidance remain private.
**Recorded result:** User confirmed contact disclosure after consent, request isolation, and health-information privacy. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST04-E01 to ST04-E05.

### ST-05 – Donation Outcome Reporting and Request Fulfillment
**Related requirements:** FR-18, FR-19  
**Preconditions:** Donor has an accepted match; request has a known requested unit amount and remaining amount.  
**Steps and expected results:**
1. Record a Completed outcome with valid date and positive units. Expected: outcome is saved and completed units are added.
2. Record a Not Occurred outcome. Expected: zero units and no donation date are recorded; request remains open unless separately fulfilled.
3. Attempt a duplicate outcome for the same donor-request match. Expected: duplicate is rejected.
4. Attempt to report more units than the request's remaining amount. Expected: validation rejects it.
5. Where multiple donors contribute, record valid partial contributions until total completed units meet requested units. Expected: request becomes Fulfilled only when required units are reached.
**Recorded result:** User confirmed all combined checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST05-E01 to ST05-E04.

### ST-06 – Request Closure and Status Restrictions
**Related requirements:** FR-09, FR-16, FR-19  
**Preconditions:** Administrator account and an open request exist.  
**Steps and expected results:**
1. Admin closes request with a reason. Expected: closure succeeds and reason is recorded.
2. Reopen request details. Expected: status is Closed.
3. Attempt donor response and donation update on closed request. Expected: both are blocked.
4. Attempt normal modification/reopening of fulfilled or rejected request. Expected: prohibited action is blocked.
**Recorded result:** User confirmed all checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST06-E01 to ST06-E03.

### ST-07 – Administrator Donor Management
**Related requirements:** FR-17, FR-11, FR-14  
**Preconditions:** Administrator and active donor accounts exist; a matching request can be used.  
**Steps and expected results:**
1. Admin deactivates donor with a reason. Expected: deactivation is saved with reason.
2. Start a new matching workflow. Expected: deactivated donor is excluded.
3. Attempt donor response as deactivated donor. Expected: response is blocked.
4. Admin reactivates donor. Expected: donor becomes active again.
5. Inspect donor history. Expected: activation/deactivation history and reason are retained.
**Recorded result:** User confirmed all five checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST07-E01 to ST07-E04.

### ST-08 – Notifications
**Related requirements:** FR-13, NFR-03  
**Preconditions:** Test accounts have generated in-app notifications.  
**Steps and expected results:**
1. Open notification list. Expected: relevant notifications appear for the intended recipient.
2. Inspect unread count and unread/read state. Expected: count and state are correct.
3. Open a notification. Expected: it is marked read and navigates to the relevant record.
4. Select Mark all as read. Expected: all recipient's unread notifications become read.
5. Inspect notification content and attempt cross-user access. Expected: recipient privacy is enforced and private donor health information is not exposed.
**Recorded result:** User confirmed all five checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST08-E01 to ST08-E05.

### ST-09 – Account Settings and Data Isolation
**Related requirements:** FR-20, FR-21, FR-09, FR-19  
**Preconditions:** Regular user account with requester and/or donor activity exists.  
**Steps and expected results:**
1. Update account name and phone. Expected: permitted fields save.
2. Inspect login email. Expected: email remains read-only.
3. Change password. Expected: password change succeeds.
4. Attempt to modify another user's account. Expected: unauthorized operation is blocked.
5. Open requester/donor dashboards. Expected: only the signed-in user's relevant records are shown.
**Recorded result:** User confirmed all five checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST09-E01 to ST09-E05.

### ST-10 – Administrator Dashboard and Access Control
**Related requirements:** FR-03, FR-16, FR-17  
**Preconditions:** Admin and regular user accounts exist; requests with Critical and Normal/Pending states exist.  
**Steps and expected results:**
1. Open admin dashboard. Expected: summary counts are displayed correctly.
2. Filter and paginate request list. Expected: filters and page navigation work.
3. Approve, reject, and close requests with reasons. Expected: permitted decisions are recorded with reasons.
4. Attempt admin-only pages/actions as regular user. Expected: access is denied.
5. Inspect Critical and Pending Normal queues. Expected: requests appear in the correct queues.
**Recorded result:** User confirmed all five checks passed. **Status:** PASS (user-confirmed; screenshot evidence pending).  
**Evidence IDs:** ST10-E01 to ST10-E05.

## 12. Additional Database Integration and UAT – Outstanding Register
The final automated suite completed with 122 passed tests, including all 14 methods in the six current integration test classes. These integration tests use mocked repositories and do not verify real MySQL/JPA persistence or transaction behavior. The ten ST scenarios are user-confirmed manual system tests, not a substitute for formal UAT.

| Test ID | Type | Scenario | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| IT-01 | Integration | Controller-to-service request submission and validation. | Valid request persists; invalid request returns validation feedback. | | NOT RUN / evidence not recorded |
| IT-02 | Integration | Service-to-repository donor matching against test database. | Matching uses persisted active/available donor data and configured rules. | | NOT RUN / evidence not recorded |
| IT-03 | Integration | Request status update transaction and persistence. | State changes persist atomically; invalid transition is rejected. | | NOT RUN / evidence not recorded |
| IT-04 | Integration | Notification creation and recipient retrieval. | Notification is persisted and visible only to intended recipient. | | NOT RUN / evidence not recorded |
| UAT-01 | UAT | Representative requester completes registration/login, request submission and tracking. | Participant completes tasks and feedback is recorded. | | NOT RUN / participant evidence pending |
| UAT-02 | UAT | Representative donor reviews request, health advisory, response and consent. | Participant completes tasks and feedback is recorded. | | NOT RUN / participant evidence pending |
| UAT-03 | UAT | Administrator manages request and donor records. | Participant completes tasks and feedback is recorded. | | NOT RUN / participant evidence pending |

## 13. Execution Status Legend
- **PASS:** executed and passed; source of confirmation/evidence must be stated.
- **FAIL:** executed and did not meet expected result; create defect record.
- **PARTIAL:** some but not all expected behavior has been confirmed.
- **NOT RUN:** no execution result has been recorded.
- **BLOCKED:** execution could not proceed because of an identified dependency.
- **Evidence pending:** result is reported, but supporting evidence has not yet been attached.


## 9. Automated Integration Test Register

The following register is based on the integration test source files and the final full-suite Maven result supplied on 29 November 2026. All six classes and 14 methods are included in the successful full-suite execution: 122 tests total, 0 failures, 0 errors, and 0 skipped.

| Integration ID | Test class / method | Integration behavior verified | Execution status |
|---|---|---|---|
| IT-01 | `RequestMatchingIntegrationTest.criticalSubmissionCreatesMatchAndNotifiesCorrectDonor` | Critical request submission, donor match creation, and correct donor notification. | PASS (user-confirmed) |
| IT-02 | `RequestMatchingIntegrationTest.normalSubmissionWaitsForApprovalAndOnlyNotifiesAdmin` | Normal request does not start donor matching before approval; admin notification behavior. | PASS (user-confirmed) |
| IT-03 | `NormalRequestApprovalWorkflowIntegrationTest.approvingNormalRequestShouldStartMatchingAndNotifyMatchedDonor` | Approval starts matching and notifies the matched donor. | PASS (user-confirmed) |
| IT-04 | `NormalRequestApprovalWorkflowIntegrationTest.rejectingNormalRequestShouldNotStartDonorMatching` | Rejection prevents donor matching. | PASS (user-confirmed) |
| IT-05 | `DonorAcceptanceIntegrationTest.looksOkAllowsAcceptanceWithoutAcknowledgement` | Donor with an advisory result of Looks OK can accept without acknowledgement. | PASS (user-confirmed) |
| IT-06 | `DonorAcceptanceIntegrationTest.notAdvisedAllowsAcceptanceAfterAcknowledgement` | Not Advised result permits acceptance after acknowledgement. | PASS (user-confirmed) |
| IT-07 | `DonorAcceptanceIntegrationTest.notAdvisedWithoutAcknowledgementRejectsAcceptance` | Not Advised result without acknowledgement is rejected. | PASS (user-confirmed) |
| IT-08 | `DonationReportingIntegrationTest.partialDonationKeepsCriticalRequestPending` | Partial donation leaves request pending. | PASS (user-confirmed) |
| IT-09 | `DonationReportingIntegrationTest.finalDonationFulfilsCriticalPendingRequest` | Final donation fulfills request when required units are reached. | PASS (user-confirmed) |
| IT-10 | `DonationReportingIntegrationTest.excessiveUnitsAreRejectedBeforeUpdates` | Excessive donation units are rejected before updates. | PASS (user-confirmed) |
| IT-11 | `SecurityIntegrationTest.adminCanReachReviewController` | Administrator can reach the review controller. | PASS (user-confirmed) |
| IT-12 | `SecurityIntegrationTest.regularUserCannotReachReviewController` | Regular user is denied review-controller access. | PASS (user-confirmed) |
| IT-13 | `SecurityIntegrationTest.unauthenticatedRequestRedirectsToLogin` | Unauthenticated request redirects to `/login`. | PASS after assertion correction (user-confirmed) |
| IT-14 | `BloodRequestWorkflowIntegrationTest.criticalRequestCreationShouldGenerateDonorMatchAndNotification` | Real request, matching, and notification services collaborate to create a critical-request match and donor notification. | PASS – included in final 122-test full-suite run |

### Integration test scope limitation

The service-level integration tests instantiate real service classes and mock repository dependencies. The security test exercises MVC/Spring Security behavior with mocked application dependencies. These tests verify service orchestration and selected web/security integration, but they do not establish database integration with MySQL, JPA persistence, repository query correctness, or transaction behavior against a real database.

