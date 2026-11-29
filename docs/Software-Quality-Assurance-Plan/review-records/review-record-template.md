# HemoLink — Review Record Template

> Use this template to document an actual requirements, design, or code review. Create one record for each meaningful review. Do not mark items as passed or invent reviewers, dates, findings, approvals, or evidence unless the review actually took place.

## 1. Review Information

| Field | Details |
|---|---|
| Review ID | CR-___ |
| Review type | Requirements / Design / Code |
| Review date | YYYY-MM-DD |
| Artifact / component reviewed | |
| Version, commit, or pull request | |
| Author / responsible team member | |
| Reviewer(s) | |
| Review scope | |
| Related requirement(s) / issue(s) | |

## 2. Review Checklist

For each applicable item, select **Pass**, **Needs correction**, or **N/A**. Add a finding in Section 3 for every item marked Needs correction.

### A. Requirements review

| # | Checkpoint | Result | Notes / finding ID |
|---|---|---|---|
| RQ-01 | Requirement is clear and unambiguous | | |
| RQ-02 | Requirement is complete and consistent with related requirements | | |
| RQ-03 | Requirement is testable and has verifiable acceptance criteria | | |
| RQ-04 | Requirement is traceable to its source and relevant tests | | |
| RQ-05 | Security, privacy, and role-based access implications are addressed | | |
| RQ-06 | Requirement does not conflict with the agreed project scope | | |

### B. Design review

| # | Checkpoint | Result | Notes / finding ID |
|---|---|---|---|
| DS-01 | Design is consistent with the approved layered architecture | | |
| DS-02 | Component responsibilities and interfaces are clear | | |
| DS-03 | Data model and relationships support the requirements | | |
| DS-04 | Authentication, authorization, and privacy controls are considered | | |
| DS-05 | Error handling and failure scenarios are considered | | |
| DS-06 | Design is consistent with the SRS and approved project decisions | | |
| DS-07 | Design is maintainable and avoids unnecessary complexity | | |

### C. Code review

| # | Checkpoint | Result | Notes / finding ID |
|---|---|---|---|
| CD-01 | Code implements the intended requirement or issue | | |
| CD-02 | Naming, formatting, and coding conventions are followed | | |
| CD-03 | Responsibilities remain in the appropriate application layer | | |
| CD-04 | Input validation and error handling are appropriate | | |
| CD-05 | Authentication and role-based authorization are enforced where required | | |
| CD-06 | Database access is safe; transactions and constraints are handled where needed | | |
| CD-07 | Tests are added or updated for the changed behavior | | |
| CD-08 | No passwords, secrets, or sensitive local configuration are committed | | |
| CD-09 | Relevant documentation is updated | | |
| CD-10 | No unrelated generated files or temporary artifacts are included | | |

## 3. Review Findings

Record each issue that needs action. If there are no findings, write **No findings**.

| Finding ID | Checklist item | Description and evidence | Severity | Required action | Owner | Status |
|---|---|---|---|---|---|---|
| F-01 | | | Critical / High / Medium / Low | | | Open / In progress / Resolved |

## 4. Review Decision

Select one:

- [ ] Approved
- [ ] Approved with required changes
- [ ] Rejected — substantial rework required
- [ ] Pending — review is incomplete

**Decision rationale:**

_Write the reason for the decision and identify any conditions that must be satisfied before merge or acceptance._

## 5. Follow-up and Re-review

| Field | Details |
|---|---|
| Required follow-up | |
| Responsible person | |
| Target date | |
| Re-review date | |
| Re-review outcome | |
| Evidence (PR link, commit, issue, test result, screenshot, etc.) | |

## 6. Sign-off

| Role | Name | Date | Confirmation / reference |
|---|---|---|---|
| Author / owner | | | |
| Reviewer | | | |
| Approver (if applicable) | | | |

---

## How to use this template

1. The author opens a pull request or submits the artifact for review.
2. A team member other than the author performs the review where practical.
3. The reviewer completes the applicable checklist and records specific findings.
4. The author addresses required changes and links the relevant commits or evidence.
5. The reviewer re-checks resolved findings and records the final decision.
6. Save the completed record in this folder using a descriptive filename, for example:
   - `CR-001-code-registration-validation.md`
   - `CR-002-design-donor-matching.md`
   - `CR-003-requirements-emergency-request.md`

**Evidence rule:** A completed review record is project evidence. Keep it factual and link it to the actual pull request, commit, issue, or reviewed document. Do not create retrospective approvals or claim that a review occurred when it did not.
