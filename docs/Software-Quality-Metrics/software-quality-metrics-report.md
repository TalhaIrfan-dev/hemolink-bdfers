# HemoLink – Software Quality Metrics Report

**Project:** HemoLink – Blood Donor Finder and Emergency Request System (BDFERS)  
**Course:** Software Quality Engineering (SQE)  
**Deliverable:** D7 – Software Quality Metrics Report  
**Measurement / reporting cut-off:** 29 November 2026  
**Source records:** D6 Test Execution Report, Requirements Traceability Matrix, Defect Report, and attached automated test evidence `AUTO-E04.png`.

---

## 1. Introduction

This report evaluates selected software quality measures for HemoLink using the test execution and defect records available up to 29 November 2026. It presents four metrics with calculations, collected evidence, interpretation, and recommendations. Only measurements supported by the project records are included.

The metrics are:

1. Automated test pass rate.
2. Requirements-to-test mapping coverage.
3. Reported manual system-scenario pass rate.
4. Recorded application defect status distribution.

These metrics describe different aspects of quality. They must not be combined into a single quality score. In particular, a complete automated test pass rate does not prove that every requirement has been fully verified. Metric 3 is based on project-owner-reported walkthrough outcomes and is not formal UAT; Metric 4 summarizes production application defect status.

## 2. Project and Measurement Overview

HemoLink is a Spring Boot and Thymeleaf web application for blood donor discovery and emergency blood requests. The testing records include unit/application-context tests, controller/MVC tests, selected service-level integration tests, and user-confirmed manual system scenarios.

### 2.1 Evidence sources

| Evidence ID / record | Evidence used | What it supports |
|---|---|---|
| `AUTO-E04.png` | Final full-suite Maven terminal screenshot, stored under `docs/testing/evidence/` | 122 tests passed, no failures/errors/skips, and `BUILD SUCCESS` |
| `test-execution-report.md` | D6 test execution record | Test totals, execution date, scope, and testing limitations |
| `requirements-traceability-matrix.md` | D6 requirements traceability matrix | Count of functional and non-functional requirements mapped to test cases |
| `defect-report.md` | D6 defect log | Recorded application defect count and current dispositions |

### 2.2 Automated test execution baseline

The authoritative automated result is the complete Maven test run dated 29 November 2026.

| Test category | Test classes | Test methods passed |
|---|---:|---:|
| Unit/application-context | 6 | 61 |
| Controller/MVC | 12 | 47 |
| Integration | 6 | 14 |
| **Total** | **24** | **122** |

The final run reported 122 tests run, 122 passed, 0 failures, 0 errors, 0 skipped, and `BUILD SUCCESS`. The reported total execution time was 26.101 seconds. This is the duration of the Maven test run, not an application response-time measurement.

The integration tests use mocked repositories for important workflows. The current evidence does not establish actual MySQL/JPA repository integration or database transaction behavior against a live database.

## 3. Selected Software Quality Metrics

### 3.1 Metric 1 – Automated Test Pass Rate

**Purpose:** Measures the proportion of executed automated test methods that passed in the final full-suite run.

**Formula:**

`Automated Test Pass Rate = (Passed test methods / Total executed test methods) × 100`

**Calculation:**

`(122 / 122) × 100 = 100%`

| Measure | Result |
|---|---:|
| Total automated tests executed | 122 |
| Passed | 122 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| **Automated test pass rate** | **100%** |

**Evidence:** `AUTO-E04.png` and the final full-suite execution entry in `test-execution-report.md`.

**Interpretation:** All 122 automated test methods passed in the recorded full-suite run. This indicates that the tested unit/application-context logic, selected MVC behavior, and selected integration workflows were stable under the recorded test conditions. It does not establish that all application behavior is defect-free. The two dashboard chart defects remain unresolved, and actual MySQL/JPA integration, formal UAT, and several non-functional areas have not been demonstrated by this test run.

**Recommendation:** Preserve the full-suite test command and output as regression evidence. Run the complete suite after future code changes, and add automated tests for the currently unresolved dashboard chart behavior if the team later decides to address those defects.

### 3.2 Metric 2 – Requirements-to-Test Mapping Coverage

**Purpose:** Measures whether each requirement listed in the D6 traceability matrix has at least one associated test-case mapping.

