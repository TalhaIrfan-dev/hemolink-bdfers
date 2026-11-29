# HemoLink — Non-Functional Test Procedure and Execution Record

## 1. Purpose

This document provides executable procedures and recording tables for verifying the non-functional requirements (NFR-01 to NFR-08) in the consolidated HemoLink SRS.

**Execution status:** This document is a prepared test protocol. Unless an actual result and evidence reference are entered, the test is **NOT RUN**. No non-functional test is considered passed merely because its procedure has been documented.

## 2. Test Environment Record

Complete this section before executing tests.

| Environment item | Actual value |
|---|---|
| Application version / Git commit | Pending |
| Test date and time | Pending |
| Operating system and version | Pending |
| CPU / processor | Pending |
| Installed RAM | Pending |
| Java version | Pending |
| Spring Boot version | Pending |
| MySQL version | Pending |
| Browser and version | Pending |
| Database configuration (non-secret) | Pending |
| Test dataset source / seed script | Pending |
| Tester | Pending |

Do not include passwords, secrets, real personal data, or real patient information in this record. Use synthetic test data.

## 3. NFR Execution Summary

| Requirement | SRS target | Test procedure | Current status |
|---|---|---|---|
| NFR-01 Performance | Matching over 5,000 seeded donor records: average no more than 2 seconds across 20 runs; standard pages within 3 seconds; 10 simultaneous users without errors under defined conditions. | NFR-01 below | NOT RUN |
| NFR-02 Security | Salted password hashes, parameterized queries, escaped output, server-side authorization, 30-minute inactivity session expiry. | NFR-02 below | PARTIAL — selected role-access behavior has been exercised; complete NFR verification is not evidenced |
| NFR-03 Privacy | Donor name/phone hidden until acceptance and explicit consent; private eligibility data never disclosed; sample data only. | NFR-03 below | PARTIAL/PASS only for the specific checks recorded in the test execution report; full privacy review remains |
| NFR-04 Reliability | Invalid inputs/unexpected errors do not expose internal details or corrupt records; no HTTP 500 during defined negative suite; multi-step database updates consistent. | NFR-04 below | NOT RUN |
| NFR-05 Usability | At least 80% of predefined tasks completed without assistance by at least 3 non-team testers; first-time request within 3 minutes; clear validation messages. | NFR-05 below | PENDING UAT |
| NFR-06 Responsive Design | Main pages usable at minimum 360 px and adapt to desktop, tablet and mobile sizes. | NFR-06 below | NOT RUN |
| NFR-07 Maintainability | Centralized configurable values; reference-date support; peer review for each merge; configured Clock used consistently for date/time-dependent services. | NFR-07 below | NOT RUN — review evidence to be collected |
| NFR-08 Compatibility | Core workflows supported in latest stable Chrome and at least one of Edge or Firefox. | NFR-08 below | NOT RUN |

## 4. Detailed Test Procedures

### 4.1 NFR-01 — Performance

**SRS acceptance targets**
- Use 5,000 seeded donor records.
- Execute matching 20 times.
- Average matching time must be no more than 2 seconds.
- Standard pages must load within 3 seconds.
- Support 10 simultaneous users without errors under the defined test conditions.
- Record machine specifications and dataset size.

**Procedure**
1. Prepare a dedicated test database containing at least 5,000 synthetic donor records with realistic distributions of blood groups, cities, availability and active status.
2. Record the exact seed method, record count and environment details.
3. Select a repeatable blood request and matching criteria. Ensure the same test conditions are used for every run.
4. Execute the matching operation 20 times. Record each measured duration in seconds.
5. Calculate the arithmetic mean: `sum of 20 run durations / 20`.
6. Measure representative standard pages using a consistent method and record the page and measurement method.
7. Conduct a controlled 10-simultaneous-user test using an agreed tool or coordinated test sessions. Record duration, requests/actions, response errors and environment.
8. Preserve raw measurements and relevant logs.

**Matching run record**

| Run | Duration (seconds) | Result / notes |
|---:|---:|---|
| 01 | Pending | Pending |
| 02 | Pending | Pending |
| 03 | Pending | Pending |
| 04 | Pending | Pending |
| 05 | Pending | Pending |
| 06 | Pending | Pending |
| 07 | Pending | Pending |
| 08 | Pending | Pending |
| 09 | Pending | Pending |
| 10 | Pending | Pending |
| 11 | Pending | Pending |
| 12 | Pending | Pending |
| 13 | Pending | Pending |
| 14 | Pending | Pending |
| 15 | Pending | Pending |
| 16 | Pending | Pending |
| 17 | Pending | Pending |
| 18 | Pending | Pending |
| 19 | Pending | Pending |
| 20 | Pending | Pending |
| **Average** | **Pending** | **Target: <= 2.00 seconds** |

