# HemoLink – Requirements Traceability Matrix

This matrix links the HemoLink SRS requirements to the detailed test cases in `test-cases.md`. A planned or partially executed test must not be represented as full requirement verification.

## 1. Functional Requirements

| SRS ID | Requirement | Related test case IDs | Current execution coverage |
|---|---|---|---|
| FR-01 | User Registration | TC-FR01-01, TC-FR01-02 | Not run |
| FR-02 | User Login and Logout | TC-FR02-01, TC-FR02-02 | Not run |
| FR-03 | Role-Based Access Control | TC-FR03-01, TC-FR03-02 | User-confirmed partial system coverage (ST-10); evidence pending |
| FR-04 | Donor Profile Management | TC-FR04-01, TC-FR04-02 | Not run |
| FR-05 | Donor Availability Management | TC-FR05-01, TC-FR05-02 | Not run |
| FR-06 | Donor Eligibility Assessment (Advisory) | TC-FR06-01, TC-FR06-02 | Automated advisory tests and user-confirmed Not Advised flow (AUTO-UT-05, ST-03); partial requirement coverage |
| FR-07 | Blood Request Submission | TC-FR07-01, TC-FR07-02 | Valid Critical/Normal submission confirmed (ST-01/ST-02); negative validation not run |
| FR-08 | Request Validation and Storage | TC-FR08-01, TC-FR08-02 | Not fully verified |
| FR-09 | Request Tracking and Management | TC-FR09-01, TC-FR09-02, TC-FR09-03 | Own-request isolation and closure restrictions confirmed; critical request timeline issue reported corrected, but separate retest evidence is pending (DEF-APP-001); partial |
| FR-10 | Blood Group Compatibility | TC-FR10-01, TC-FR10-02 | Automated unit coverage passed (AUTO-UT-02); not clinical validation |
| FR-11 | Automatic Donor Matching | TC-FR11-01, TC-FR11-02, TC-FR11-03 | Critical and Normal timing, deactivation exclusion, advisory behavior confirmed (ST-01/ST-02/ST-03/ST-07); partial |
| FR-12 | Viewing Matching Results | TC-FR12-01, TC-FR12-02 | Anonymous results and own-request isolation confirmed; no-match case not verified |
| FR-13 | Donor Notifications | TC-FR13-01, TC-FR13-02 | Workflow notifications and read/unread behavior confirmed (ST-01/ST-02/ST-08); evidence pending |
| FR-14 | Donor Response Management | TC-FR14-01, TC-FR14-02 | Advisory, accept/decline and duplicate prevention confirmed (ST-03); evidence pending |
| FR-15 | Donor Contact Privacy and Consent | TC-FR15-01, TC-FR15-02, TC-FR15-03 | Hidden-before-consent, visible-after-consent, requester isolation and health privacy confirmed (ST-04); revocation after closure/deactivation not separately verified |
| FR-16 | Administrator Request Management | TC-FR16-01, TC-FR16-02 | Request filtering/pagination and decisions with reasons confirmed; administrator dashboard charts remain defective and are Won't Fix (DEF-APP-002); partial |
| FR-17 | Donor Record Administration | TC-FR17-01, TC-FR17-02 | Deactivation/reactivation/reason/history and matching restriction confirmed (ST-07); donor search/pagination not verified |
| FR-18 | Donation Outcome Reporting | TC-FR18-01, TC-FR18-02 | Completed/Not Occurred, duplicate/excess-unit validation and fulfillment confirmed (ST-05); evidence pending |
| FR-19 | Input Validation and Data Integrity | TC-FR19-01, TC-FR19-02, TC-FR19-03 | Selected authorization, duplicate and status restrictions confirmed; broad validation remains partial |
| FR-20 | Account Settings | TC-FR20-01, TC-FR20-02, TC-FR20-03 | Name/phone, read-only email and password change confirmed (ST-09); password negative/hash verification not recorded |
| FR-21 | Requester and Donor Dashboards | TC-FR21-01, TC-FR21-02, TC-FR21-03 | Own-record isolation confirmed; requester dashboard charts remain defective and are Won't Fix (DEF-APP-003); partial |

## 2. Non-Functional Requirements

| SRS ID | Requirement | Related test case IDs | Current execution coverage |
|---|---|---|---|
| NFR-01 | Performance | TC-NFR01-01 | Not run; 5,000-record/20-run measurement outstanding |
| NFR-02 | Security | TC-NFR02-01, TC-NFR02-02 | Role/access checks confirmed in ST-10; password storage and comprehensive security checks not verified |
| NFR-03 | Privacy | TC-NFR03-01, TC-NFR03-02 | Contact disclosure and health-information/notification privacy confirmed in ST-04/ST-08; evidence pending |
| NFR-04 | Reliability | TC-NFR04-01, TC-NFR04-02 | Not formally verified |
| NFR-05 | Usability | TC-NFR05-01 | Formal usability/UAT not run |
| NFR-06 | Responsive Design | TC-NFR06-01 | Not run |
| NFR-07 | Maintainability | TC-NFR07-01 | Not formally assessed |
| NFR-08 | Compatibility | TC-NFR08-01 | Browser compatibility not run |