**Formula:**

`Requirements-to-Test Mapping Coverage = (Requirements mapped to test cases / Total requirements listed) × 100`

**Calculation:**

`(29 / 29) × 100 = 100%`

| Requirement category | Total requirements | Requirements mapped |
|---|---:|---:|
| Functional requirements | 21 | 21 |
| Non-functional requirements | 8 | 8 |
| **Total** | **29** | **29** |
| **Requirements-to-test mapping coverage** |  | **100%** |

**Evidence:** `requirements-traceability-matrix.md`, particularly its coverage summary and the functional, non-functional, and test traceability sections.

**Interpretation:** Every one of the 29 requirements recorded in the SRS is linked to one or more test cases in the matrix. This is a traceability or mapping result only. It does not mean that all 29 requirements have been executed, passed, or fully verified. The matrix itself identifies partial verification and known defects. For example, administrator and requester dashboard chart behavior remains unresolved, and the critical request timeline correction still requires separate retest evidence.

**Recommendation:** Maintain the RTM as a living record. Update each requirement's test status when tests are executed, attach evidence for important outcomes, and clearly distinguish mapped, executed, passed, failed, blocked, and partially verified requirements.

### 3.3 Metric 3 – Reported Manual System-Scenario Pass Rate

**Purpose:** Measures the percentage of the ten manual system-test scenarios (ST-01 to ST-10) reported by the project owner as passed during walkthroughs.

| Measure | Result | Evidence status |
|---|---:|---|
| Scenarios reported as passed | 10 | User-confirmed |
| Scenarios reported/executed | 10 | User-confirmed |
| Supporting screenshots | Pending | Not yet attached in the referenced D6 record |

**Formula:**

`Reported manual scenario pass rate = (Reported passed scenarios / Scenarios reported) × 100`

**Calculation:**

`(10 / 10) × 100 = 100%`

**Result:** 100% reported pass rate (10 of 10 manual scenarios), based on user confirmation.

**Evidence:** Project-owner confirmation of the ST-01 to ST-10 walkthrough outcomes. Supporting screenshots were still pending in the referenced D6 record at the reporting cut-off.

**Interpretation:** The reported walkthroughs cover key workflows including Critical and Normal requests, donor responses and consent, donation outcomes, request closure, donor administration, notifications, account settings/data isolation, and administrator access. This result is user-confirmed but not independently evidenced in the report and must not be represented as formal UAT.

The admin dashboard and requester dashboard charts have been reported as not working properly and intentionally left unresolved / Won't Fix. The reported ST-10 pass concerns admin dashboard summary counts, filtering, decisions, queues, and access control; it does not establish that dashboard charts work correctly. The requester dashboard chart issue is also a known limitation.

**Recommendation:** Attach dated screenshots or recordings for each manual scenario, update scenario status if evidence contradicts the reported result, and add explicit manual test cases for both dashboard chart defects. Execute formal UAT separately with representative non-team participants.

### 3.4 Metric 4 – Recorded Application Defect Status Distribution

**Purpose:** Describes the current disposition of the production application defects recorded in the D6 defect report. This is a status distribution, not a measure of overall product quality or defect-removal effectiveness.

**Formula:**

`Defect status percentage = (Defects in a status category / Total recorded application defects) × 100`

**Calculation:**

- Resolved: `(1 / 3) × 100 = 33.33%`
- Deferred / Won't Fix: `(2 / 3) × 100 = 66.67%`

| Application defect | Current recorded status | Count |
|---|---|---:|
| Critical request timeline (`DEF-APP-001`) | Resolved according to user confirmation; separate retest evidence pending | 1 |
| Administrator dashboard charts (`DEF-APP-002`) | Deferred / Won't Fix by team decision; unresolved | 1 |
| Requester dashboard charts (`DEF-APP-003`) | Deferred / Won't Fix by team decision; unresolved | 1 |
| **Total recorded application defects** |  | **3** |

| Status category | Count | Percentage |
|---|---:|---:|
| Resolved | 1 | 33.33% |
| Deferred / Won't Fix (unresolved) | 2 | 66.67% |
| **Total** | **3** | **100%** |

**Evidence:** `defect-report.md`, application defect log entries `DEF-APP-001` through `DEF-APP-003`, and the related observations in `test-execution-report.md` for ST-09 and ST-10.

