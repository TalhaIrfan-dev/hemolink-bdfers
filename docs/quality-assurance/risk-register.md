# HemoLink — Risk Register

**Project:** Blood Donor Finder and Emergency Request System (BDFERS)  
**Project name:** HemoLink  
**Related document:** `Software_Quality_Assurance_Plan.md`  
**Register owner:** Team Lead  
**Last updated:** 28 November 2026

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
| R-02 | Donor personal information, especially contact details and eligibility-related information, may be disclosed to unauthorized users. | Medium | High | High | Apply data-minimization rules, server-side access checks, output escaping, and the approved contact-disclosure workflow; use dummy data in development and testing. | Restrict the affected feature, investigate exposure, correct the disclosure rule, and document the incident and retest evidence. | Team Lead + Development | Open |
| R-03 | Incorrect blood-group matching or eligibility guidance may produce unsuitable donor suggestions. | Medium | High | High | Review compatibility and eligibility rules against approved requirements; add positive, negative, boundary, and regression tests; keep health guidance advisory. | Disable or restrict the affected matching/guidance behavior until corrected and verified. | Development + Testing | Open |
| R-04 | Invalid request or donation status transitions may create inconsistent workflow states. | Medium | High | High | Define allowed state transitions; validate transitions in the service layer; use transactions where multiple database updates must succeed together. | Restore consistent state using a controlled correction, fix the transition logic, and retest affected workflows. | Development | Open |
| R-05 | Database failure, accidental data loss, or partial updates may affect system integrity. | Medium | High | High | Use database constraints and transactions; maintain schema/migration scripts; keep controlled backups of required project data; test setup and recovery procedures. | Restore from a verified backup or rebuild the test database from approved scripts; investigate and document data loss. | Development / Database | Open |
| R-06 | Insufficient automated and manual testing may allow important defects to remain undiscovered. | High | High | High | Prepare tests from requirements; cover core workflows and negative/boundary cases; review test coverage and execute regression tests after fixes. | Prioritize critical workflows, extend testing time, and report unresolved defects and limitations transparently. | Testing responsibility shared by team | Open |
| R-07 | Integration problems between controllers, services, repositories, templates, and database changes may delay completion. | Medium | Medium | Medium | Integrate incrementally; agree interface/data contracts; use feature branches and pull requests; test each integrated workflow. | Revert or isolate the faulty change, resolve interface mismatches, and repeat integration tests. | Development + Team Lead | Open |
| R-08 | Donor matching or page response time may fail the performance targets in the SRS under the defined test conditions. | Medium | Medium | Medium | Test matching with at least 5,000 seeded donors over 20 runs; review query indexes and expensive operations; record measured results. | Profile the slow path, optimize queries or processing, and repeat the same performance test. | Development + Testing | Open |
| R-09 | Team member unavailability or uneven workload may delay assigned project activities and reviews. | Medium | Medium | Medium | Assign clear responsibilities; keep tasks visible; share essential project knowledge; review progress regularly. | Reassign urgent tasks, reduce nonessential work, and agree a revised internal schedule. | Team Lead | Open |
| R-10 | Git merge conflicts or poorly coordinated changes may introduce regressions or overwrite work. | Medium | Medium | Medium | Use feature branches, small commits, pull requests, peer review, and regular synchronization with the main branch. | Resolve conflicts with the affected contributors, run relevant regression tests, and revert if the integrated result is unstable. | All team members | Open |
| R-11 | Sensitive configuration or credentials may be committed or shared unintentionally. | Medium | High | High | Keep secrets out of source control; use environment variables and example configuration files; inspect commits and distributable archives before sharing. | Revoke and rotate exposed credentials, remove them from active distribution, and review repository history and access. | Team Lead + Development | Open |
| R-12 | Missing, outdated, or inconsistent documentation and test evidence may weaken the final submission and make the system difficult to evaluate. | Medium | Medium | Medium | Maintain Markdown source documents; review links and filenames; capture test evidence as work is performed; keep deliverables aligned with the implemented system. | Complete missing records, identify unsupported claims, and clearly list remaining limitations before submission. | Documentation responsibility | Open |

## 3. Additional open requirement-alignment risk

| ID | Risk description | Likelihood | Impact | Priority | Mitigation / preventive action | Contingency / response | Proposed owner | Status |
|---|---|---|---|---|---|---|---|---|
| R-13 | The contact-disclosure behavior described in SRS FR-15 may not match the newer donor-controlled disclosure behavior described in project decisions/README. | Medium | High | High | Review the approved SRS and current implementation with the team and instructor if required; agree one authoritative rule; update requirements, design, implementation, and tests consistently. | Do not claim FR-15 compliance until the rule is formally reconciled and verified; record the approved change and its impact. | Team Lead + Documentation | Open |

## 4. Risk review history

Record each review meeting or meaningful change. Do not overwrite earlier entries.

| Review date | Risks reviewed | Changes made / evidence considered | Reviewed by |
|---|---|---|---|
| 28 November 2026 | Initial register created (R-01 to R-13) | Initial risks and proposed role-based owners recorded; team confirmation still required. | Pending team review |

## 5. Risk update log

Use this table when an individual risk changes. Include evidence or a link to the related GitHub issue, pull request, test report, or meeting record.

| Date | Risk ID | Previous status / priority | New status / priority | Reason and evidence | Updated by |
|---|---|---|---|---|---|
| — | — | — | — | No updates recorded yet. | — |

## 6. Status definitions

- **Open:** Identified and awaiting action or further review.
- **In Progress:** Mitigation or corrective action is actively being carried out.
- **Monitoring:** Mitigation is in place, but the risk still needs observation.
- **Closed:** The team has verified that the risk is no longer relevant or has been adequately resolved. Record supporting evidence before closing.
- **Accepted:** The team has explicitly accepted the remaining risk and documented the reason and approval.

## 7. Review rules

1. Review the register at regular team project reviews and whenever a significant defect, security concern, requirement change, or integration problem occurs.
2. Confirm the proposed owner for each risk. One person should be accountable for following up each risk, even when mitigation is shared.
3. Update likelihood, impact, priority, status, and review date based on evidence—not assumptions.
4. Link risks to GitHub Issues, pull requests, test cases, or defect records where applicable.
5. Do not mark a risk Closed merely because a fix was committed; verify the fix and record the evidence.
6. Keep this register consistent with the risk section of the SQA Plan.
