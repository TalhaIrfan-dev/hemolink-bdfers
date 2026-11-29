# HemoLink — Software Quality Assurance Plan

**Project:** Blood Donor Finder and Emergency Request System (BDFERS)  
**Project Name:** HemoLink  
**Course:** Software Quality Engineering  
**Institution:** Sukkur IBA University  
**Semester:** BS Software Engineering — Semester V, Fall 2026  
**Instructor:** Dr. Khursheed Ali

**Prepared by:**
- Talha Irfan — Team Lead
- Ghulam Mustafa — Team Member
- Sumera Naz — Team Member

> Markdown version generated from the team's organized SQA Plan DOCX. Keep this file and the DOCX/PDF aligned when making revisions.

# 1. Introduction

## 1.1 Purpose

This Software Quality Assurance (SQA) Plan defines the quality objectives, quality attributes, standards, review activities, risk management procedures, and testing strategy that will be followed during the development and evaluation of HemoLink.

The purpose of this plan is to ensure that the application satisfies its documented requirements, protects user information, handles blood requests reliably, and remains maintainable and usable.

## 1.2 Scope

This plan applies to the HemoLink web application and its development lifecycle, including:

User registration, authentication, and authorization.

Donor profile and availability management.

Emergency blood request management.

Blood-group compatibility and donor matching.

Donor responses and contact disclosure.

Donation outcome reporting.

Administrative request and donor management.

Notifications and dashboards.

Database operations and data integrity.

## 1.3 Quality Assurance Approach

Quality assurance will be performed throughout development rather than only at the end of the project. The team will use requirements reviews, design and code reviews, automated tests, manual functional tests, defect tracking, and quality evaluation.

GitHub will be used for version control, collaboration, pull requests, and issue tracking.

# 2. Quality Objectives and Quality Attributes

The following objectives define the expected quality of HemoLink.

| ID | Quality attribute | Quality objective and measurable target | Verification method |
| --- | --- | --- | --- |
| NFR-01 | Performance | Donor matching over 5,000 seeded donor records must average 2 seconds or less across 20 test runs. Standard pages must load within 3 seconds. The system must support 10 simultaneous users without errors under defined test conditions. | Timing tests and concurrent-user tests. Record machine specifications and dataset size. |
| NFR-02 | Security | Passwords must use salted password hashes. Database queries must be parameterized, output must be escaped, and protected endpoints must enforce server-side authorization. Sessions must expire after 30 minutes of inactivity. | Database inspection, SQL injection tests, output-security checks, and authorization tests. |
| NFR-03 | Privacy | Donor names and phone numbers must remain hidden from requesters until the donor accepts the specific request and explicitly consents to sharing contact information. Only the requester associated with that request may view the disclosed contact information. Administrator approval is not required for contact disclosure. Date of birth, weight, and other private eligibility information must not be exposed. Only dummy or sample personal data may be used during development and testing. | Privacy and access-control tests, decision-table testing, and sample-data review. |
| NFR-04 | Reliability | Invalid inputs and unexpected errors must not expose internal technical details or corrupt existing records. The defined negative test suite must produce no HTTP 500 errors, and multi-step database updates must remain consistent. | Negative testing, error monitoring, fault testing, and database consistency checks. |
| NFR-05 | Usability | At least 80% of predefined UAT tasks must be completed without assistance by at least three non-team testers. A first-time requester must be able to submit a blood request within 3 minutes. Validation messages must identify the affected field and explain the validation rule. | User Acceptance Testing, task-completion timing, and validation-message review. |
| NFR-06 | Responsive design | Main pages must remain usable at a minimum screen width of 360 pixels and adapt to commonly used desktop, tablet, and mobile screen sizes. | Browser developer tools and responsive-layout testing at different screen sizes. |
| NFR-07 | Maintainability | Configurable values, such as donor eligibility thresholds, must be kept in a centralized location. Date-dependent eligibility calculations must support a reference date for repeatable testing. Each code merge must be reviewed by another team member. | Code review, unit tests using fixed reference dates, and GitHub pull-request review records. |
| NFR-08 | Compatibility | Core workflows must work in the latest stable version of Google Chrome and at least one of Microsoft Edge or Mozilla Firefox. | Manual cross-browser testing of registration, login, donor profiles, blood requests, matching, and administration workflows. |

## 2.1 Quality Acceptance Principles

Important functional requirements must have corresponding test cases.

Security and privacy controls must be enforced on the backend.

Invalid input must be rejected with understandable validation feedback.

Critical database operations must preserve data consistency.

Configurable donor guidance must not be presented as medical advice or clinical clearance.

Quality claims must be supported by actual review or test evidence.

# 3. Quality Standards and Coding Conventions

## 3.1 General Quality Standards

The HemoLink development team will follow these practices throughout implementation:

Consistency: All team members must follow the same naming conventions, project structure, and coding practices.

Readability: Code must be understandable, properly formatted, and organized into meaningful classes and methods.

Modularity: Each component must have a clear responsibility to reduce unnecessary dependencies.

Security: Authentication, authorization, input validation, password protection, and privacy controls must be enforced on the server side.

Maintainability: Configurable business rules must be centralized rather than scattered throughout the application.

Testability: Important business logic must be designed so that it can be tested independently.

Traceability: Changes to requirements and functionality should be reflected in relevant documentation, test cases, and GitHub issues.

## 3.2 Java and Spring Boot Coding Conventions

The following conventions will be applied to Java and Spring Boot source code:

| Area | Standard or convention |
| --- | --- |
| Class names | Use PascalCase, e.g., DonorService, RequestController. |
| Method and variable names | Use camelCase, e.g., findEligibleDonors(), requestStatus. |
| Constants | Use uppercase letters with underscores, e.g., MAX_SESSION_TIMEOUT. |
| Packages | Use lowercase names organized by application responsibility. |
| Methods | Keep methods focused on one responsibility and avoid unnecessarily large methods. |
| Classes | Follow the Single Responsibility Principle where practical. |
| Dependency injection | Prefer constructor-based dependency injection. |
| Exception handling | Handle expected errors appropriately and avoid exposing internal technical details to users. |
| Validation | Validate user input on the server side before processing or storing it. |
| Documentation | Add comments or JavaDoc where the purpose or behavior of complex logic is not self-evident. |

## 3.3 Architecture and Separation of Responsibilities

HemoLink follows a layered architecture. The team must preserve the separation of responsibilities between the application layers.

Controller Layer: Handles HTTP requests, receives user input, and returns appropriate responses or views.

Service Layer: Contains business logic, validation rules, and application workflows.

Repository Layer: Handles database access and persistence operations.

Entity and Model Layer: Represents application data and database entities.

DTO Layer: Transfers data between application components without unnecessarily exposing internal entity structures.

Configuration and Security: Keeps application configuration and security-related rules organized and centralized.

Controllers should not contain database queries or complex business logic. Repositories should focus on data access rather than application workflows.

## 3.4 Database Standards

The following database practices will be followed:

Use meaningful and consistent table and column names.

Define primary keys and foreign keys to maintain relationships between records.

Apply appropriate constraints to prevent invalid or inconsistent data.

Use parameterized queries and safe database access practices.

Use database transactions for operations involving multiple related updates.

Store passwords as secure salted hashes rather than plain text.

Use database migrations to manage changes to the database schema.

Avoid using real personal information in development and testing datasets.

Keep database credentials and other sensitive configuration outside the shared source repository.

## 3.5 Frontend Standards

The frontend will follow these conventions:

Use consistent HTML structure and meaningful element names.

Keep CSS styling separate from HTML templates wherever practical.

Use consistent spacing, typography, colors, and reusable interface components.

Ensure forms provide understandable validation messages.

Keep navigation and page layouts consistent across the application.

Design pages to remain usable on desktop, tablet, and mobile screens, including the SRS minimum width of 360 pixels.

Avoid exposing sensitive donor information in page content or client-side scripts.

## 3.6 Git and GitHub Collaboration Standards

The team will use Git and GitHub to maintain source-code history and coordinate development.

Use descriptive branch names, such as feature/donor-profile and fix/request-validation.

Write meaningful commit messages that describe the changes.

Keep commits focused on related changes.

Use pull requests to propose changes to the main branch.

Require review by another team member before merging code.

Resolve merge conflicts carefully and verify affected functionality.

Use GitHub Issues to record tasks, defects, and improvement work.

Do not commit passwords, database credentials, private keys, or other sensitive information.

## 3.7 Code Review Standards

Before code is merged, the reviewer should verify that:

The implementation follows the established layered architecture.

Naming, formatting, and project structure are consistent.

Business logic is located in the appropriate service or component.

Input validation and exception handling are appropriate.

Authentication and authorization checks are enforced where required.

Database operations preserve data consistency.

Sensitive information is not unnecessarily exposed.

Relevant tests are included or updated.

Existing functionality has not been unintentionally broken.

The pull request description clearly explains the changes.

These conventions will be applied throughout development and reviewed during pull-request reviews and quality assessments.

# 4. Review Checklists

Reviews will be conducted at different stages of the HemoLink development process to identify defects, inconsistencies, omissions, and deviations from agreed requirements and design standards. Each review should be documented, and identified issues should be corrected or recorded for follow-up.

## 4.1 Requirements Review Checklist

The requirements review ensures that the Software Requirements Specification (SRS) is complete, clear, consistent, feasible, and testable.