## 3. Unit / Application-Context Test-Class Traceability

| Automated test ID | Test class | Related requirement / behavior | Result |
|---|---|---|---|
| AUTO-UT-01 | `HemolinkApplicationTests` | Application context startup | 1 passed |
| AUTO-UT-02 | `BloodCompatibilityTest` | FR-10 blood compatibility rules | 6 passed |
| AUTO-UT-03 | `RequestStatusPolicyTest` | FR-09/FR-16/FR-19 request status policy | 17 passed |
| AUTO-UT-04 | `TrendCalculatorTest` | Dashboard trend/date-bucket calculation (related dashboard behavior) | 10 passed |
| AUTO-UT-05 | `EligibilityAdvisorTest` | FR-06 eligibility advisory logic | 19 passed |
| AUTO-UT-06 | `DonorMatchingServiceTest` | FR-11 donor matching service behavior | 8 passed after test setup correction |

**Unit/application-context total:** 61 tests, 61 passed, 0 failures, 0 errors, 0 skipped (user-confirmed). This table maps class-level coverage; it does not claim all requirements listed in each row are fully verified.

## 4. Controller / Web-Layer Test Traceability

| Test ID | Controller test class | Main related requirements / behavior | Result |
|---|---|---|---|
| AUTO-MVC-01 | `AuthControllerTest` | FR-01 to FR-03: registration/login entry, authentication redirects, access denied | 5 passed |
| AUTO-MVC-02 | `BloodRequestControllerTest` | FR-07, FR-09, FR-19: request form, submission, listing/details, closure | 5 passed |
| AUTO-MVC-03 | `DonorRequestControllerTest` | FR-14, FR-15, FR-18: donor request list, response, consent, donation report | 4 passed |
| AUTO-MVC-04 | `DonorProfileControllerTest` | FR-04, FR-05, FR-06: profile, advisory display, availability | 5 passed |
| AUTO-MVC-05 | `AccountControllerTest` | FR-20: account profile/password settings and validation | 5 passed |
| AUTO-MVC-06 | `AdminControllerTest` | FR-03, FR-16, FR-17: admin dashboard, queue, trend and access restriction | 4 passed |
| AUTO-MVC-07 | `DonorAdminControllerTest` | FR-03, FR-17: donor administration and role restriction | 4 passed |
| AUTO-MVC-08 | `DonorAvailabilityControllerTest` | FR-05: availability summary page/data and access restriction | 3 passed |
| AUTO-MVC-09 | `DonorHistoryControllerTest` | FR-18: donation-history page and access restriction | 2 passed |
| AUTO-MVC-10 | `GuidanceSettingsControllerTest` | FR-06: administrator guidance settings and role restriction | 3 passed |
| AUTO-MVC-11 | `MatchingControllerTest` | FR-11, FR-12, FR-19: matching results, refresh and blocked refresh | 3 passed |
| AUTO-MVC-12 | `NotificationControllerTest` | FR-13: notification listing/filter/read actions | 4 passed |

**Controller/MVC total:** 12 classes, 47 tests passed (user-confirmed across separate batches). These controller tests provide web-layer coverage; they do not establish complete database integration or full requirement verification.

## 5. Manual System-Test Traceability

