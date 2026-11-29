# HemoLink — Risk Register

**Project:** Blood Donor Finder and Emergency Request System (BDFERS)  
**Project name:** HemoLink  
**Related document:** `Software_Quality_Assurance_Plan.md`  
**Register owner:** Team Lead  
**Last updated:** 29 November 2026

> Working project record. The proposed owners below are role-based suggestions and must be confirmed by the team. All risks start as **Open** until the team reviews the evidence and records a justified status change. Update this register during project reviews.

## 1. Risk assessment method

### Likelihood

| Rating | Meaning |
|---|---|
| Low | Unlikely to occur during the remaining project work |
| Medium | Could occur under normal project conditions |
| High | Likely to occur or has already shown warning signs |

### Impact

| Rating | Meaning |
|---|---|
| Low | Minor rework with little effect on delivery or quality |
| Medium | Noticeable rework or delay; a feature or quality target may be affected |
| High | Major effect on security, privacy, data integrity, core functionality, or delivery |

### Priority

Use the following qualitative rule:

- **High:** High impact, or High likelihood combined with Medium impact.
- **Medium:** Medium likelihood and Medium impact, or Low likelihood and High impact.
- **Low:** Low likelihood and Low/Medium impact.

This is a qualitative project-prioritization method, not a statistically calculated score.

## 2. Risk register

| ID | Risk description | Likelihood | Impact | Priority | Mitigation / preventive action | Contingency / response | Proposed owner | Status |
|---|---|---|---|---|---|---|---|---|
| R-01 | Unauthorized users may access protected pages or perform actions outside their assigned role. | Medium | High | High | Enforce server-side authentication and role authorization on protected routes; review access rules; test direct URL access for each role. | Disable the affected access path, correct authorization rules, and rerun role-based security tests. | Development / Team Lead | Open |
| R-02 | Donor personal information, especially contact details and eligibility-related information, may be disclosed to unauthorized users. | Medium | High | High | Apply data-minimization rules and server-side access checks. Disclose contact details only after the donor accepts the specific request and explicitly consents; only the requester associated with that request may view them. Administrator approval is not required. Keep eligibility and health information private; use dummy data in development and testing. | Restrict the affected feature, investigate exposure, correct the disclosure rule, and document the incident and retest evidence. | Team Lead + Development | Open |
| R-03 | Incorrect blood-group matching or eligibility guidance may produce unsuitable donor suggestions. | Medium | High | High | Review compatibility and eligibility rules against approved requirements; add positive, negative, boundary, and regression tests; keep health guidance advisory. | Disable or restrict the affected matching/guidance behavior until corrected and verified. | Development + Testing | Open |
| R-04 | Invalid request or donation status transitions may create inconsistent workflow states. | Medium | High | High | Define allowed state transitions; validate transitions in the service layer; use transactions where multiple database updates must succeed together. | Restore consistent state using a controlled correction, fix the transition logic, and retest affected workflows. | Development | Open |
| R-05 | Database failure, accidental data loss, or partial updates may affect system integrity. | Medium | High | High | Use database constraints and transactions; maintain schema/migration scripts; keep controlled backups of required project data; test setup and recovery procedures. | Restore from a verified backup or rebuild the test database from approved scripts; investigate and document data loss. | Development / Database | Open |
| R-06 | Insufficient automated and manual testing may allow important defects to remain undiscovered. | High | High | High | The recorded automated run contains 122 tests with zero failures, errors, or skips, and ten manual system scenarios were reported passed. Continue regression testing and assess adequacy by requirement mapping and evidence, not test count alone. Manual screenshots remain pending and formal UAT is not complete. | Prioritize critical workflows, capture missing evidence, complete UAT, extend testing where needed, and report unresolved defects and limitations transparently. | Testing responsibility shared by team | Open |
| R-07 | Integration problems between controllers, services, repositories, templates, and database changes may delay completion. | Medium | Medium | Medium | Integrate incrementally; agree interface/data contracts; use feature branches and pull requests; test each integrated workflow. Identify tests that use mocked repositories and plan separate real MySQL/JPA repository and transaction tests. | Revert or isolate the faulty change, resolve interface mismatches, and repeat integration tests, including real database checks when available. | Development + Team Lead | Open |
| R-08 | Donor matching or page response time may fail the performance targets in the SRS under the defined test conditions. | Medium | Medium | Medium | Execute the SRS performance procedure using 5,000 seeded donors across 20 runs, and record machine specifications and results. Performance compliance is currently unverified; the 26.101-second Maven suite duration is not an application response-time measurement. | Profile the slow path, optimize queries or processing, and repeat the same performance test. | Development + Testing | Open |
| R-09 | Team member unavailability or uneven workload may delay assigned project activities and reviews. | Medium | Medium | Medium | Assign clear responsibilities; keep tasks visible; share essential project knowledge; review progress regularly. | Reassign urgent tasks, reduce nonessential work, and agree a revised internal schedule. | Team Lead | Open |
| R-10 | Git merge conflicts or poorly coordinated changes may introduce regressions or overwrite work. | Medium | Medium | Medium | Use feature branches, small commits, pull requests, peer review, and regular synchronization with the main branch. | Resolve conflicts with the affected contributors, run relevant regression tests, and revert if the integrated result is unstable. | All team members | Open |
| R-11 | Sensitive configuration or credentials may be committed or shared unintentionally. | Medium | High | High | Keep secrets out of source control; use environment variables and example configuration files; inspect commits and distributable archives before sharing. | Revoke and rotate exposed credentials, remove them from active distribution, and review repository history and access. | Team Lead + Development | Open |
| R-12 | Missing, outdated, or inconsistent documentation and test evidence may weaken the final submission and make the system difficult to evaluate. | Medium | Medium | Medium | Keep D1–D7 documents aligned with the implemented system; capture manual-test screenshots, formal UAT results, defect retest evidence, and review records; synchronize Markdown and Word/PDF versions where both are submitted. | Complete missing records, identify unsupported claims, and clearly list remaining limitations before submission. | Documentation responsibility | Open |