| No. | Review Item | Verification |
| --- | --- | --- |
| 1 | Requirements completeness | Are all major system functions and user needs documented? |
| 2 | Requirements clarity | Is each requirement understandable and unambiguous? |
| 3 | Functional requirements | Are registration, authentication, donor management, blood requests, matching, and administrative functions covered? |
| 4 | Non-functional requirements | Are performance, security, privacy, reliability, usability, responsiveness, maintainability, and compatibility addressed? |
| 5 | Requirement consistency | Are there any conflicting requirements or inconsistent terms? |
| 6 | Feasibility | Can the requirements be implemented using the selected technology and available project resources? |
| 7 | Testability | Can each requirement be verified through an inspection, test, or other measurable method? |
| 8 | Acceptance criteria | Does each major requirement have clear acceptance criteria? |
| 9 | Traceability | Can requirements be traced to design components and planned test cases? |
| 10 | Privacy and security | Are authentication, authorization, and donor information protection requirements clearly specified? |
| 11 | Scope | Are requirements within the approved project scope? |
| 12 | Limitations | Are system limitations and exclusions documented? |

Review outcome: Requirements that are unclear, incomplete, conflicting, or not testable must be clarified and updated in the SRS before being treated as finalized.

## 4.2 Design Review Checklist

The design review verifies that the system architecture, database design, components, and user interface are consistent with the approved requirements.

| No. | Review Item | Verification |
| --- | --- | --- |
| 1 | Architecture | Does the design follow the selected layered architecture? |
| 2 | Separation of concerns | Are presentation, business logic, and data access responsibilities separated? |
| 3 | Component responsibilities | Does each component have a clearly defined responsibility? |
| 4 | Database design | Are entities, attributes, primary keys, and foreign keys properly defined? |
| 5 | Data integrity | Are appropriate constraints and relationships included to protect data consistency? |
| 6 | Authentication design | Does the design provide secure registration, login, and logout workflows? |
| 7 | Authorization design | Are user roles and access restrictions represented correctly? |
| 8 | Donor privacy | Does the design protect sensitive donor information and reflect the approved contact-disclosure requirements? |
| 9 | Request workflow | Are blood request creation, review, donor responses, and closure represented consistently? |
| 10 | Error handling | Does the design account for invalid operations and unexpected errors? |
| 11 | Interface consistency | Are pages and navigation elements consistent across the application? |
| 12 | Maintainability | Can components be modified without unnecessary changes to unrelated components? |
| 13 | Traceability | Can major design components be linked to their corresponding requirements? |

Review outcome: Design issues must be corrected in the relevant diagrams, database design, or technical documentation before implementation proceeds or the affected implementation is accepted.

## 4.3 Code Review Checklist

Code reviews will be performed by another team member before changes are merged into the main branch. The purpose is to identify implementation defects and ensure that code follows the project's quality and security conventions.

| No. | Review Item | Verification |
| --- | --- | --- |
| 1 | Coding conventions | Does the code follow the agreed Java naming and formatting conventions? |
| 2 | Readability | Are classes, methods, and variables clearly named and easy to understand? |
| 3 | Single responsibility | Does each class and method have a focused responsibility? |
| 4 | Architecture | Is business logic kept out of controllers and database operations handled through repositories? |
| 5 | Input validation | Are user inputs validated on the server side? |
| 6 | Security | Are passwords hashed and sensitive information protected? |
| 7 | Authorization | Are protected operations checked against the user's role and permissions? |
| 8 | Error handling | Are exceptions handled appropriately without exposing internal implementation details? |
| 9 | Database operations | Are database updates consistent and are transactions used where necessary? |
| 10 | Data integrity | Does the code prevent invalid state changes and inconsistent records? |
| 11 | Duplicate logic | Is unnecessary code duplication avoided? |
| 12 | Configuration | Are configurable values kept outside hard-coded business logic where appropriate? |
| 13 | Testing | Are relevant tests included or updated for the changed functionality? |
| 14 | Regression impact | Could the changes affect existing features or workflows? |
| 15 | Git practices | Is the change focused, clearly committed, and associated with the relevant issue or task? |

Review outcome: Changes should be merged only after required corrections are completed and the reviewer approves the pull request. Critical security, data-integrity, or functional issues must not be ignored or deferred without an explicit decision.

## 4.4 Review Records and Follow-up

For each formal review, the team should maintain a record containing:

Review ID and review type.

Date of review.

Document, design, or code changes reviewed.

Reviewer and responsible team member.

Checklist items that passed or failed.

Identified issues and their severity or priority.

Required corrective actions and responsible persons.

Final review status: Approved, Approved with Minor Changes, or Rework Required.

All identified issues should be tracked through GitHub Issues or the relevant project documentation. Corrective actions must be reviewed before the affected work is considered complete.

> **Note:** These review checklists are quality-control activities. They do not replace the detailed test cases, test execution records, or defect reports prepared under Deliverables 5 and 6.

