# HemoLink – Defect Report

## 1. Purpose
This report records defects and test-related issues identified during HemoLink testing. It distinguishes production application defects from issues in the automated test setup. The report records the final automated regression result and remains active for any defects found during remaining UAT and non-functional testing.

## 2. Defect Summary

| Item | Current count |
|---|---:|
| Test setup/configuration issues corrected and retested | 3 |
| Additional integration-test assertion correction | 1 |
| Confirmed application defects recorded in this report | 3 |
| Application defects resolved | 1 (critical request timeline) |
| Application defects deferred / marked Won't Fix | 2 (admin and requester dashboard charts) |
| Open defects currently scheduled for correction | 0 |
| Known unresolved defects retained in the record | 2 |

The two dashboard chart issues are intentionally retained as **Won't Fix / Deferred**, according to the project team's decision. They are unresolved application defects, not successful test results. “No open defects scheduled for correction” must not be interpreted as “no known defects.” Severity and priority for the three application defects were not supplied in the testing record and are therefore marked **Not formally assessed** rather than guessed.

The final full-suite Maven run passed 122/122 automated tests. That result does not contradict the chart defects: the affected chart behavior was not demonstrated as correctly tested by the automated suite. Manual results remain user-confirmed; screenshots are pending unless listed as attached.

## 3. Defect Log

| Defect ID | Related test / requirement | Description | Severity | Priority | Status | Correction / disposition and retest |
|---|---|---|---|---|---|---|
| DEF-TEST-001 | `DonorMatchingServiceTest` | Unstubbed mocked notification service returned null and caused two test errors. | Low | Medium | Fixed and retested | Mockito setup stub added; unit batch and final 122-test suite passed. Test setup issue, not a production defect. |
| DEF-TEST-002 | Controller/MVC tests | Six controller tests errored because mocked services returned null view/response data rendered by Thymeleaf. | Low | Medium | Fixed and retested | Realistic DTO and empty-page fixtures added; final controller batch passed. Test setup issue, not a production defect. |
| DEF-TEST-003 | `AdminControllerTest`, `MatchingControllerTest` | MVC slices lacked the Thymeleaf `display` helper bean. | Low | Medium | Fixed and retested | Imported `DisplayFormat` and `TimeConfig`; final controller batch passed. Test setup issue, not a production defect. |
| DEF-APP-001 | FR-09; request tracking / critical request timeline | Critical request timeline did not work/display correctly during application testing. | Not formally assessed | Not formally assessed | **Resolved** | User confirms the issue was corrected. Exact fix reference and separate retest evidence were not supplied; do not invent them. |
| DEF-APP-002 | FR-16; administrator dashboard charts | Charts on the administrator dashboard do not work correctly. | Not formally assessed | **Won't Fix (team decision)** | **Deferred / Won't Fix** | Known unresolved issue. Team has decided not to correct it for this release. Retain as a limitation; do not mark PASS. |
| DEF-APP-003 | FR-21; requester dashboard charts | Charts on the requester dashboard do not work correctly. | Not formally assessed | **Won't Fix (team decision)** | **Deferred / Won't Fix** | Known unresolved issue. Team has decided not to correct it for this release. Retain as a limitation; do not mark PASS. |

One additional integration-test assertion correction is documented separately below. It was a test assertion correction, not a production application defect.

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
The initial correction was retested successfully in the 61-test unit batch. The final complete Maven suite subsequently passed with 122 tests, 0 failures, 0 errors, 0 skipped, and BUILD SUCCESS.

**Evidence**
- Initial Maven output: retain the captured log showing 59 passed and 2 errors.
- Correction: retain the corrected test source / Git commit.
- Retest: attach final Maven output as `AUTO-E01.png` or a text log in the evidence folder.

### DEF-APP-001 – Critical request timeline

**Classification:** Production application defect; resolved according to the user-provided project history.

**Observed behavior:** The critical request timeline was not working/displaying correctly.

**Current status:** Resolved. The precise correction, commit/PR, execution date, and standalone retest evidence have not been provided in the available record. The defect is recorded as resolved based on the user's confirmation, with evidence details left unspecified.

### DEF-APP-002 – Administrator dashboard charts

**Classification:** Production application defect; unresolved.

**Observed behavior:** Charts on the administrator dashboard do not work correctly.

**Current status:** Won't Fix / Deferred by team decision. The chart issue remains a known limitation. It must not be counted as fixed or passed in D6/D7 reporting.

### DEF-APP-003 – Requester dashboard charts

**Classification:** Production application defect; unresolved.

**Observed behavior:** Charts on the requester dashboard do not work correctly.

**Current status:** Won't Fix / Deferred by team decision. The chart issue remains a known limitation. It must not be counted as fixed or passed in D6/D7 reporting.

## 5. System-Test Observations
- ST-01 through ST-10 were reported by the user as exercised, but the blanket PASS status must be qualified: the critical request timeline issue was subsequently corrected, and the administrator/requester dashboard chart issues remain unresolved (DEF-APP-002 and DEF-APP-003).
- Scenarios covered Critical and Normal request workflows, donor advisory and response, contact consent/privacy, donation outcomes and fulfillment, request closure, donor administration, notifications, account settings/data isolation, and administrator dashboard/access control.
- The timeline and chart defects above are known application defects from the project testing history; the two chart defects remain Won't Fix.
- Screenshot collection for these scenarios has been assigned to a teammate. Results remain user-confirmed; the files will be attached and reviewed when returned.
- If the assigned evidence collection team member discovers a failure or cannot reproduce a reported result, record a new defect or revise the relevant test status; do not silently retain PASS.

## 6. Known Limitations and Pending Verification
- The final complete Maven suite passed: 122 tests, 0 failures, 0 errors, 0 skipped; BUILD SUCCESS. This is the final automated regression result.
- Controller tests cover selected routes, validation, view rendering, redirects, and access restrictions. Full service/repository/database integration coverage is not established by these results.
- Formal UAT has not yet been documented with participants, dates, feedback, and outcomes.
- Performance, usability, responsive design, maintainability review, and browser compatibility remain unverified.
- The SRS performance target using 5,000 donor records and 20 matching runs has not been evidenced.
- Some individual functional cases remain not run or partially covered; see `test-cases.md` and `requirements-traceability-matrix.md`.
- Successful automated tests and user-confirmed walkthroughs do not prove every SRS requirement has passed.
- The final full-suite screenshot is included as `AUTO-E04.png` in the updated package. Remaining screenshots have been assigned to a teammate and should be attached/reviewed when returned.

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

**Status:** Three automated test setup/configuration issues were corrected and successfully retested. One integration-test assertion correction was also made; it was not a production defect. The final 122-test Maven suite passed with no failures, errors, or skips. Three application defects are recorded: the critical request timeline defect was resolved, while administrator and requester dashboard chart defects remain Won't Fix / Deferred. Defect tracking remains active for remaining UAT and non-functional testing.


## 4. Integration Test Observation (Not a Production Defect)

During the first combined integration-test run on 29 November 2026, `SecurityIntegrationTest.unauthenticatedRequestRedirectsToLogin` failed because the test used `redirectedUrlPattern()` with an Ant-style pattern for an exact redirect. The application returned `/login`. The assertion was corrected to `redirectedUrl("/login")`, and the user subsequently confirmed that all 13 integration tests passed on rerun. The additional `BloodRequestWorkflowIntegrationTest` method subsequently passed as part of the final 122-test full-suite run.

Classification: test assertion/setup correction, not a confirmed production application defect. Do not add it to the production defect count. The rerun's complete terminal output should be retained as execution evidence if available.

