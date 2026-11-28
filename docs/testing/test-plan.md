# HemoLink – Test Plan

## 1. Introduction
This plan defines the testing approach for **HemoLink – Blood Donor Finder and Emergency Request System (BDFERS)**. Testing evaluates the implemented system against the reconciled Software Requirements Specification (SRS), identifies defects, and records evidence. Test results must be based on actual execution; a planned test is not a passed test.

## 2. Testing Objectives
- Verify the functional requirements and important user workflows.
- Verify authorization, ownership checks, and privacy controls.
- Verify validation, business rules, and data integrity.
- Identify, classify, correct, and retest defects.
- Assess relevant non-functional qualities where measurable.
- Maintain traceability from SRS requirements to test cases and execution evidence.

## 3. Scope of Testing
The scope includes:
- Registration, authentication, logout, and role-based access.
- Donor profile and availability management.
- Advisory donor eligibility assessment.
- Blood request submission, validation, tracking, and status management.
- Blood-group compatibility and donor matching.
- Critical and Normal request workflows.
- Donor health-check, accept/decline response, and duplicate-response prevention.
- Explicit donor consent and controlled contact disclosure.
- Donation outcome reporting, partial contributions, and request fulfillment.
- In-app notifications and notification privacy.
- Administrator request and donor management.
- Account settings and requester/donor dashboards.
- Selected non-functional requirements: performance, security, privacy, reliability, usability, responsiveness, maintainability, and browser compatibility.

Out of scope are clinical validation of blood compatibility or medical suitability, external hospital/blood-bank integrations, email/SMS/push notifications, GPS/live maps, and other features excluded by the SRS.

## 4. Testing Levels and Types

| Testing type | Purpose | Primary records |
|---|---|---|
| Unit testing | Verify individual methods/classes and business rules in isolation. | Automated test source and Maven/Surefire results |
| Integration testing | Verify connected components such as controllers, services, repositories, and database operations. | Integration test cases and execution report |
| System testing | Verify complete workflows in the running application against the SRS. | ST-01 to ST-10 in `test-cases.md` |
| User Acceptance Testing (UAT) | Obtain user/administrator feedback on representative tasks and acceptance. | UAT scenarios, participant/date, feedback and outcome |
| Non-functional testing | Evaluate measurable quality attributes such as performance, security, usability, responsiveness and compatibility. | NFR test cases and measured evidence |

## 5. Test Design Techniques
- **Positive testing:** valid inputs and authorized workflows.
- **Negative testing:** invalid inputs, unauthorized access, and prohibited transitions.
- **Boundary Value Analysis (BVA):** values at, below, and above specified limits.
- **Equivalence Partitioning (EP):** representative valid and invalid input classes.
- **State-transition testing:** request statuses and donor response lifecycle.
- **Decision/condition testing:** consent, request urgency, availability, and eligibility-advisory rules.

Use only limits defined by the SRS or implementation; do not invent validation thresholds.

## 6. Test Environment
The recorded automated environment is:
- Java runtime shown in test log: Java 23.0.2.
- Java compilation target: Java 21.
- Spring Boot application.
- Maven Wrapper.
- JUnit 5, Spring Boot Test, and Mockito.
- MySQL 9.2 as shown in the local test log; active profile `local`.
- Windows PowerShell command: `.\mvnw.cmd test`.

Manual system testing was performed in the locally running HemoLink web application. The exact browser/version and machine details were not recorded and should be added by the team member if available. Do not publish passwords or real personal/health information in evidence.

## 7. Test Data
Use synthetic/sample data only:
- Administrator and regular-user accounts.
- Donor profiles covering blood groups, cities, and availability states.
- Critical and Normal blood requests.
- Valid and invalid request values.
- Donor health-check/advisory responses.
- Accept, decline, and duplicate response attempts.
- Consent granted/not granted states.
- Completed and Not Occurred donation outcomes, including partial contributions.
- Notifications and account-setting values.

The ST-01/ST-02 walkthrough used A+ / 2 units / Critical and B+ / 1 unit / Normal respectively, with same-city test donors, Test Hospital, and future required dates. Avoid reusing personal data.

## 8. Test Responsibilities
The project team is responsible for preparing and reviewing test cases, executing assigned tests, recording actual results, capturing evidence, reporting defects, and retesting corrections. The person assigned screenshot collection must execute the referenced scenarios rather than merely create illustrative screenshots. A reviewer should verify IDs, evidence links, and consistency with the SRS before closure.

## 9. Entry and Exit Conditions
### Entry conditions
- The relevant feature is implemented and available.
- Application and required database are running.
- Test accounts and sample data are prepared.
- The applicable test case and expected result are understood.

### Exit conditions
- Planned tests in the agreed scope have execution results recorded.
- Passed, failed, blocked, and not-run cases are distinguished.
- Defects have IDs, severity, priority, status, reproduction steps, and retest details.
- Evidence references resolve to actual files.
- Outstanding tests and known limitations are explicitly listed.
- Corrections are retested where applicable.

A deliverable must not be described as fully complete while required evidence or planned test activities remain outstanding.

## 10. Test Records and Evidence
- `test-cases.md`: detailed functional/NFR cases, automated unit and controller test registers, and manual ST-01 to ST-10 procedures.
- `requirements-traceability-matrix.md`: mapping from FR/NFR requirements to test cases and execution coverage.
- `test-execution-report.md`: actual results, run summaries, evidence register, and outstanding work.
- `defect-report.md`: defect log, correction, retest, and known limitations.
- `evidence/`: screenshots and terminal output, named exactly by evidence IDs.

Evidence filenames must match the IDs in the execution report (for example, `ST01-E01.png`). Do not mark evidence attached until the file is committed and the link has been checked.

## 11. Current Execution Snapshot
As of 29 November 2026, the user confirmed:
- Six unit/application-context test classes (61 tests) and twelve controller/MVC test classes (47 tests) were user-confirmed passed across separate batches; 108 cumulative automated tests.
- Manual system scenarios ST-01 through ST-10 reported as passed.
- Screenshots for these results have not yet been supplied in the evidence folder.
- A single full-suite run after all 18 classes were added, formal UAT, remaining service/repository integration coverage, and non-functional verification are not established as complete.

See `test-execution-report.md` for the detailed and qualified record.