# 5. Risk Identification and Mitigation Plan

Risk management is an important part of the Software Quality Assurance process. The HemoLink team will identify potential risks, evaluate their likelihood and impact, and define appropriate mitigation strategies. Risks will be reviewed throughout the project lifecycle and updated when new issues arise.

## 5.1 Risk Assessment Method

Each risk will be evaluated using two factors:

Likelihood: The probability that the risk will occur.

Impact: The potential effect of the risk on project quality, schedule, security, or functionality.

The following qualitative levels will be used:

| Level | Likelihood | Impact |
| --- | --- | --- |
| Low | Unlikely to occur | Minor effect on the project |
| Medium | May occur during development | Noticeable effect requiring corrective action |
| High | Likely to occur | Serious effect on project quality, schedule, or operation |

Risks with high likelihood or high impact will receive greater attention and should be monitored regularly.

## 5.2 Identified Project Risks

| Risk ID | Identified Risk | Likelihood | Impact | Mitigation Strategy |
| --- | --- | --- | --- | --- |
| R-01 | Unauthorized access to user accounts or protected functions | Medium | High | Use secure password hashing, authentication checks, role-based authorization, and session management. |
| R-02 | Exposure of sensitive donor information | Medium | High | Reveal donor contact information only after acceptance of the specific request and explicit donor consent; restrict visibility to the requester associated with that request. Verify the rule with privacy and authorization tests. |
| R-03 | Incorrect donor eligibility or blood-group matching results | Medium | High | Verify matching and eligibility rules against approved requirements, use boundary tests, and clearly communicate that results are advisory. |
| R-04 | Invalid or inconsistent blood request status transitions | Medium | High | Validate allowed status transitions in the service layer and test both valid and invalid workflow operations. |
| R-05 | Database failure, data loss, or inconsistent records | Medium | High | Use database constraints, transactions, migration scripts, and regular database backups. |
| R-06 | Insufficient or incomplete test verification | High | High | Maintain requirement-to-test mapping and add tests for critical workflows. Evaluate adequacy using test results and evidence; do not infer coverage from the automated test count alone. |
| R-07 | Integration problems between application layers | Medium | Medium | Follow the approved layered architecture, use clear interfaces, and perform integration testing after connecting components. |
| R-08 | Performance degradation with a large number of donor records | Medium | High | Execute the defined performance test with at least 5,000 seeded donor records and record measured results. Keep the performance target open until supported by execution evidence. |
| R-09 | Team member unavailability or delayed task completion | Medium | Medium | Distribute responsibilities, document ongoing work, communicate progress, and support knowledge sharing among team members. |
| R-10 | Merge conflicts or accidental changes to stable functionality | Medium | Medium | Use feature branches, focused commits, pull requests, peer reviews, and regression testing before merging. |
| R-11 | Incorrect configuration or missing environment variables | Medium | Medium | Document setup requirements, maintain an example configuration file, and avoid committing real credentials or secrets. |
| R-12 | Incomplete documentation or missing project evidence | Medium | Medium | Maintain documentation alongside development; verify that review records, manual-test screenshots, UAT results, defect retest evidence, and final reports are present before claiming completion. |

## 5.3 Risk Mitigation and Contingency Actions

The team will apply the following actions when a risk occurs or becomes more likely:

| Risk Area | Preventive Action | Contingency Action |
| --- | --- | --- |
| Security and privacy | Review authentication, authorization, and data-disclosure controls. | Restrict affected functionality, correct the security issue, and retest access controls. |
| Matching and eligibility | Review business rules and perform boundary and negative testing. | Disable or correct the affected matching behavior until the issue is verified. |
| Database integrity | Use constraints, transactions, and controlled database migrations. | Restore from a verified backup where necessary and correct the database or application logic. |
| Testing deficiencies | Maintain a test schedule and prioritize critical workflows. | Allocate additional time for test development and execution before final submission. |
| Integration failures | Integrate changes incrementally and review pull requests. | Revert the problematic change, resolve the integration issue, and rerun relevant tests. |
| Schedule delays | Monitor task progress and distribute work clearly. | Reassign tasks and prioritize essential deliverables and core functionality. |
| Documentation gaps | Update project documents throughout development. | Conduct a documentation review and complete missing records before submission. |

## 5.4 Risk Monitoring and Responsibilities

All team members are responsible for identifying and reporting risks related to their assigned tasks. The Team Lead will coordinate risk monitoring, review the risk register, and ensure that important risks receive appropriate attention.

Risk monitoring will include:

Reviewing identified risks during team progress discussions.

Identifying new risks when requirements, design, or implementation change.

Updating likelihood and impact when project conditions change.

Assigning corrective or preventive actions to responsible team members.

