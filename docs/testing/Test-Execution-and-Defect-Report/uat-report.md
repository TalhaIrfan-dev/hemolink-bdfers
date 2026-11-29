# HemoLink — User Acceptance Testing (UAT) Plan and Report

## 1. Document Purpose

This document defines the planned User Acceptance Testing (UAT) activities for **HemoLink — Blood Donor Finder and Emergency Request System (BDFERS)**. It provides the scenarios, participant record, execution templates, feedback questions, and acceptance calculations required to evaluate the application from the perspective of its intended users.

**Execution status:** UAT has not yet been conducted. All participant results, observations, feedback, and the final acceptance decision must remain pending until actual testing is performed.

## 2. UAT Objectives

- Confirm that representative users can complete the main HemoLink workflows.
- Evaluate whether the interface and validation messages are understandable.
- Check whether users can submit a first-time blood request within the SRS target.
- Evaluate the usability target defined in the SRS using non-team testers.
- Record user difficulties, suggestions, and issues for possible correction.

## 3. Participants and Test Environment

The SRS requires at least **three non-team testers** for the usability acceptance evaluation.

| Field | Planned Details / Actual Details |
|---|---|
| Project | HemoLink — BDFERS |
| Test type | User Acceptance Testing |
| Planned minimum participants | 3 non-team testers |
| Actual participants | Pending |
| Test date | Pending |
| Application version / commit | Pending |
| Browser and version | Pending |
| Operating system / device | Pending |
| Test coordinator | Project team; name to be recorded |
| Test data | Synthetic/sample data only |

Use test accounts and synthetic donor/request data. Do not use real patient information, real personal contact details, or sensitive health data.

## 4. Entry Conditions

UAT should begin when:

- The application can be launched and accessed by the participants.
- Required test accounts and sample data are available.
- The selected workflows are implemented and stable enough to evaluate.
- At least three non-team testers can participate.
- The coordinator can record task outcomes, assistance, and completion times.

If a scenario cannot be executed because a feature or environment is unavailable, record it as **Blocked** and explain why. Do not record it as Passed.

## 5. UAT Scenarios and Expected Results

The following scenarios are planned from the documented HemoLink user workflows. Actual outcomes must be recorded during execution.

| Test ID | User Activity | Expected Result | Execution Status |
|---|---|---|---|
| UAT-01 | Register a new user account using valid sample details | The account is created and the user receives an appropriate confirmation or next step | Pending |
| UAT-02 | Log in with valid credentials and log out | The user can access and end the authenticated session | Pending |
| UAT-03 | Create or update a donor profile | The profile information is saved and displayed correctly to its owner | Pending |
| UAT-04 | Change donor availability | The updated availability is saved and reflected in the relevant interface | Pending |
| UAT-05 | Submit a blood request as a first-time requester | The request is submitted successfully; elapsed time is recorded against the three-minute SRS target | Pending |
| UAT-06 | View matching results and request progress | Potential matches and request status are presented understandably without exposing protected contact details | Pending |
| UAT-07 | Respond to an eligible donor request | The donor can accept or decline the request and the response is reflected appropriately | Pending |
| UAT-08 | Accept a request and explicitly consent to contact sharing | Contact information is disclosed only after the donor has accepted that request and explicitly consented | Pending |
| UAT-09 | Review a Normal request as an administrator | The administrator can review and approve or reject the request; the result is reflected appropriately | Pending |
| UAT-10 | Review notifications and account information | The user can understand relevant notifications and sees only information they are authorized to access | Pending |

If a scenario is not supported by the current implemented application, record the limitation and mark the scenario Blocked or Not Applicable with an explanation. Do not change the expected result merely to obtain a pass.

## 6. Participant Register

| Participant ID | Non-team tester confirmed? | User perspective / workflow | Date | Status |
|---|---|---|---|---|
| UAT-P01 | Pending | Pending | Pending | Not started |
| UAT-P02 | Pending | Pending | Pending | Not started |
| UAT-P03 | Pending | Pending | Pending | Not started |

Do not include unnecessary personal information in this report. Participant IDs are sufficient for recording results.

## 7. Participant Task Execution Record

Use one record per participant and per attempted task. Suggested status values are **Pass**, **Fail**, **Blocked**, and **Not Applicable**. Record whether assistance was needed; a task completed with assistance does not count as an unassisted completion.