**Page-load record**

| Page | Measurement method | Duration | Target | Status |
|---|---|---:|---:|---|
| Public home / tracking entry page | Pending | Pending | <= 3 seconds | NOT RUN |
| Login page | Pending | Pending | <= 3 seconds | NOT RUN |
| User dashboard | Pending | Pending | <= 3 seconds | NOT RUN |
| Admin dashboard | Pending | Pending | <= 3 seconds | NOT RUN |

**Concurrent-user record**

| Concurrent users | Workload / duration | Errors observed | Response observations | Status |
|---:|---|---|---|---|
| 10 | Pending | Pending | Pending | NOT RUN |

**Pass rule:** The matching average is <= 2.00 seconds, measured standard pages are each <= 3 seconds, and the 10-user test completes without errors under the recorded conditions. Report each sub-target separately; do not declare the whole NFR passed if any required sub-target is untested or fails.

### 4.2 NFR-02 — Security

**Procedure**
1. Inspect the database representation of test-user passwords. Confirm that plaintext passwords are not stored and that the configured salted password-hashing mechanism is used (the project uses BCrypt).
2. Review repository/data-access code for parameterized query use. Record the reviewed files and reviewer.
3. Submit safe SQL-injection test strings into relevant input fields (for example, login and search fields) using synthetic data. Verify they are treated as input and do not bypass authentication or alter query behavior.
4. Inspect output handling for user-controlled text. Verify that HTML/script-like input is rendered as text or safely encoded rather than executed.
5. Test protected pages/actions while unauthenticated and as a regular user without administrator privileges. Verify server-side authorization, not only hidden navigation links.
6. Verify that a session expires after 30 minutes of inactivity. Record how inactivity was measured and whether re-authentication is required.
7. Record each tested route/action and evidence. Avoid destructive payloads or testing against production data.

| Check ID | Security check | Expected result | Actual result / evidence | Status |
|---|---|---|---|---|
| SEC-01 | Stored password inspection | Salted password hash; no plaintext password | Pending | NOT RUN |
| SEC-02 | Parameterized query code review | User input is bound/parameterized; no unsafe query concatenation | Pending | NOT RUN |
| SEC-03 | SQL injection input checks | Input does not bypass authentication or manipulate queries | Pending | NOT RUN |
| SEC-04 | Output encoding check | User-controlled content is safely escaped | Pending | NOT RUN |
| SEC-05 | Unauthenticated protected-route access | Access denied or redirected to login | Selected automated security tests passed; broader route review pending | PARTIAL |
| SEC-06 | Regular-user access to admin functions | Server denies access | Selected automated security tests passed; broader route review pending | PARTIAL |
| SEC-07 | Session inactivity timeout | Session expires after 30 minutes of inactivity | Pending | NOT RUN |

### 4.3 NFR-03 — Privacy

**Procedure**
1. Use synthetic requester and donor accounts.
2. Open matching results before donor acceptance and explicit consent. Confirm donor name and phone are not disclosed to the requester.
3. Accept the relevant request as the donor but do not provide contact-sharing consent. Confirm contact remains hidden.
4. Record explicit consent separately as the donor. Confirm contact is disclosed only to the requester associated with that request.
5. Check requester pages, dashboards, notifications and request details for donor date of birth, weight, health-check answers and other private eligibility information.
6. Verify that another requester cannot access the donor contact details or request-specific private information.
7. Verify contact details become inaccessible when the request is closed, rejected or fulfilled, as required by the SRS.
8. Review test data and confirm only dummy/sample personal data is used.

