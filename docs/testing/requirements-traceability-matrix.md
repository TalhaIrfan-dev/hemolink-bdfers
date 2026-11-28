# HemoLink – Requirements Traceability Matrix

This matrix links the requirements in the HemoLink SRS to the planned test cases in `test-cases.md`.

## 1. Functional Requirements

| SRS Requirement ID | Requirement | Related Test Case IDs |
|---|---|---|
| FR-01 | User Registration | TC-FR01-01, TC-FR01-02 |
| FR-02 | User Login and Logout | TC-FR02-01, TC-FR02-02 |
| FR-03 | Role-Based Access Control | TC-FR03-01, TC-FR03-02 |
| FR-04 | Donor Profile Management | TC-FR04-01, TC-FR04-02 |
| FR-05 | Donor Availability Management | TC-FR05-01, TC-FR05-02 |
| FR-06 | Donor Eligibility Assessment (Advisory) | TC-FR06-01, TC-FR06-02 |
| FR-07 | Blood Request Submission | TC-FR07-01, TC-FR07-02 |
| FR-08 | Request Validation and Storage | TC-FR08-01, TC-FR08-02 |
| FR-09 | Request Tracking and Management | TC-FR09-01, TC-FR09-02 |
| FR-10 | Blood Group Compatibility | TC-FR10-01, TC-FR10-02 |
| FR-11 | Automatic Donor Matching | TC-FR11-01, TC-FR11-02, TC-FR11-03 |
| FR-12 | Viewing Matching Results | TC-FR12-01, TC-FR12-02 |
| FR-13 | Donor Notifications | TC-FR13-01, TC-FR13-02 |
| FR-14 | Donor Response Management | TC-FR14-01, TC-FR14-02 |
| FR-15 | Donor Contact Privacy and Consent | TC-FR15-01, TC-FR15-02, TC-FR15-03 |
| FR-16 | Administrator Request Management | TC-FR16-01, TC-FR16-02 |
| FR-17 | Donor Record Administration | TC-FR17-01, TC-FR17-02 |
| FR-18 | Donation Outcome Reporting | TC-FR18-01, TC-FR18-02 |
| FR-19 | Input Validation and Data Integrity | TC-FR19-01, TC-FR19-02, TC-FR19-03 |
| FR-20 | Account Settings | TC-FR20-01, TC-FR20-02, TC-FR20-03 |
| FR-21 | Requester and Donor Dashboards | TC-FR21-01, TC-FR21-02, TC-FR21-03 |

## 2. Non-Functional Requirements

| SRS Requirement ID | Requirement | Related Test Case IDs |
|---|---|---|
| NFR-01 | Performance | TC-NFR01-01 |
| NFR-02 | Security | TC-NFR02-01, TC-NFR02-02 |
| NFR-03 | Privacy | TC-NFR03-01, TC-NFR03-02 |
| NFR-04 | Reliability | TC-NFR04-01, TC-NFR04-02 |
| NFR-05 | Usability | TC-NFR05-01 |
| NFR-06 | Responsive Design | TC-NFR06-01 |
| NFR-07 | Maintainability | TC-NFR07-01 |
| NFR-08 | Compatibility | TC-NFR08-01 |

## 3. Testing Coverage Summary

| Category | Number of Requirements | Number of Planned Test Cases |
|---|---:|---:|
| Functional Requirements | 21 | 48 |
| Non-Functional Requirements | 8 | 11 |
| **Total** | **29** | **59** |

## 4. Notes

- Test case identifiers follow the identifiers already listed in the SRS.
- Each test case is described in `test-cases.md`.
- A planned test case does not mean the requirement has passed.
- Actual results, pass/fail status, and evidence will be added after test execution.
- If a requirement or test case changes, this matrix must also be updated.



## 5. Execution Coverage Update – 28 November 2026

The following requirements have been exercised in the user-confirmed manual system tests:

| Requirement ID | Related test case(s) | System-test scenario | Reported result |
|---|---|---|---|
| FR-06 | TC-FR06-02 | ST-03 – Not Advised eligibility guidance and acknowledgement | PASS |
| FR-11 | TC-FR11-01, TC-FR11-02 | ST-01 – Critical immediate matching; ST-02 – Normal matching after approval | PASS |
| FR-12 | TC-FR12-01 | ST-01 – Anonymous matching results | PASS |
| FR-13 | TC-FR13-01 | ST-01 and ST-02 – Donor notifications at the correct workflow stage | PASS |
| FR-14 | TC-FR14-01, TC-FR14-02 | ST-03 – Health-check advisory, acceptance, decline, and duplicate-response prevention | PASS |
| FR-15 | TC-FR15-01 | ST-01 – Contact details hidden before donor response/consent | PASS |

**Important:** These are user-confirmed system-test results, not a claim that all test cases for the listed requirements have passed. FR-15 consent-based disclosure after acceptance, and contact revocation scenarios, remain to be tested. Evidence screenshots for ST-01 to ST-03 are pending. The planned test-case totals above remain unchanged; execution status must not be inferred for untested cases.