Verifying whether mitigation actions have reduced the risk.

Recording unresolved risks and their possible effect on the final project.

## 5.5 Risk Review Records

The team will maintain a risk register containing the following information:

Risk ID and description.

Likelihood and impact.

Risk owner or responsible team member.

Mitigation actions.

Current status: Open, In Progress, Mitigated, or Closed.

Review date and any relevant comments.

The risk register will be reviewed throughout development and updated whenever a risk is identified, its severity changes, or a mitigation action is completed.

# 6. Testing Strategy, Responsibilities, and Schedule

Testing is an essential quality assurance activity for HemoLink. The purpose is to verify that the system meets its functional and non-functional requirements, behaves correctly under valid and invalid conditions, protects user information, and provides reliable functionality.

The team will follow a structured testing approach throughout development. Testing begins at the component level and continues through application integration, complete system workflows, and user acceptance. Integration tests that use mocked repositories do not by themselves verify real MySQL/JPA repository integration or database transaction behavior.

## 6.1 Testing Objectives

The testing activities will aim to:

Verify that implemented functionality satisfies the approved functional requirements.

Evaluate the system against the non-functional requirements defined in the SRS.

Identify defects before the final project submission.

Verify authentication, authorization, and donor information privacy.

Check the correctness of donor matching, eligibility, and blood request workflows.

Ensure that database operations maintain data consistency.

Verify that corrected defects do not introduce new problems.

Collect test results and supporting evidence for project evaluation.

## 6.2 Testing Levels and Types

The following testing levels and types will be used during the project:

| Testing Type | Purpose | Application in HemoLink |
| --- | --- | --- |
| Unit Testing | Verify individual methods and components independently. | Test services such as donor matching, eligibility calculations, request validation, and notification-related logic. |
| Integration Testing | Verify that multiple application components work correctly together. | Test controller, service, repository, and database interactions. |
| System Testing | Verify the complete application against its requirements. | Test registration, login, donor management, blood requests, donor responses, and administrative workflows. |
| User Acceptance Testing (UAT) | Evaluate whether the system meets user expectations and supports its intended workflows. | Ask selected non-team users to perform predefined tasks and provide feedback. |
| Functional Testing | Verify that system features produce the expected results. | Check donor registration, request creation, matching, response handling, and request closure. |
| Security Testing | Identify weaknesses in authentication, authorization, and information protection. | Test invalid login attempts, unauthorized access, role restrictions, and donor contact disclosure. |
| Performance Testing | Evaluate system response time under defined conditions. | Measure donor matching performance using at least 5,000 seeded donor records and the SRS performance target. |
| Usability Testing | Evaluate ease of use and clarity of system interactions. | Check navigation, forms, validation messages, and completion of predefined user tasks. |
| Compatibility Testing | Check whether the application works in supported browsers. | Test core workflows in the latest stable Google Chrome and at least one of Microsoft Edge or Mozilla Firefox. |
| Responsive Testing | Verify that the interface adapts to different screen sizes. | Check the main application pages at mobile, tablet, and desktop sizes, including a minimum width of 360 pixels. |
| Regression Testing | Verify that existing functionality still works after code changes or defect corrections. | Rerun relevant tests after changes to matching, authentication, requests, notifications, or other existing features. |

## 6.3 Test Design Techniques

The team will use the following techniques to design effective test cases:

# 1. Equivalence Partitioning

Input values will be divided into valid and invalid groups. Representative values from each group will be tested.

Examples:

Valid and invalid email addresses during registration.

Accepted and rejected blood group values.

Valid and invalid request information.

Available and unavailable donor states.

# 2. Boundary Value Analysis (BVA)

Testing will focus on values at, immediately below, and immediately above important boundaries.

Examples:

Password length at the minimum requirement of 8 characters.

Donor age and weight eligibility thresholds.

Date-based donation eligibility boundaries.

Minimum supported screen width of 360 pixels.

# 3. Positive Testing

Valid inputs and authorized operations will be used to verify that the system performs expected actions.

Examples:

Successful user registration and login.

Successful blood request submission.

Valid donor response and request workflow operations.

# 4. Negative Testing

Invalid inputs and unauthorized operations will be used to verify that the system rejects inappropriate actions safely.

Examples:

Duplicate email registration.

Incorrect login credentials.

Accessing restricted pages without authorization.

Submitting incomplete or invalid request information.

Attempting an invalid request status transition.

## 6.4 Testing Environment and Tools

The testing environment will use the project's selected technology stack.

| Area | Technology / Tool |
| --- | --- |
| Backend | Java and Spring Boot |
| Frontend | Thymeleaf, HTML, CSS, and JavaScript |
| Database | MySQL |
| Build and Dependency Management | Maven |
| Unit Testing | JUnit 5 |
| Mocking | Mockito |
| Application Integration Testing | Spring Boot Test and MockMvc |
| Version Control | Git and GitHub |
| Browser Testing | Google Chrome and Microsoft Edge or Mozilla Firefox |
| Defect Tracking | GitHub Issues |
| Test Documentation | Project test case and execution records |

