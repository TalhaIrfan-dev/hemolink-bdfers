# HemoLink – Test Cases

This document contains the planned test cases for HemoLink. The test case IDs match the IDs listed in the SRS Requirements Traceability Matrix.

**Execution note:** Actual results and status are intentionally left blank. Fill them in only after running each test.

## 1. User Accounts and Access

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR01-01 | FR-01 | Register using valid user details. | Account is created successfully. |  |  |
| TC-FR01-02 | FR-01 | Register with missing or already-registered details. | Registration is rejected with a suitable validation message. |  |  |
| TC-FR02-01 | FR-02 | Log in with valid credentials, then log out. | User is logged in and can log out successfully. |  |  |
| TC-FR02-02 | FR-02 | Log in with incorrect credentials. | Login is rejected with a generic error message. |  |  |
| TC-FR03-01 | FR-03 | Regular user attempts to open an administrator-only page. | Access is denied. |  |  |
| TC-FR03-02 | FR-03 | Administrator opens an authorized admin page; regular user opens their own dashboard. | Each user can access the pages allowed for their role. |  |  |

## 2. Donor Profile and Eligibility

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR04-01 | FR-04 | Create a donor profile with valid required information. | Profile is saved and linked to the logged-in user. |  |  |
| TC-FR04-02 | FR-04 | Submit a donor profile with missing or invalid information. | Invalid profile data is rejected with validation messages. |  |  |
| TC-FR05-01 | FR-05 | Change donor availability to Available. | Availability is updated and reflected in the profile. |  |  |
| TC-FR05-02 | FR-05 | Change donor availability to Unavailable and check matching. | Donor is not included in new matching results. |  |  |
| TC-FR06-01 | FR-06 | Submit health information that meets the configured advisory guidance. | System displays the applicable advisory result and explanation. |  |  |
| TC-FR06-02 | FR-06 | Submit information that produces Not Advised or Requires Review. | System displays the advisory result; it does not automatically prevent matching or acceptance. | System displayed Not Advised; donor acknowledged the advisory and was allowed to continue with the response. | PASS (user-confirmed system test; ST-03) |

## 3. Blood Requests and Matching

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR07-01 | FR-07 | Submit a request with valid blood group, units, location, and urgency. | Request is saved with a unique ID and linked to the requester. |  |  |
| TC-FR07-02 | FR-07 | Submit a request with required information missing. | Request is not submitted and validation messages are shown. |  |  |
| TC-FR08-01 | FR-08 | Submit valid request values, including valid units and location. | Request data is validated and stored correctly. |  |  |
| TC-FR08-02 | FR-08 | Enter invalid values, such as zero/negative units or invalid required fields. | Invalid request is rejected. |  |  |
| TC-FR09-01 | FR-09 | Requester views their own request history. | Only that requester's requests and statuses are displayed. |  |  |
| TC-FR09-02 | FR-09 | User attempts to access another user's request or perform a disallowed status change. | Unauthorized access or invalid status change is rejected. |  |  |
| TC-FR10-01 | FR-10 | Check matching using a compatible blood group. | Compatibility is identified according to the project's documented blood-group rules. |  |  |
| TC-FR10-02 | FR-10 | Check matching using an incompatible blood group. | Incompatible donor is not included. |  |  |
| TC-FR11-01 | FR-11 | Submit a Critical request with eligible active and available donor records. | Matching starts immediately without waiting for admin approval. | Critical request was created with the correct status; compatible active donors appeared immediately without admin approval. | PASS (user-confirmed system test; ST-01) |
| TC-FR11-02 | FR-11 | Submit a Normal request and leave it Pending. | Matching and donor responses remain unavailable until admin approval. | Normal request remained Pending; matching and donor notification were absent before approval. After admin approval, matching started and donor notification was received. | PASS (user-confirmed system test; ST-02) |
| TC-FR11-03 | FR-11 | Check matching with unavailable, deactivated, or advisory Not Advised donors. | Unavailable and deactivated donors are excluded; advisory result alone does not exclude an otherwise matching donor. |  |  |
| TC-FR12-01 | FR-12 | Requester views matching results for their own request. | Match counts and response counts are displayed without donor names or contact details. | Requester viewed anonymous matching results; donor identity and contact information remained hidden before acceptance/consent. | PASS (user-confirmed system test; ST-01) |
| TC-FR12-02 | FR-12 | Open another user's results or check a request with no matches. | Private results are denied; own request shows a clear no-match message when applicable. |  |  |