## 3. Additional open requirement-alignment risk

| ID | Risk description | Likelihood | Impact | Priority | Mitigation / preventive action | Contingency / response | Proposed owner | Status |
|---|---|---|---|---|---|---|---|---|
| R-13 | The approved donor-controlled contact-disclosure rule may not be implemented or tested consistently across the SRS, application, and test cases. | Medium | High | High | Use the reconciled SRS rule as authoritative: donor accepts the specific request and explicitly consents; only the associated requester sees contact details; administrator approval is not required. Verify the same behavior in implementation and privacy/authorization tests. | Correct any inconsistency, update affected documentation and tests, and retain evidence before claiming privacy compliance. | Team Lead + Documentation | Open |
| R-14 | Known dashboard chart defects may reduce the completeness and usability of administrator and requester dashboards. | High | Medium | High | Keep both chart defects visible in the defect log; document their impact and the decision to defer them; ensure dashboard information outside the charts remains accurate and usable. | If the charts are required for evaluation, prioritize correction and regression testing; otherwise demonstrate and disclose the limitation clearly. | Development + Team Lead | Open |
| R-15 | The critical request timeline fix may not fully resolve the reported defect because separate retest evidence is still pending. | Medium | High | High | Execute the relevant timeline regression scenario against the corrected build and retain the test result and screenshot/log evidence. | Reopen or correct the defect if retesting fails; update the defect report and repeat the relevant regression tests. | Development + Testing | Open |

## 4. Risk review history

Record each review meeting or meaningful change. Do not overwrite earlier entries.

| Review date | Risks reviewed | Changes made / evidence considered | Reviewed by |
|---|---|---|---|
| 28 November 2026 | Initial register created (R-01 to R-13) | Initial risks and proposed role-based owners recorded; team confirmation still required. | Pending team review |
| 29 November 2026 | R-02, R-06, R-07, R-08, R-12, R-13 and new R-14–R-15 reviewed against current SRS and D5–D7 evidence | Clarified donor-consent disclosure, 122-test result, manual-test/UAT evidence limits, mocked-repository integration limits, unverified performance, known dashboard chart defects, and pending timeline retest. No risk status was closed without team verification. | Project documentation update; team confirmation pending |

## 5. Risk update log

Use this table when an individual risk changes. Include evidence or a link to the related GitHub issue, pull request, test report, or meeting record.

| Date | Risk ID | Previous status / priority | New status / priority | Reason and evidence | Updated by |
|---|---|---|---|---|---|
| 29 November 2026 | R-02, R-06, R-07, R-08, R-12, R-13, R-14, R-15 | Existing risk descriptions and mitigations updated; R-14 and R-15 added. Statuses remain Open pending team review and evidence-based reassessment. | Updated to reflect current project evidence; team confirmation pending |

## 6. Current evidence and interpretation notes

- The 122/122 automated test result is the result of the recorded automated suite; it does not establish complete requirements verification or real MySQL/JPA integration.
- Ten manual system scenarios (ST-01 to ST-10) were reported by the team as passed, but screenshot evidence was pending at the reporting cut-off. Formal UAT with non-team testers remains incomplete.
- The critical request timeline defect was reported as resolved, but separate retest evidence is pending. The administrator and requester dashboard chart defects remain deferred/Won't Fix.
- The three corrected automated test setup/configuration issues are separate from the three production application defects.
- Requirements-to-test mapping coverage of 29/29 is mapping coverage only, not proof that all 29 requirements passed.
- Do not mark R-06, R-07, R-08, R-12, R-13, R-14, or R-15 closed solely because tests or documentation exist; review the relevant evidence and confirm status with the team.

## 7. Status definitions

- **Open:** Identified and awaiting action or further review.
- **In Progress:** Mitigation or corrective action is actively being carried out.
- **Monitoring:** Mitigation is in place, but the risk still needs observation.
- **Closed:** The team has verified that the risk is no longer relevant or has been adequately resolved. Record supporting evidence before closing.
- **Accepted:** The team has explicitly accepted the remaining risk and documented the reason and approval.

## 8. Review rules

1. Review the register at regular team project reviews and whenever a significant defect, security concern, requirement change, or integration problem occurs.
2. Confirm the proposed owner for each risk. One person should be accountable for following up each risk, even when mitigation is shared.
3. Update likelihood, impact, priority, status, and review date based on evidence—not assumptions.
4. Link risks to GitHub Issues, pull requests, test cases, or defect records where applicable.
5. Do not mark a risk Closed merely because a fix was committed; verify the fix and record the evidence.
6. Keep this register consistent with the risk section of the SQA Plan.