| Scenario | Main workflow | Related SRS requirements | Reported result |
|---|---|---|---|
| ST-01 | Critical request and immediate anonymous matching/notification | FR-07, FR-11, FR-12, FR-13, NFR-03 | PASS – user-confirmed; evidence pending |
| ST-02 | Normal request waits for admin approval before matching/notification | FR-07, FR-11, FR-13, FR-16 | PASS – user-confirmed; evidence pending |
| ST-03 | Donor health-check advisory, acknowledgement, accept/decline, duplicate prevention | FR-06, FR-14, FR-19 | PASS – user-confirmed; evidence pending |
| ST-04 | Explicit consent, controlled contact disclosure, requester isolation, health privacy | FR-15, FR-09, NFR-03 | PASS – user-confirmed; evidence pending; revocation not separately checked |
| ST-05 | Completed/Not Occurred outcomes, duplicate/excess-unit validation, fulfillment | FR-18, FR-19 | PASS – user-confirmed; evidence pending |
| ST-06 | Admin closure and final-state action restrictions | FR-09, FR-16, FR-19 | PASS – user-confirmed; evidence pending |
| ST-07 | Donor deactivation/reactivation, reason/history, matching/response restrictions | FR-17, FR-11, FR-14 | PASS – user-confirmed; evidence pending |
| ST-08 | Notification generation, recipient privacy, read/unread and navigation | FR-13, NFR-03 | PASS – user-confirmed; evidence pending |
| ST-09 | Account settings and requester/donor data isolation | FR-20, FR-21, FR-09 | PASS – user-confirmed; evidence pending |
| ST-10 | Admin request filtering/decisions, role access and queues; dashboard chart defect | FR-03, FR-16, FR-17 | PARTIAL – non-chart workflows user-confirmed; charts fail (DEF-APP-002, Won't Fix); evidence pending |

## 6. Coverage Summary

| Coverage category | Count | Interpretation |
|---|---:|---|
| Functional requirements in SRS | 21 | All mapped to planned functional test cases |
| Non-functional requirements in SRS | 8 | All mapped to planned NFR test cases |
| Total SRS requirements | 29 | Mapping exists; mapping does not mean all requirements passed |
| Unit/application-context test classes | 6 | 61 tests reported passed |
| Controller/MVC test classes | 12 | 47 tests reported passed |
| Total automated test classes | 24 | 122 tests passed in final full-suite run |
| Manual system scenarios | 10 | User-confirmed passed; screenshot evidence pending |
| Formal UAT scenarios | 3 | Planned; not yet executed/recorded |
| Automated integration test methods | 14 | All 14 passed in final full-suite run; mocked repositories, no real DB integration |
| Additional real database integration scenarios | 4 | Not run; MySQL/JPA persistence and transaction behavior unverified |

## 7. Traceability Notes and Limitations
- Test case IDs are maintained in `test-cases.md`; this matrix does not create alternative IDs.
- `PASS – user-confirmed` means the user reported the behavior during the walkthrough; it is not the same as independently reviewed screenshot evidence.
- A scenario can exercise only part of a requirement. Partial coverage is explicitly identified above.
- Unit tests verify isolated logic; controller/MVC tests verify web-layer behavior. Neither replaces service/repository integration, system testing, or UAT.
- The final full-suite run completed with 122 tests passed, 0 failures, 0 errors, and 0 skipped. The suite includes 24 test classes. Real MySQL/JPA repository integration remains outside the current automated integration scope.
- Blood compatibility tests verify configured software rules only; they do not replace clinical blood typing or hospital cross-matching.
- Evidence IDs and attachment status are maintained in `test-execution-report.md`.
- Update this matrix whenever a test is executed, blocked, failed, corrected, or newly added.


## 4. Integration Test Traceability

| Integration test ID | Related SRS requirement(s) | Coverage demonstrated | Execution |
|---|---|---|---|
| IT-01, IT-02 | FR-07, FR-11, FR-13, FR-16 | Critical immediate matching; Normal request waits for approval and admin notification. | PASS |
| IT-03, IT-04 | FR-11, FR-13, FR-16 | Normal approval starts matching; rejection prevents matching. | PASS |
| IT-05 to IT-07 | FR-06, FR-14 | Advisory outcomes and acknowledgement rules during donor acceptance. | PASS |
| IT-08 to IT-10 | FR-18, FR-19 | Partial donation, fulfillment, and excessive-unit rejection. | PASS |
| IT-11 to IT-13 | FR-03, FR-16 | Admin access, regular-user denial, and unauthenticated redirect. | PASS |
| IT-14 | FR-07, FR-11, FR-13 | Critical request service orchestration, match creation, and notification. | PASS – included in final 122-test full-suite run |

**Interpretation:** These integration tests provide additional execution evidence for the listed workflows, but they do not make every associated requirement fully verified. Functional negative cases, UI behavior, data persistence, and other test conditions must be considered alongside the unit, MVC, and system tests. No actual MySQL/JPA integration coverage is claimed.


## 7. Known Application Defects Affecting Traceability

| Defect ID | Related requirement | Current status | RTM treatment |
|---|---|---|---|
| DEF-APP-001 | FR-09 – Critical request timeline | Resolved according to user confirmation; separate retest evidence pending | FR-09 remains partial until correction evidence/retest is attached. |
| DEF-APP-002 | FR-16 – Administrator dashboard charts | Unresolved; Won't Fix by team decision | FR-16 is not fully verified; chart behavior is a known limitation. |
| DEF-APP-003 | FR-21 – Requester dashboard charts | Unresolved; Won't Fix by team decision | FR-21 is not fully verified; chart behavior is a known limitation. |

The 29/29 requirements-to-test mapping figure describes traceability links only. It is not a 100% execution or verification result.