## 4. Notifications, Responses, and Contact Privacy

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR13-01 | FR-13 | Generate a matching or request-related event. | Relevant user receives the correct in-app notification. | Matched donor received an in-app notification for the Critical request; for the Normal request, notification was withheld while Pending and delivered after approval. | PASS (user-confirmed system tests; ST-01 and ST-02) |
| TC-FR13-02 | FR-13 | Open a notification, mark all as read, and attempt to access another user's notification. | Own notification is marked read; unread count updates; another user's notification is inaccessible. |  |  |
| TC-FR14-01 | FR-14 | Matched donor completes the health-check form and accepts a request. | Advisory guidance is shown and the response is recorded. | Health-check form displayed Not Advised; donor acknowledged the advisory and acceptance was recorded. | PASS (user-confirmed system test; ST-03) |
| TC-FR14-02 | FR-14 | Donor attempts acceptance without required health-check acknowledgement, or submits a second response. | Required acknowledgement is enforced and duplicate response is rejected. | Not Advised acknowledgement was required to proceed; a second response for the same donor-request match was prevented. | PASS (user-confirmed system test; ST-03) |
| TC-FR15-01 | FR-15 | Requester views donor contact details before donor acceptance and consent. | Contact details remain hidden. | Requester saw anonymous matching results and could not see donor identity/contact details before donor response and consent. | PASS (user-confirmed system test; ST-01) |
| TC-FR15-02 | FR-15 | Donor accepts and explicitly consents to sharing contact details. | Contact details become visible only to the requester of that request. |  |  |
| TC-FR15-03 | FR-15 | Request is closed/rejected/fulfilled or donor is deactivated after contact sharing. | Contact details become inaccessible again; disclosure record remains available to authorized administration. |  |  |

## 5. Administration and Donation Outcomes

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR16-01 | FR-16 | Administrator opens dashboard and filters requests by status, urgency, or city. | Dashboard values and filtered request results are displayed from system records. |  |  |
| TC-FR16-02 | FR-16 | Administrator rejects a request or closes a permitted request without a reason. | Operation is rejected until a reason is provided. |  |  |
| TC-FR17-01 | FR-17 | Administrator searches donor records using available filters. | Matching donor records are displayed with pagination. |  |  |
| TC-FR17-02 | FR-17 | Administrator deactivates/reactivates a donor with a reason. | Status history and reason are recorded; donor receives a notification; deactivated donor cannot match or respond. |  |  |
| TC-FR18-01 | FR-18 | Donor reports a completed donation with a valid date and positive units within the remaining request amount. | Outcome is saved and fulfilled units are updated. |  |  |
| TC-FR18-02 | FR-18 | Submit a duplicate outcome, a future/missing date, invalid units, or NOT_OCCURRED with non-zero units/date. | Invalid or duplicate outcome is rejected; a valid NOT_OCCURRED report records zero units and no date. |  |  |
| TC-FR19-01 | FR-19 | Submit invalid form data. | System rejects the input and displays an appropriate message. |  |  |
| TC-FR19-02 | FR-19 | Attempt an operation without the required role or ownership. | System denies the operation. |  |  |
| TC-FR19-03 | FR-19 | Attempt an invalid status transition or duplicate donor response. | System rejects the operation and preserves data consistency. |  |  |