| Participant ID | Test ID | Outcome | Completed without assistance? | Duration (if applicable) | Observations / Issue ID |
|---|---|---|---|---|---|
| Pending | Pending | Pending | Pending | Pending | Pending |

### First-Time Request Submission Timing

Record the time taken by each first-time requester to complete UAT-05.

| Participant ID | Start Time | Completion Time | Elapsed Time | At or Under 3 Minutes? | Notes |
|---|---|---|---|---|---|
| UAT-P01 | Pending | Pending | Pending | Pending | Pending |
| UAT-P02 | Pending | Pending | Pending | Pending | Pending |
| UAT-P03 | Pending | Pending | Pending | Pending | Pending |

## 8. Feedback Questionnaire

Ask each participant the following questions after the tasks. Record their actual answers or a concise faithful summary.

1. Was it clear how to navigate the application?
2. Were page headings, labels, and instructions understandable?
3. Were form validation messages clear about the affected field and the rule?
4. Was submitting a blood request straightforward?
5. Were matching results and request statuses understandable?
6. Could you understand when donor contact information would become visible?
7. Did you encounter any confusing, unexpected, or difficult steps?
8. What one improvement would make the application easier to use?

| Participant ID | Positive Feedback | Difficulties / Confusion | Suggested Improvements |
|---|---|---|---|
| UAT-P01 | Pending | Pending | Pending |
| UAT-P02 | Pending | Pending | Pending |
| UAT-P03 | Pending | Pending | Pending |

## 9. SRS Acceptance Criteria and Evaluation

The consolidated SRS defines the following measurable usability criteria:

| Criterion | SRS Target | Actual Result | Status |
|---|---|---|---|
| Non-team testers | At least 3 | Pending | Pending |
| Unassisted task completion | At least 80% of predefined acceptance-test tasks | Pending | Pending |
| First-time requester task time | Submit a blood request within 3 minutes | Pending | Pending |
| Validation-message clarity | Identify the affected field and explain the validation rule | Pending | Pending |

### 9.1 Unassisted Task Completion Rate

Calculate the rate using the applicable tasks actually attempted by participants:

`Unassisted Task Completion Rate = (Number of applicable tasks completed without assistance / Total applicable tasks attempted) × 100`

Acceptance target: **at least 80%**.

State the numerator and denominator in the final report. Exclude tasks that were not attempted or formally marked Not Applicable, and explain exclusions. Do not count a task completed with assistance as unassisted.

### 9.2 First-Time Requester Time

Compare each participant's measured UAT-05 duration with the SRS target of **3 minutes**. Report individual results and the number of participants meeting the target. Do not infer completion time from an informal estimate.

### 9.3 Validation Messages

During relevant form tasks, inspect the actual validation messages. Record whether each message identifies the affected field and explains the validation rule. Attach screenshots where appropriate.

## 10. UAT Issues and Follow-Up

Record issues discovered during UAT in the project's defect log or issue tracker. Assign an issue/defect ID and track its severity, priority, correction, and retest separately.

| Issue / Defect ID | Related UAT ID | Description | Severity | Priority | Follow-up Status |
|---|---|---|---|---|---|
| Pending | Pending | No UAT findings recorded yet | Pending | Pending | Pending |

## 11. Exit Conditions and Final Decision

UAT evaluation can be finalized after:

- At least three non-team testers have participated, or the shortfall is explicitly documented.
- Executed tasks, actual outcomes, assistance, and observations are recorded.
- The SRS usability criteria have been evaluated using actual measurements.
- Feedback and discovered issues have been documented.
- The final decision and any conditions are recorded.

**Final UAT decision:** Pending actual execution.

- [ ] Accepted
- [ ] Accepted with issues / conditions
- [ ] Not accepted; corrective work required

**Summary of results:** Pending.

**Outstanding issues / conditions:** Pending.

**Reviewed by:** Pending.

**Review date:** Pending.

## 12. Evidence to Attach After Execution

When UAT is conducted, add relevant evidence under `docs/testing/evidence/`, for example:

- Participant task sheets using participant IDs rather than names.
- Screenshots showing the tested application workflows.
- Timing records for first-time request submission.
- Completed feedback forms or summarized feedback.
- Defect/issue references and retest evidence, where applicable.

Do not add fabricated screenshots, participant responses, signatures, or test results. Until execution takes place, UAT remains **planned / not executed**.