Testing will use a controlled development or test database containing dummy or sample data. Real donor personal information must not be used in test datasets.

## 6.5 Testing Responsibilities

All team members will contribute to quality assurance. Responsibilities will be distributed as follows:

| Team Member | Role | Testing and Quality Responsibilities |
| --- | --- | --- |
| Talha Irfan | Team Lead | Coordinate the quality assurance process, review test coverage, monitor critical defects, verify major workflows, and oversee final quality evaluation. |
| Ghulam Mustafa | Development and Testing | Support functional testing, verify implemented features, investigate defects, and perform retesting after corrections. |
| Sumera Naz | Documentation and Testing | Maintain testing records, organize evidence, document test results and defects, and support system and user acceptance testing. |

Although responsibilities are assigned, all team members are expected to review relevant changes, report defects, and support regression testing.

## 6.6 Testing Schedule

Testing activities will be performed in the following sequence. The schedule is organized by project phase rather than fixed calendar dates so it can be adjusted according to the team's development progress.

| Phase | Testing Activity | Expected Output |
| --- | --- | --- |
| Phase 1 | Review requirements and identify testable requirements. | Requirements review findings and initial testing scope. |
| Phase 2 | Review architecture, database design, and security-related design decisions. | Design review findings and identified risks. |
| Phase 3 | Conduct code reviews during implementation and pull requests. | Code review records and corrective actions. |
| Phase 4 | Prepare test scenarios, test cases, and test data. | Test plan, test cases, and requirements traceability. |
| Phase 5 | Perform unit testing of important business logic and services. | Unit test results and defect records. |
| Phase 6 | Perform application integration tests across controllers and services. Identify tests that use mocked repositories; test real MySQL/JPA repository and transaction integration separately when available. | Integration test results, environment details, and documented limitations. |
| Phase 7 | Perform system, functional, negative, boundary, security, and responsive testing. | System testing results and supporting evidence. |
| Phase 8 | Conduct user acceptance testing with selected non-team users. | UAT results and user feedback. |
| Phase 9 | Correct identified defects and perform retesting and regression testing. | Updated defect records and retest evidence. |
| Phase 10 | Review testing outcomes and prepare quality documentation. | Final test summary and quality evaluation evidence. |

## 6.7 Defect Handling During Testing

When a defect is identified, the responsible team member will record it in GitHub Issues or the relevant defect log.

The defect handling process will follow these steps:

Identify and reproduce the defect.

Record its description, reproduction steps, severity, and priority.

Assign the defect to a responsible team member.

Investigate and implement the correction.

Retest the affected functionality.

Perform regression testing where necessary.

Update the defect status and attach supporting evidence.

A defect will be considered resolved only after the correction has been verified.

## 6.8 Testing Completion Criteria

Testing will be considered complete for the planned project scope when:

All planned test cases have been executed or have a documented reason for being blocked.

Critical functional workflows have been tested.

High-priority and critical defects have been corrected and retested, or formally documented as unresolved.

Relevant regression tests have been performed after corrections.

Non-functional requirements have been evaluated against their defined targets.

Test execution results and supporting evidence have been documented.

Known limitations and unresolved defects have been reported.

> **Note:** The testing schedule and responsibilities describe the planned quality assurance process. Actual test execution results, pass/fail counts, and defect evidence will be recorded in Deliverables 5 and 6.

# 7. Quality Assurance Monitoring, Metrics, and Reporting

Quality assurance monitoring helps the HemoLink team evaluate whether development activities are following the defined quality standards and whether the system is meeting its quality objectives.

The team will monitor review activities, testing progress, defects, and requirement coverage throughout the project. The collected information will be used to identify quality problems, prioritize corrective actions, and evaluate project readiness.

## 7.1 Quality Monitoring Activities

The following activities will be used to monitor project quality:

| Activity | Monitoring Purpose | Evidence |
| --- | --- | --- |
| Requirements review | Verify that requirements are clear, complete, consistent, and testable. | Requirements review checklist |
| Design review | Verify architecture, database design, and component responsibilities. | Design review checklist |
| Code review | Verify coding conventions, architecture compliance, and implementation quality. | Pull request reviews |
| Test monitoring | Track planned, executed, passed, and failed test cases. | Test execution records |
| Defect monitoring | Track identified defects and their correction status. | GitHub Issues and defect log |
| Regression monitoring | Verify that corrections do not negatively affect existing functionality. | Regression test results |
| Documentation review | Ensure that project documents and supporting evidence remain complete and consistent. | Documentation review records |