**Interpretation:** One of the three recorded application defects is reported as resolved. Two remain unresolved because the team decided not to fix the administrator and requester dashboard chart issues in this release. The resolved timeline issue is based on user confirmation; the exact fix reference and separate retest evidence were not available in the D6 record at the reporting cut-off. Therefore, the 33.33% figure is a recorded status ratio, not independently verified defect removal effectiveness. The two unresolved chart issues remain known product limitations.

The three test setup/configuration issues in the D6 report are excluded from this metric because they were test-environment or test-fixture corrections, not confirmed production application defects.

**Recommendation:** Keep both dashboard chart defects visible in the known limitations section and in future release planning. If the timeline correction is to be treated as fully verified, attach its correction reference and a separate successful retest record. Do not describe the application as defect-free.

## 4. Overall Interpretation

The selected metrics provide the following view of HemoLink at the reporting cut-off:

- The final automated regression suite achieved a 100% pass rate (122 of 122 tests).
- The RTM achieved 100% requirements-to-test mapping (29 of 29 requirements mapped), but mapping is not equivalent to execution or successful verification.
- The reported manual system-test result is 10/10 scenarios (100%), based on user confirmation; supporting screenshots remain pending, so this is not independently evidenced or formal UAT.
- Of the three recorded production application defects, one is reported resolved and two remain deferred/Won't Fix.

Taken together, the results show that the automated tests included in the final suite passed and that the project has traceability links for all SRS requirements. However, the unresolved dashboard chart defects, pending evidence for the timeline retest, and limits in database integration and non-functional verification mean that the results should not be interpreted as proof of complete product quality.

## 5. Measurement Limitations

The following measurements are intentionally not reported because the available records do not support reliable calculations:

- **Defect density:** No agreed and verified product-size measure (such as a measured source-line count or function-point count) is available in the D6 evidence.
- **Application response time:** The 26.101-second figure is the duration of the Maven test run, not a measured user-facing response time. No response-time test results are recorded.
- **Code coverage:** No coverage-tool report or measured line/branch coverage percentage is included in the evidence.
- **Formal UAT completion rate:** UAT is planned but has not yet been documented as executed with participants, dates, feedback, and outcomes.
- **Manual system-test pass rate evidence limitation:** The 10/10 result is user-confirmed, but screenshots are pending and the chart defects remain known limitations. It is included as a reported metric with this qualification, not as independently evidenced testing or formal UAT.
- **Real database integration coverage:** The recorded integration tests use mocked repositories; no actual MySQL/JPA integration result is established.

These exclusions follow the D7 instruction not to report invented or unsupported measurements.

## 6. Recommendations

1. **Maintain automated regression testing.** Run the complete Maven suite after each meaningful change and retain the terminal output as evidence.
2. **Improve requirement verification traceability.** Continue updating the RTM with execution status and evidence, not just test-case links.
3. **Retain and communicate known defects.** Keep the two dashboard chart issues documented as unresolved Won't Fix items and identify them as release limitations.
4. **Complete defect retesting evidence.** Add the correction reference and separate retest result for the critical request timeline issue.
5. **Strengthen integration evidence.** Add tests using a test database to verify repository persistence, JPA mappings, database constraints, and transaction behavior.
6. **Complete pending quality activities.** Execute and document UAT and the planned non-functional checks before making broader claims about usability, performance, compatibility, or overall product readiness.

## 7. Conclusion

Based on the available D6 records dated 29 November 2026, HemoLink achieved a 100% automated test pass rate across 122 test methods and 100% requirements-to-test mapping across 29 SRS requirements. Ten manual system scenarios were reported as passed (100%) by the project owner, although supporting screenshots remain pending and this is not formal UAT. The application defect register contains three production defects: one is reported resolved, while two dashboard chart defects remain unresolved and deferred by team decision. These results demonstrate successful execution of the recorded automated suite and complete test mapping, but they do not establish complete requirements verification or a defect-free product. Further retesting evidence, database integration testing, UAT, and non-functional verification remain important quality activities.

---

**Report status:** Prepared from the D6 records available at the 29 November 2026 reporting cut-off. Update the figures and interpretations if new test executions, defect decisions, or evidence are added.