| Check ID | Privacy check | Expected result | Actual result / evidence | Status |
|---|---|---|---|---|
| PRI-01 | Before donor acceptance | Name and phone hidden | Confirmed in recorded ST-01/ST-04 checks; screenshot evidence pending | PASS (user-confirmed) |
| PRI-02 | Accepted without consent | Name and phone remain hidden | Pending separate confirmation | NOT RUN |
| PRI-03 | Accepted with explicit consent | Contact visible only to associated requester | Confirmed in recorded ST-04; screenshot evidence pending | PASS (user-confirmed) |
| PRI-04 | Requester views private health/eligibility data | DOB, weight and health answers are not disclosed | Confirmed in recorded ST-04/ST-08 checks; screenshot evidence pending | PASS (user-confirmed) |
| PRI-05 | Another requester attempts access | Access denied; no protected details disclosed | Pending separate confirmation | NOT RUN |
| PRI-06 | Request closed/rejected/fulfilled | Previously disclosed contact becomes inaccessible | Pending separate confirmation | NOT RUN |
| PRI-07 | Test data review | Only synthetic/sample personal data is used | Pending review | NOT RUN |

A recorded PASS applies only to the specific scenario already confirmed; it does not imply that every privacy condition has been verified.

### 4.4 NFR-04 — Reliability

**Procedure**
1. Execute the planned negative test cases using invalid, missing, malformed and boundary input.
2. Record every HTTP response and application error. Confirm the defined negative test suite produces no HTTP 500 responses.
3. Confirm error pages/messages do not expose stack traces, SQL statements, file paths, credentials or other internal technical details.
4. For multi-step operations, capture relevant records/statuses before and after execution.
5. Where safe and supported, simulate a failure at an appropriate stage of a multi-step update in a non-production test environment. Verify that the operation does not leave partially updated or inconsistent records.
6. Reopen/refresh saved requests and verify persisted status and values remain consistent.
7. Review logs for exceptions and correlate them with test IDs.

| Check ID | Reliability check | Expected result | Actual result / evidence | Status |
|---|---|---|---|---|
| REL-01 | Invalid form/input suite | Validation response; no HTTP 500 | Pending | NOT RUN |
| REL-02 | Unexpected error response | No stack trace or internal technical details shown to user | Pending | NOT RUN |
| REL-03 | Multi-step update consistency | Related records/statuses remain consistent; no partial update | Pending | NOT RUN |
| REL-04 | Refresh/reopen saved request | Stored values and status remain consistent | Pending | NOT RUN |

### 4.5 NFR-05 — Usability

Formal participant execution is documented separately in `uat-report.md`.

**Required procedure**
1. Recruit at least three people who are not members of the development team.
2. Provide each participant with synthetic test credentials and a brief neutral task instruction.
3. Ask each participant to complete the predefined UAT tasks without coaching.
4. Record success, assistance, duration, difficulties and feedback for each task.
5. Time the first-time requester task from the start of the request workflow until successful submission.
6. Inspect validation messages to ensure they identify the affected field and explain the applicable rule.
7. Calculate: `(tasks completed without assistance / total applicable tasks attempted) × 100`.

**Acceptance:** At least 80% unassisted task completion across the predefined tasks by at least three non-team testers; first-time request submission within 3 minutes; validation messages identify the field and explain the rule.

**Current status:** PENDING UAT. Do not enter participant names, results, feedback or completion times until actual sessions occur.

### 4.6 NFR-06 — Responsive Design

**Procedure**
1. Open the application in browser developer tools or an equivalent viewport emulator.
2. Test the main pages at a viewport width of 360 CSS pixels.
3. Also test representative tablet and desktop widths. Record exact viewport dimensions.
4. Inspect public pages, login/registration, user dashboard, donor profile, request forms, matching/request views and admin pages.
5. Verify that primary actions remain usable, text is readable, forms and tables do not hide essential information, and horizontal overflow does not prevent core tasks.
6. Capture genuine screenshots for each tested viewport and page.

| Check ID | Viewport | Pages / workflow | Observations | Evidence | Status |
|---|---|---|---|---|---|
| RWD-01 | 360 px wide | Main pages and core forms | Pending | Pending | NOT RUN |
| RWD-02 | Tablet viewport (record exact size) | Main pages and core forms | Pending | Pending | NOT RUN |
| RWD-03 | Desktop viewport (record exact size) | Main pages and core forms | Pending | Pending | NOT RUN |

**Pass rule:** Main pages remain usable at 360 px minimum width and adapt to the tested desktop/tablet/mobile viewports without essential content or actions becoming inaccessible.

### 4.7 NFR-07 — Maintainability

**Procedure**
1. Review the source structure against the documented architecture and responsibility separation.
2. Identify configurable values such as donor eligibility thresholds and verify they are centralized rather than duplicated as unexplained literals.
3. Review date-dependent eligibility calculations and verify a reference date can be supplied for repeatable tests.
4. Review date/time-dependent services for consistent use of the configured `Clock`, where applicable.
5. Review GitHub pull requests/merge history and confirm each code merge has a review by another team member.
6. Record findings with file paths, PR references and review dates. Do not infer maintainability solely from the existence of unit tests.

