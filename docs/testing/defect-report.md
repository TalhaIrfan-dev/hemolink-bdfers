# HemoLink – Defect Report

## 1. Purpose

This document records defects and test-related issues discovered during test execution. It will be updated as additional test cases are executed.

## 2. Defect Summary

| Item | Current count |
|---|---:|
| Test-related issues identified | 1 |
| Confirmed production application defects | 0 |
| Open issues | 0 |
| Fixed test-related issues | 1 |
| Retested successfully | 1 |

These counts describe the automated-test issue log. The ten manual system-test scenarios ST-01 to ST-10 have also been reported as passing by the user; no additional defect was reported during those walkthroughs. Their screenshot evidence is still pending, and these results do not mean the complete application is defect-free.

## 3. Defect Log

| Defect ID | Related Test Case / Test | Description | Severity | Priority | Status | Reproduction Steps | Retest Result |
|---|---|---|---|---|---|---|---|
| DEF-TEST-001 | `DonorMatchingServiceTest` (2 methods) | The mocked notification service returned `null` because its `build(...)` method was not stubbed. `DonorMatchingService.generateMatches()` then attempted to call `setMessage(...)` on the null notification, causing a `NullPointerException` in two test methods. | Low | Medium | Fixed and retested | Run `.\mvnw.cmd test`. In the initial run, observe errors in `generateMatchesShouldCreateMatchesForCriticalPendingRequest` and `generateMatchesShouldNotCreateDuplicateForRepeatedCandidate`. | Notification mock setup was corrected to return a `Notification` object. The user confirmed the subsequent full test run passed: 61 tests, 0 failures, 0 errors. |

## 4. Issue Details

### DEF-TEST-001 – Missing notification mock setup

**Affected test methods**

- `generateMatchesShouldCreateMatchesForCriticalPendingRequest`
- `generateMatchesShouldNotCreateDuplicateForRepeatedCandidate`

**Observed error**

`NullPointerException: Cannot invoke "Notification.setMessage(String)" because "alert" is null`

**Reported location**

`DonorMatchingService.generateMatches()` at the line where the notification message is assigned. The initial test output identified line 127; source line numbers may change.

**Cause**

The test used a mocked notification service. Mockito returned `null` for the unstubbed `build(...)` method, while the service code expected a `Notification` object.

**Correction**

A Mockito stub was added in the `DonorMatchingServiceTest` setup so that the notification service returns a new `Notification` object for the matching notification call.

**Retesting**

The user confirmed that the complete Maven test run passed after the correction. The final reported result was 61 tests passed, zero failures, and zero errors.

**Classification**

This was an issue in the test setup, not a confirmed defect in the production application. It is retained in this report because it caused the initial automated test run to fail and required correction before the tests could pass.

## 5. System-Test Observations

- ST-01 through ST-10 were reported as passing by the user during manual walkthroughs. These cover critical and normal request workflows, donor eligibility and responses, consent-based contact disclosure, donation outcomes and fulfillment, request closure, donor administration, notifications, account settings/data isolation, and administrator dashboard/access control.
- No new application defect was reported during these ten walkthroughs.
- These observations are based on user confirmation; supporting screenshots have not yet been attached to the report.
- Continue defect logging if later system, integration, UAT, or non-functional tests reveal failures.

## 6. Known Limitations / Pending Verification

- The six automated test classes currently recorded cover application-context loading and selected business logic.
- Controller and repository integration behavior, role-based access, notifications in complete workflows, and end-to-end user journeys still require further testing.
- Performance, usability, responsive design, and browser compatibility have not yet been verified.
- The successful unit-test run does not prove that all functional and non-functional requirements have passed.
- The successful retest output should be saved as supporting evidence when available.

---

**Status:** One test setup issue was corrected and successfully retested. No confirmed production application defect has been reported during the ten user-confirmed system-test scenarios. This does not establish that the application is defect-free; defect tracking remains open until remaining planned tests, UAT, and non-functional testing are completed.

## 7. Additional Walkthrough Observations � 29 November 2026

The following observations were recorded during manual system testing:

| Reference | Observation | Assessment |
|---|---|---|
| ST02 | Request details displayed Sindh Rangers Hospital and 29 November 2026, rather than the intended Civil Hospital Sukkur and 2 December 2026 | Possible form/input mismatch; reproduction required before confirming a defect |
| ST05-E03 | UI prevented a second outcome submission | Duplicate outcome UI prevention observed; excessive-units validation not tested |
| ST10-E03 | Rejection with reason was captured; approval and closure screenshots were not captured | Partial screenshot evidence |
| ST10-E05 | Critical Pending queue screenshot exists; Normal Pending queue not shown | Supplemental, partial queue evidence |

No production defect is confirmed solely from these observations. They should remain visible for follow-up rather than being reported as passed or silently omitted.

