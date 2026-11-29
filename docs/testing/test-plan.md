# HemoLink – Test Plan

## 1. Introduction

This document describes the basic testing plan for **HemoLink (Blood Donor Finder and Emergency Request System)**. The purpose is to check that the system works according to the requirements in the Software Requirements Specification (SRS).

## 2. Testing Objectives

- Check that the main system features work correctly.
- Find errors before the final project demonstration.
- Verify that users can access only the functions and information allowed for their roles.
- Check that donor information and contact details remain private.
- Confirm that the system handles invalid input correctly.

## 3. Scope of Testing

The following features will be tested:

- User registration, login, and role-based access.
- Donor profile and availability management.
- Donor eligibility guidance.
- Blood request submission and validation.
- Donor matching and request urgency workflows.
- Donor accept/decline responses and contact sharing.
- Donation outcome reporting and request fulfillment.
- Notifications and user dashboards.
- Administrator request and donor management.
- Account settings and data privacy.

## 4. Testing Types

| Testing Type | Purpose |
|---|---|
| Unit Testing | Test individual methods or components, such as validation and matching logic. |
| Integration Testing | Check that connected parts, such as controllers, services, repositories, and the database, work together. |
| System Testing | Test the complete application against the SRS requirements. |
| User Acceptance Testing (UAT) | Check the main workflows from the perspective of regular users and administrators. |

## 5. Test Design Techniques

The following techniques will be used where suitable:

- **Positive Testing:** Check that valid input is accepted and the expected operation succeeds.
- **Negative Testing:** Check that invalid input or unauthorized actions are rejected.
- **Boundary Value Analysis (BVA):** Test values at and around limits, such as minimum and maximum allowed values.
- **Equivalence Partitioning (EP):** Divide input values into valid and invalid groups and test representative values from each group.

## 6. Test Environment

Testing will be performed on the HemoLink web application using the project technology stack:

- Backend: Java Spring Boot
- Frontend: Thymeleaf, HTML, CSS, and JavaScript
- Database: MySQL
- Access: A supported web browser on a computer

The actual browser, machine details, database configuration, and test data used will be recorded during test execution.

## 7. Test Data

Test data will include:

- Regular user and administrator accounts.
- Donor profiles with different blood groups, cities, and availability statuses.
- Valid and invalid blood requests.
- Critical and Normal requests.
- Donor accept and decline responses.
- Valid and invalid donation outcome reports.
- Notifications and account-setting data.

Only sample project data will be used for testing.

## 8. Test Responsibilities

The project team will prepare test cases, execute tests, record actual results, and report defects. Team members will review the results and retest features after corrections.

## 9. Entry and Exit Conditions

**Testing can start when:**
- The feature being tested has been implemented.
- The application and required database are available.
- Suitable test data has been prepared.

**Testing can be considered complete when:**
- All planned test cases have been executed.
- Actual results and execution status have been recorded.
- Failed test cases and known issues have been documented.
- Corrected defects have been retested where possible.

## 10. Test Records

Detailed test cases will be maintained in `test-cases.md`. Requirement coverage will be recorded in `requirements-traceability-matrix.md`. Actual results and pass/fail status will be filled in after tests are executed.

---

**Note:** This is the test plan for the HemoLink semester project. Test results will be based on actual execution and will not be assumed in advance.