| Check ID | Maintainability check | Expected result | Actual result / evidence | Status |
|---|---|---|---|---|
| MAI-01 | Centralized configuration | Configurable thresholds/rules maintained centrally | Pending review | NOT RUN |
| MAI-02 | Reference-date support | Date-dependent eligibility calculations are repeatable with a supplied reference date | Unit tests exist; formal NFR review pending | PARTIAL |
| MAI-03 | Configured Clock usage | Relevant date/time-dependent services consistently use configured Clock | Pending review | NOT RUN |
| MAI-04 | Peer review for merges | Each code merge has another team member's review record | Pending PR audit | NOT RUN |
| MAI-05 | Architecture/source organization | Responsibilities and dependencies are understandable and appropriately separated | Pending review | NOT RUN |

### 4.8 NFR-08 — Compatibility

**Procedure**
1. Record exact browser names, versions, operating system and test date.
2. Use the latest stable Google Chrome available at the time of testing.
3. Use at least one of the following as the second browser: Microsoft Edge or Mozilla Firefox.
4. In each browser, execute registration, login, donor profile management, blood request submission, matching and administration workflows.
5. Record visual issues, JavaScript errors, navigation problems, form behavior and workflow failures.
6. Capture screenshots or concise test logs for each browser.

| Workflow | Chrome (version/result) | Edge or Firefox (version/result) | Evidence | Status |
|---|---|---|---|---|
| Registration | Pending | Pending | Pending | NOT RUN |
| Login/logout | Pending | Pending | Pending | NOT RUN |
| Donor profile management | Pending | Pending | Pending | NOT RUN |
| Blood request submission | Pending | Pending | Pending | NOT RUN |
| Matching workflow | Pending | Pending | Pending | NOT RUN |
| Administration workflow | Pending | Pending | Pending | NOT RUN |

**Pass rule:** All listed core workflows operate in the latest stable Chrome and at least one of Edge or Firefox, with no unresolved compatibility defect preventing the workflow.

## 5. Defect and Retest Recording

Any failure discovered during these checks must be entered in `defect-report.md` with:
- Unique defect ID.
- Requirement and test case ID.
- Description and reproducible steps.
- Expected and actual result.
- Severity and priority.
- Environment and evidence reference.
- Status, correction details and retest result.

Do not classify a test setup issue as a production defect unless the application itself is shown to be faulty.

## 6. Evidence Naming Convention

Store genuine evidence in `docs/testing/evidence/`.

Suggested prefixes:
- `PERF-` — performance timing and concurrent-user results.
- `SEC-` — security checks and code-review evidence.
- `PRI-` — privacy scenarios.
- `REL-` — reliability and negative-test evidence.
- `UAT-` — participant task records and feedback (see `uat-report.md`).
- `RWD-` — responsive viewport screenshots.
- `MAI-` — maintainability/code-review evidence.
- `COMP-` — browser compatibility screenshots and records.

Example: `PERF-01-matching-run-summary.png`. Use actual filenames and do not claim evidence is attached until it exists.

## 7. Overall Non-Functional Test Decision

| Requirement | Result | Evidence reference | Outstanding action |
|---|---|---|---|
| NFR-01 | NOT RUN | Pending | Execute 5,000-record/20-run, page-load and 10-user checks |
| NFR-02 | PARTIAL | Selected automated security tests; evidence pending | Complete hash, query, output encoding and 30-minute timeout checks |
| NFR-03 | PARTIAL | ST-01/ST-04/ST-08 user-confirmed; evidence pending | Execute remaining consent, cross-requester and terminal-state privacy checks |
| NFR-04 | NOT RUN | Pending | Execute negative suite, HTTP 500 and consistency checks |
| NFR-05 | PENDING UAT | `uat-report.md` | Recruit at least three non-team testers and execute UAT |
| NFR-06 | NOT RUN | Pending | Test 360 px, tablet and desktop layouts |
| NFR-07 | PARTIAL | Existing automated tests; formal review pending | Complete configuration, Clock and PR review audit |
| NFR-08 | NOT RUN | Pending | Test Chrome and Edge or Firefox |

**Overall decision:** NOT YET ACCEPTED. The non-functional test protocol is prepared, but the remaining NFR execution evidence must be collected before making an overall acceptance decision.