## 7.2 Quality Metrics

The team will use measurable indicators to evaluate software quality.

| Metric ID | Metric | Measurement Method | Quality Objective |
| --- | --- | --- | --- |
| QM-01 | Test Case Execution | Number of executed test cases compared with total planned test cases. | Execute all planned test cases or document justified exceptions. |
| QM-02 | Test Pass Rate | Passed test cases divided by executed test cases, multiplied by 100. | Target at least 95% passing test cases, with no unresolved critical defects. |
| QM-03 | Defect Density | Number of confirmed production application defects divided by a consistently defined software-size measure (for example, KLOC or module count). | Report only when a reliable size denominator and counting method are available; otherwise mark as not measured. |
| QM-04 | Defect Status Distribution | Report confirmed production application defects by current status (for example, resolved, open, or deferred/Won't Fix). | Keep application defects separate from test setup/configuration issues. Do not call a status distribution defect-removal or retesting effectiveness; require retest evidence before describing a defect as verified resolved. |
| QM-05 | Requirements-to-Test Mapping Coverage | Number of testable requirements mapped to one or more test cases divided by total testable requirements, multiplied by 100. | Ensure every testable requirement has a test-case mapping. Report execution and successful verification separately; mapping coverage alone does not mean requirements passed. |
| QM-06 | Code Review Coverage | Number of merged changes reviewed by another team member compared with total merged changes. | Review every code change before merging into the main branch. |
| QM-07 | Donor Matching Performance | Average execution time across 20 matching runs using at least 5,000 seeded donor records. | Meet the SRS target of an average execution time of no more than 2 seconds. |
| QM-08 | UAT Task Completion | Successfully completed predefined tasks divided by total attempted tasks, multiplied by 100. | At least 80% of predefined tasks completed unassisted by at least three non-team testers. |

> **Note:** These are planned monitoring metrics and targets. Actual measurements will be recorded during testing and evaluation. A target must not be reported as achieved without supporting evidence.

## 7.3 Quality Reporting

The team will maintain quality records throughout development and testing. Reports will summarize the current quality status and highlight issues requiring attention.

The quality report should include:

Summary of completed quality assurance activities.

Requirements, design, and code review findings.

Number of planned and executed test cases.

Passed, failed, and blocked test cases.

Identified defects and their severity.

Defect correction and retesting status.

Requirements and test coverage.

Performance and usability evaluation results.

Unresolved risks and known limitations.

Recommended corrective actions.

## 7.4 Quality Records and Documentation

The following records will be maintained in the project repository:

| Record | Purpose |
| --- | --- |
| Software Quality Assurance Plan | Defines quality objectives, standards, reviews, risks, and testing strategy. |
| Review Checklists | Record the results of requirements, design, and code reviews. |
| Risk Register | Track identified project risks and mitigation actions. |
| Test Plan and Test Cases | Document planned testing activities and test scenarios. |
| Test Execution Report | Record actual test results and supporting evidence. |
| Defect Log | Track defects, severity, priority, status, and correction evidence. |
| Quality Metrics Report | Present measured quality indicators and their evaluation. |

These records will be organized in the appropriate project documentation directories and updated when relevant quality activities are completed.

## 7.5 Corrective and Preventive Actions

When monitoring identifies a quality problem, the team will determine its cause and define an appropriate corrective action.

Corrective and preventive activities will include:

Identifying and documenting the quality issue.

Evaluating its impact on the system and project objectives.

Assigning responsibility for investigation and correction.

Implementing the required improvement.

Verifying the correction through review or testing.

Updating relevant quality records and project documentation.

Recurring issues will be reviewed to determine whether changes are needed in coding conventions, review procedures, testing activities, or development practices.

## 7.6 Quality Assurance Completion

The quality assurance activities will be considered complete when the planned reviews and testing activities have been performed or their exceptions documented, quality metrics have been evaluated, significant defects have been addressed or reported, and the required quality records have been prepared.

The final quality assessment will be based on actual review findings, test execution evidence, defect records, and measured results rather than assumptions about system quality.

# 8. QA Plan Review, Approval, and Maintenance

The Software Quality Assurance Plan is a controlled project document that defines the quality objectives, standards, review procedures, risk management activities, and testing strategy for HemoLink.

To ensure that the plan remains relevant throughout the project lifecycle, it will be reviewed periodically and updated whenever significant changes occur.

## 8.1 QA Plan Review

The QA Plan will be reviewed by the project team to verify that:

Quality objectives are consistent with the approved SRS.

Quality standards and coding conventions reflect the selected technology stack.

Review checklists cover the important requirements, design, and implementation activities.

Identified risks and mitigation strategies remain relevant.

Testing activities cover the required functional and non-functional requirements.

Team responsibilities and testing schedules are practical.

Quality metrics are measurable and have clearly defined objectives.

The document is consistent with the current project scope and implementation.

## 8.2 Plan Approval

The QA Plan will be reviewed and approved by the project team before it is treated as the agreed quality assurance reference for project activities.

| Role | Name | Responsibility |
| --- | --- | --- |
| Team Lead | Talha Irfan | Coordinate the review and confirm that the plan reflects the team's agreed quality approach. |
| Team Member | Ghulam Mustafa | Review the technical standards, risks, and testing responsibilities. |
| Team Member | Sumera Naz | Review the documentation, quality records, and reporting procedures. |
| Course Instructor | Dr. Khursheed Ali | Academic evaluation and feedback, where applicable. |

Approval and review status should be recorded in the document's revision history or project records.

## 8.3 Plan Maintenance and Updates

The QA Plan may be updated when:

Requirements are added, removed, or modified.

Architecture or database design changes significantly.

New project risks are identified.

Testing tools or procedures change.

Quality objectives or measurement targets are revised.

Team responsibilities change.

Review findings identify weaknesses in the existing quality process.

All updates should be reviewed by the team and documented to maintain consistency between the QA Plan and actual project activities.

## 8.4 Document Revision History

The following table will be maintained to record changes to the QA Plan.

| Version | Date | Description | Prepared / Updated By |
| --- | --- | --- | --- |
| 1.0 | Earlier version | Initial Software Quality Assurance Plan | Talha Irfan and Team |
| 2.0 | 2026-11-29 | Updated to reflect approved contact-disclosure behavior and project status through Deliverables 5–7; clarified metric definitions, integration-test limitations, and known defects. | Talha Irfan and Team |

## 8.5 Final Quality Assurance Commitment

The HemoLink team is committed to following the quality assurance activities defined in this plan throughout development, testing, and final evaluation.

The team will focus on requirement compliance, secure handling of donor information, reliable system behavior, maintainable implementation, systematic testing, and proper documentation.

The final quality of HemoLink will be evaluated using review findings, actual test results, defect records, and measured quality metrics. The team will document known limitations and unresolved issues transparently rather than claiming that all quality objectives have been achieved without supporting evidence.

---

## Current Project Alignment and Quality Status (updated 2026-11-29)

### Approved donor contact-disclosure rule

Donor contact information is disclosed only after the donor accepts the specific request and explicitly consents to sharing contact information. Only the requester associated with that request may view the disclosed contact information. Administrator approval is not required for this disclosure. The SRS, implementation, and test cases should use this same rule.

### Testing status recorded through Deliverable 6

- The recorded automated test run contains 122 tests: 122 passed, 0 failed, 0 errors, and 0 skipped.
- The automated suite includes unit/application-context, MVC/controller, and integration test classes. Some integration workflows use mocked repositories; this does not establish real MySQL/JPA repository integration or actual database transaction behavior.
- Ten manual system-testing scenarios (ST-01 to ST-10) were reported by the project team as passed. Screenshot evidence was pending at the reporting cut-off.
- Formal UAT with at least three non-team testers has not been completed.
- Performance, responsive-layout, cross-browser compatibility, and real database integration results must remain unverified unless separate execution evidence is recorded.
- The 26.101-second Maven test-suite duration is not an application response-time measurement.

### Known production application defects

| Defect | Current recorded status |
| --- | --- |
| DEF-APP-001 — Critical request timeline | Reported resolved by the team; separate retest evidence is pending. |
| DEF-APP-002 — Administrator dashboard charts | Deferred / Won't Fix. |
| DEF-APP-003 — Requester dashboard charts | Deferred / Won't Fix. |

These three production application defects must remain separate from the three corrected automated test setup/configuration issues recorded in the test execution history. Do not describe all defects as resolved or claim the application is defect-free.

### Deliverable 7 metric alignment

Deliverable 7 reports four project metrics:

1. Automated Test Pass Rate: 122/122 = 100%.
2. Requirements-to-Test Mapping Coverage: 29/29 = 100%. This is mapping coverage, not execution or successful verification coverage.
3. Reported Manual System-Scenario Pass Rate: 10/10 = 100%, user-confirmed; screenshots were pending and this is not formal UAT.
4. Recorded Application Defect Status Distribution: 1 of 3 reported as resolved and 2 of 3 deferred/Won't Fix. The timeline defect's separate retest evidence remains pending, so this is a status distribution rather than verified defect-removal effectiveness.

The eight QM entries above remain the broader SQA monitoring framework. They are not required to have the same count or names as the four metrics selected for the Deliverable 7 report.

### Risk register maintenance

The risk register should continue to be maintained with an owner, current status, review date, and mitigation progress for each risk. Do not invent or retrospectively assign owners, dates, or closure statuses. Review privacy, test-verification, performance, documentation, and known-defect risks before final project acceptance.