## 6. Account Settings and Dashboards

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-FR20-01 | FR-20 | View account settings and update name or phone with valid values. | Own account details are displayed and permitted changes are saved; email remains read-only. |  |  |
| TC-FR20-02 | FR-20 | Change password using an incorrect current password or invalid new password. | Password change is rejected. |  |  |
| TC-FR20-03 | FR-20 | Change password using the correct current password and a valid different password. | New password is saved as a BCrypt hash and works for subsequent login. |  |  |
| TC-FR21-01 | FR-21 | Regular user opens the dashboard with their own requests and activity. | Dashboard statistics and chart show only that user's information. |  |  |
| TC-FR21-02 | FR-21 | User with a donor profile opens the dashboard. | Donor status, availability, guidance, pending/accepted requests, and donation information are displayed. |  |  |
| TC-FR21-03 | FR-21 | User without a donor profile opens the dashboard. | No-profile state is displayed without fabricated donor information. |  |  |

## 7. Non-Functional Test Cases

| Test Case ID | Requirement | Test description / input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| TC-NFR01-01 | NFR-01 | Run matching 20 times using 5,000 seeded donor records and record execution times. | Average matching time is no more than 2 seconds; machine and dataset details are recorded. |  |  |
| TC-NFR02-01 | NFR-02 | Attempt unauthorized access to protected pages and actions. | Backend authorization prevents access. |  |  |
| TC-NFR02-02 | NFR-02 | Check password storage and authentication behavior. | Passwords are stored as BCrypt hashes and invalid login is rejected. |  |  |
| TC-NFR03-01 | NFR-03 | View matching results before donor acceptance and consent. | Donor identity and contact details are not exposed. |  |  |
| TC-NFR03-02 | NFR-03 | Check notification and requester views for private donor information. | Health-check information and protected donor details are not disclosed. |  |  |
| TC-NFR04-01 | NFR-04 | Submit invalid data or interrupt an operation where practical. | System handles the error without corrupting saved records. |  |  |
| TC-NFR04-02 | NFR-04 | Refresh or revisit a saved request and its status. | Stored information and status remain consistent. |  |  |
| TC-NFR05-01 | NFR-05 | Ask a team member to complete common tasks using the interface. | Main tasks can be completed and usability observations are recorded. |  |  |
| TC-NFR06-01 | NFR-06 | Open the application at desktop and mobile-sized browser widths. | Pages remain usable without important content being cut off. |  |  |
| TC-NFR07-01 | NFR-07 | Review project source code and folder organization. | Code follows the project's chosen structure and naming conventions. |  |  |
| TC-NFR08-01 | NFR-08 | Open the application in the selected supported browsers. | Main pages and workflows work in the browsers tested. |  |  |

---

## 8. Boundary and Equivalence Tests

The following are examples of values to include while executing relevant test cases:

| Input | Equivalence classes / boundary values to check |
|---|---|
| Required text fields | Empty, valid text, whitespace-only, over the allowed length (if a limit exists). |
| Number of blood units | Zero, negative, valid positive value, and value greater than the remaining request amount. |
| Date fields | Missing date, valid past date, today (where allowed), and future date. |
| Login details | Valid account, incorrect password, unknown email, and empty fields. |
| Donor availability | Available and Unavailable. |
| Request urgency | Critical and Normal. |
| Donor response | Accept, Decline, and duplicate response attempt. |
| Contact sharing | Not accepted, accepted without consent, and accepted with explicit consent. |

Use the actual validation limits defined by the application and SRS when selecting boundary values. Do not assume a limit that is not specified.

## 9. Unit, Integration, System, and UAT Coverage

- **Unit tests:** Test individual validation, matching, eligibility guidance, and donation calculation methods.
- **Integration tests:** Test important connections such as controller-to-service, service-to-repository, and database operations.
- **System tests:** Execute the end-to-end workflows described in the test cases above.
- **UAT:** Ask representative regular users and an administrator to try registration, donor profile management, request submission, donor response, and request administration. Record their feedback and issues.

