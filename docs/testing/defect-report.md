# HemoLink – Defect Report

## 1. Purpose
This report records defects and test-related issues identified during HemoLink testing. It distinguishes production application defects from issues in the automated test setup. The report remains open while planned integration, UAT, and non-functional testing are outstanding.

## 2. Defect Summary

| Item | Current count |
|---|---:|
| Test-related issues identified | 3 (plus 1 corrected integration-test assertion) |
| Confirmed production application defects identified in recorded tests | 0 |
| Open recorded issues | 0 |
| Fixed test-related issues | 3 |
| Retested successfully | 3 |
| New defects reported during ST-01 to ST-10 walkthroughs | 0 |

These counts describe only issues identified in testing recorded so far. They do not establish that the complete application is defect-free. The ten manual system scenarios were user-confirmed as passed; screenshot evidence remains pending.

## 3. Defect Log

| Defect ID | Related test | Description | Severity | Priority | Status | Reproduction steps | Correction / retest |
|---|---|---|---|---|---|---|---|
| DEF-TEST-001 | `DonorMatchingServiceTest` (2 methods) | Mocked notification service returned `null` because `build(...)` was not stubbed. `DonorMatchingService.generateMatches()` then called `setMessage(...)` on the null notification, causing `NullPointerException` in two test methods. | Low | Medium | Fixed and retested | Run `.\mvnw.cmd test`; initial run reports errors in `generateMatchesShouldCreateMatchesForCriticalPendingRequest` and `generateMatchesShouldNotCreateDuplicateForRepeatedCandidate`. | Added Mockito setup stub returning a new `Notification`; user confirmed retest: 61 tests, 0 failures, 0 errors, BUILD SUCCESS. |
| DEF-TEST-002 | Remaining controller tests (initial eight-class batch) | Six controller tests errored because mocked services returned null view/response data that Thymeleaf attempted to render. | Low | Medium | Fixed and retested | Run the eight-class controller batch; initial result: 28 tests, 22 passed, 6 errors. | Added realistic empty response DTOs and `Page.empty()` fixtures. The next run reduced errors to two; final batch passed after the remaining test-slice configuration correction. |
| DEF-TEST-003 | `AdminControllerTest`, `MatchingControllerTest` | Two MVC test slices could not resolve the Thymeleaf helper bean `display` because the helper/configuration was not included in `@WebMvcTest`. | Low | Medium | Fixed and retested | Run the controller batch after fixture correction; two rendering errors remained because the `display` helper bean was missing. | Imported the actual `DisplayFormat` helper and `TimeConfig`. Final eight-class batch: 28 passed, 0 failures, 0 errors (user-confirmed). |

## 4. Detailed Issue Record

### DEF-TEST-001 – Missing notification mock setup

**Classification:** Automated test setup issue; not a confirmed production application defect.

**Affected test methods**
- `generateMatchesShouldCreateMatchesForCriticalPendingRequest`
- `generateMatchesShouldNotCreateDuplicateForRepeatedCandidate`

**Observed error**
```text
NullPointerException: Cannot invoke "Notification.setMessage(String)" because "alert" is null
```

**Reported location**
`DonorMatchingService.generateMatches()` at the line where the notification message is assigned. The initial output identified line 127; source line numbers can change.

**Cause**
The test used a mocked notification service. Mockito returned `null` for the unstubbed `build(...)` method, while the service expected a `Notification` object.

**Correction applied**
The test setup was updated with a Mockito stub so the notification service returns a new `Notification` object for the matching notification call. The user reported adding the required `Notification` and `NotificationType` imports and a lenient stub in `DonorMatchingServiceTest.setUp()`.

**Retest**
The user confirmed the complete Maven test run passed:
- Tests run: 61
- Passed: 61
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

**Evidence**
- Initial Maven output: retain the captured log showing 59 passed and 2 errors.
- Correction: retain the corrected test source / Git commit.
- Retest: attach final Maven output as `AUTO-E01.png` or a text log in the evidence folder.

## 5. System-Test Observations
- ST-01 through ST-10 were reported by the user as passed during manual walkthroughs.
- Scenarios covered Critical and Normal request workflows, donor advisory and response, contact consent/privacy, donation outcomes and fulfillment, request closure, donor administration, notifications, account settings/data isolation, and administrator dashboard/access control.
- No new application defect was reported during those walkthroughs.
- Screenshot evidence for these scenarios has not yet been attached. These results are therefore recorded as user-confirmed, evidence pending.
- If the assigned evidence collection team member discovers a failure or cannot reproduce a reported result, record a new defect or revise the relevant test status; do not silently retain PASS.

## 6. Known Limitations and Pending Verification
- Eighteen automated test classes have been executed across separate batches: six unit/application-context classes and twelve controller/MVC classes (108 cumulative passes). A single full-suite run after all classes were added remains pending.
- Controller tests cover selected routes, validation, view rendering, redirects, and access restrictions. Full service/repository/database integration coverage is not established by these results.
- Formal UAT has not yet been documented with participants, dates, feedback, and outcomes.
- Performance, usability, responsive design, maintainability review, and browser compatibility remain unverified.
- The SRS performance target using 5,000 donor records and 20 matching runs has not been evidenced.
- Some individual functional cases remain not run or partially covered; see `test-cases.md` and `requirements-traceability-matrix.md`.
- Successful unit tests and user-confirmed walkthroughs do not prove every SRS requirement has passed.
- Final Maven retest output and manual screenshot evidence must be added to `docs/testing/evidence/`.

## 7. Defect Management Rules
For every new issue, assign a unique defect ID and record:
1. Summary and affected requirement/test case.
2. Environment and preconditions.
3. Exact reproduction steps and test data (synthetic only).
4. Expected versus actual result.
5. Severity and priority with rationale.
6. Status (Open, In Progress, Fixed, Retest Passed, Reopened, or Deferred).
7. Correction reference (commit/PR) and retest result.
8. Evidence filenames/IDs.

Do not mark a defect Fixed until the correction is implemented. Do not mark it Retest Passed until the relevant test has been rerun successfully.

---

**Status:** Three automated test setup/configuration issues were corrected and successfully retested. No confirmed production application defect has been reported in the recorded tests to date. Defect tracking remains active while outstanding planned testing is completed.


## 4. Integration Test Observation (Not a Production Defect)

During the first combined integration-test run on 29 November 2026, `SecurityIntegrationTest.unauthenticatedRequestRedirectsToLogin` failed because the test used `redirectedUrlPattern()` with an Ant-style pattern for an exact redirect. The application returned `/login`. The assertion was corrected to `redirectedUrl("/login")`, and the user subsequently confirmed that all 13 integration tests passed on rerun.

Classification: test assertion/setup correction, not a confirmed production application defect. Do not add it to the production defect count. The rerun's complete terminal output should be retained as execution evidence if available.

