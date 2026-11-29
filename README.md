<div align="center">

<br>

# 🩸 HemoLink

### Blood Donor Finder &nbsp;&amp;&nbsp; Emergency Request System

*Connecting people who need blood with voluntary donors: faster, safer, smarter.*

<br>

`☕ Java 21` &nbsp; `🍃 Spring Boot` &nbsp; `🐬 MySQL 8` &nbsp; `🌿 Thymeleaf` &nbsp; `📦 Maven`

`🧪 Software Quality Engineering` &nbsp; `🎓 Sukkur IBA University` &nbsp; `🗓 Fall 2026` &nbsp; `📄 MIT License`

<br>

**[🚀 Quick Start](#-quick-start)** &nbsp;·&nbsp;
**[✨ Features](#-key-features)** &nbsp;·&nbsp;
**[🔄 How It Works](#-how-it-works)** &nbsp;·&nbsp;
**[📁 Structure](#-project-structure)** &nbsp;·&nbsp;
**[📚 Docs](#-project-documentation)** &nbsp;·&nbsp;
**[👥 Team](#-meet-the-team)**

<br>

</div>

---

<br>

## 🩸 The Problem and Our Answer

<table>
<tr>
<td width="50%" valign="top">

### 😟 The problem

When someone urgently needs blood, families scramble through personal contacts, WhatsApp groups and social media.

<br>

▸ Valuable time is lost<br>
▸ Nobody can tell who is really available<br>
▸ Private phone numbers are posted publicly

</td>
<td width="50%" valign="top">

### 💡 The HemoLink answer

One trusted platform that connects the right people at the right time.

<br>

▸ Donors register and set their availability<br>
▸ Requests are matched by blood group and city<br>
▸ Contact details are shared **only** after donor acceptance and separate explicit consent

</td>
</tr>
</table>

> [!NOTE]
> HemoLink identifies *potential* donors. It does not replace medical professionals or the clinical procedures used to confirm donor suitability and blood compatibility.

<br>

<div align="center">

<table>
<tr>
<td align="center" width="140"><h2>3</h2><sub><b>USER TYPES</b></sub></td>
<td align="center" width="140"><h2>8</h2><sub><b>BLOOD GROUPS</b></sub></td>
<td align="center" width="140"><h2>2</h2><sub><b>URGENCY LEVELS</b></sub></td>
<td align="center" width="140"><h2>5</h2><sub><b>REQUEST STATUSES</b></sub></td>
</tr>
</table>

</div>

<br>

---

<br>

## ✨ Key Features

> Everything a donor, requester and administrator needs, in one place.

<table>
<tr>
<td width="33%" valign="top">
<h3>🔑 Accounts</h3>
Registration, login, logout and role-based access (USER and ADMIN). A registered user can act as a donor and a requester.
</td>
<td width="33%" valign="top">
<h3>🩺 Donor Profiles</h3>
Blood group, city, date of birth, weight, last donation and availability, with advisory eligibility guidance.
</td>
<td width="33%" valign="top">
<h3>🆘 Emergency Requests</h3>
Create requests with blood group, units, hospital, city, date and urgency (Normal or Critical).
</td>
</tr>
<tr>
<td width="33%" valign="top">
<h3>🎯 Smart Matching</h3>
Finds compatible, active and available donors in the same city, excluding the requester and duplicate matches.
</td>
<td width="33%" valign="top">
<h3>📍 Request Tracking</h3>
A status timeline with donor responses, fulfilled units and full request history.
</td>
<td width="33%" valign="top">
<h3>🔔 Notifications</h3>
In-app alerts for matches, responses, approvals, closures and donations.
</td>
</tr>
<tr>
<td width="33%" valign="top">
<h3>📈 Dashboards</h3>
Separate requester, donor and admin dashboards with summary statistics and trend charts. Admin and requester chart defects are known limitations.
</td>
<td width="33%" valign="top">
<h3>🛡️ Administration</h3>
Approve or reject requests, close requests, manage donors and review the disclosure log.
</td>
<td width="33%" valign="top">
<h3>🔒 Privacy First</h3>
Input validation, backend authorization and donor-controlled contact sharing.
</td>
</tr>
</table>

<br>

---

<br>

## 👤 Who Uses HemoLink

<table>
<tr>
<td width="33%" valign="top" align="center">
<h3>🩸 Donor</h3>
<i>A person willing to donate blood</i>
<br><br>
Manages profile and availability<br>
Responds to matched requests<br>
Chooses whether to share contact<br>
Reports donation outcomes
</td>
<td width="33%" valign="top" align="center">
<h3>🆘 Requester</h3>
<i>A person who needs blood</i>
<br><br>
Creates and closes requests<br>
Sees anonymous match results<br>
Views contacts after donor acceptance and explicit consent<br>
Tracks request progress
</td>
<td width="33%" valign="top" align="center">
<h3>🛡️ Administrator</h3>
<i>An authorized staff member</i>
<br><br>
Reviews and approves requests<br>
Manages donor profiles<br>
Adjusts donation guidance settings<br>
Reviews the disclosure log
</td>
</tr>
</table>

> 💡 A registered user can be both a donor and a requester. The two authorization roles are `USER` and `ADMIN`.

<br>

---

<br>

## 🔄 How It Works

> From emergency to a matched donor in a few simple steps.

```text
  Requester submits a request
              │
              ▼
          Urgency?
        ┌─────┴──────────────┐
     Critical              Normal
        │                    │
        │            Admin reviews request
        │                │          └── Rejected → End
        │             Approved
        └─────────┬──────────┘
                  ▼
        Matching starts (active, available, compatible donors)
                  │
                  ▼
        Matched donors receive in-app alerts
                  │
                  ▼
        Donor chooses a response
        ┌─────────┴───────────────────────┐
     Decline                        Proceed to accept
        │                                 │
        ▼                                 ▼
  Other donors remain             Health check and advisory
  eligible for matching            (acknowledge if Not Advised)
                                          │
                                          ▼
                                    Donor accepts
                                          │
                                 Share contact details?
                                 ┌────────┴─────────┐
                                No                 Yes
                                 │                   │
                         Contact stays hidden  Requester can view contact
                                 └─────────┬─────────┘
                                           ▼
                                       Donation outcome reported
                                                     │
                                       Required units reached?
                                         ┌───────────┴──────────┐
                                        No                     Yes
                                         │                       │
                                 Request remains active    Request fulfilled
```

> Contact details are disclosed only to the request owner while the request and donor remain active. Health guidance is advisory and does not exclude donors from matching.

### 🚦 Request status life cycle

```text
  PENDING ───────────► APPROVED ───────────► FULFILLED
     │                    │
     │                    └───────────────► CLOSED
     │
     ├──────────────────────────────────► REJECTED
     ├──────────────────────────────────► CLOSED
     └──────────────────────────────────► FULFILLED   (Critical requests only)

  REJECTED, CLOSED and FULFILLED are final: no further changes.
```

<details>
<summary><b>🩸 &nbsp;Blood-group compatibility rules used for matching (click to open)</b></summary>

<br>

| Patient needs | Compatible donor groups |
|:---:|---|
| **O-** | O- |
| **O+** | O-, O+ |
| **A-** | O-, A- |
| **A+** | O-, O+, A-, A+ |
| **B-** | O-, B- |
| **B+** | O-, O+, B-, B+ |
| **AB-** | O-, A-, B-, AB- |
| **AB+** | All groups |

These rules identify *potential* donors only. They are not a clinical cross-match. See section 7.3 of the [Software Design document](docs/Software-Design-and-GitHub/hemolink_SDS.docx).

</details>

<br>

---

<br>

## 🧰 Technology Stack

| | Layer | Technology |
|:---:|---|---|
| ⚙️ | **Backend** | Java 21, Spring Boot 4.2.0, Spring Security |
| 🎨 | **Frontend** | HTML, CSS, JavaScript, Thymeleaf, Chart.js |
| 🗄️ | **Database** | MySQL 8 |
| 🔗 | **Data access** | Spring Data JPA, Hibernate |
| 📦 | **Build** | Maven (wrapper scripts included; see Quick Start) |
| 🧪 | **Unit testing** | JUnit 5, Mockito |
| 🌐 | **Integration and web testing** | Spring Boot Test, MockMvc |
| 📮 | **API testing** | Postman (if required) |
| 🔀 | **Version control** | Git and GitHub |

<br>

---

<br>

## 🚀 Quick Start

> Get HemoLink running on your own computer using the steps below.

### 📋 Before you begin

| ☕ JDK 21 | 🐬 MySQL 8.0.16+ | 📦 Maven |
|:---:|:---:|:---:|
| Required | Required and running | Installed Maven or a complete Maven Wrapper |

<br>

### 1️⃣ &nbsp;Clone the repository

```bash
git clone https://github.com/TalhaIrfan-dev/hemolink-bdfers.git
cd hemolink-bdfers
```

### 2️⃣ &nbsp;Create the database

Run the scripts **in this order** (in MySQL Workbench, or with the `mysql` command in Bash or Command Prompt):

```bash
mysql -u root -p < database/database_schema.sql                     # fresh install only
mysql -u root -p hemolink_db < database/003_guidance_and_health_checks.sql
mysql -u root -p hemolink_db < database/004_request_review_tracking.sql
mysql -u root -p hemolink_db < database/005_donor_status_history.sql
mysql -u root -p hemolink_db < database/006_notification_type.sql
mysql -u root -p hemolink_db < database/007_query_indexes.sql         # optional, recommended
mysql -u root -p hemolink_db < database/seed_dummy_data.sql          # optional demo data
mysql -u root -p hemolink_db < database/seed_demo_activity.sql       # optional, after the line above
```

> [!IMPORTANT]
> The application uses `ddl-auto=validate`, so it will **not start** until every required script has been applied. See [`database/README.md`](database/README.md) for details.

### 3️⃣ &nbsp;Add your database password

```bash
cp src/main/resources/application-local.properties.example src/main/resources/application-local.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hemolink_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

> [!WARNING]
> `application-local.properties` is ignored by Git. Never commit real passwords.

### 4️⃣ &nbsp;Run the application

```bash
# Windows (PowerShell)
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

> [!NOTE]
> The Maven Wrapper requires `.mvn/wrapper/maven-wrapper.properties`. If that file is missing from your copy, use an installed Maven (`mvn spring-boot:run`) or restore the wrapper configuration.

Then open **http://localhost:8080** 🎉

### 5️⃣ &nbsp;Log in with a demo account

All seeded accounts use the password **`password`** (fictional data, for development only).

| Role | Email |
|---|---|
| 🛡️ Admin | `admin@hemolink.test` |
| 🆘 Requester (Sukkur) | `requester.hamza@hemolink.test` |
| 🆘 Requester (Karachi) | `requester.zainab@hemolink.test` |
| 🩸 Donors | `donor.*@hemolink.test` (see `database/seed_dummy_data.sql`) |

<details>
<summary><b>🛠️ &nbsp;Something went wrong? Troubleshooting (click to open)</b></summary>

<br>

| Problem | Fix |
|---|---|
| `Access denied for user 'root'` | The password in `application-local.properties` is wrong |
| `Schema-validation: missing table/column` | A database script was not applied; run them in the order above |
| `Unknown database 'hemolink_db'` | Run `database_schema.sql` first |
| `Communications link failure` | MySQL is not running; start your MySQL service (the service name may vary) |
| `Port 8080 was already in use` | Close the other program or change `server.port` in `application.properties` |
| Build error about the Java version | Install JDK 21 |

</details>

<br>

---

<br>

## 📁 Project Structure

```text
hemolink-bdfers/
│
├── database/
├── docs/
│   │
│   ├── Software-Requirements-Specification/
│   │   └── hemolink_SRS.docx
│   │
│   ├── Software-Design-and-GitHub/
│   │   └── hemolink_SDS.docx
│   │
│   ├── Software-Quality-Assurance-Plan/
│   │   ├── hemolinkd_SQA_Plan.docx
│   │   ├── Software_Quality_Assurance_Plan.md
│   │   ├── risk-register.md
│   │   └── review-records/
│   │       └── review-record-template.md
│   │
│   ├── Software-Quality-Metrics/
│   │   ├── hemolink_Software_Quality_Metrics_Report.docx
│   │   └── software-quality-metrics-report.md
│   │
│   └── testing/
│       │
│       ├── Test-Plan-and-Test-Cases/
│       │   ├── test-plan.md
│       │   ├── test-cases.md
│       │   └── requirements-traceability-matrix.md
│       │
│       └── Test-Execution-and-Defect-Report/
│           ├── test-execution-report.md
│           ├── defect-report.md
│           ├── non-functional-test-record.md
│           ├── uat-report.md
│           └── evidence/
│
├── src/
├── target/
├── README.md
├── pom.xml
└── LICENSE
```

<br>

---

<br>

## 📚 Project Documentation

The repository documents are organized under the `docs/` directory. The final project report (D8) is supplied separately in the submission.

### 1. Software Requirements Specification

- [HemoLink SRS](docs/Software-Requirements-Specification/hemolink_SRS.docx)

### 2. Software Design and GitHub

- [HemoLink Software Design Document](docs/Software-Design-and-GitHub/hemolink_SDS.docx)

### 3. Software Quality Assurance Plan

- [Software Quality Assurance Plan (DOCX)](docs/Software-Quality-Assurance-Plan/hemolinkd_SQA_Plan.docx)
- [Software Quality Assurance Plan (Markdown)](docs/Software-Quality-Assurance-Plan/Software_Quality_Assurance_Plan.md)
- [Risk Register](docs/Software-Quality-Assurance-Plan/risk-register.md)
- [Review Record Template](docs/Software-Quality-Assurance-Plan/review-records/review-record-template.md)

### 4. Software Quality Metrics

- [Software Quality Metrics Report (DOCX)](docs/Software-Quality-Metrics/hemolink_Software_Quality_Metrics_Report.docx)
- [Software Quality Metrics Report (Markdown)](docs/Software-Quality-Metrics/software-quality-metrics-report.md)

### 5. Testing Documentation

- [Test Plan](docs/testing/Test-Plan-and-Test-Cases/test-plan.md)
- [Test Cases](docs/testing/Test-Plan-and-Test-Cases/test-cases.md)
- [Requirements Traceability Matrix](docs/testing/Test-Plan-and-Test-Cases/requirements-traceability-matrix.md)
- [Test Execution Report](docs/testing/Test-Execution-and-Defect-Report/test-execution-report.md)
- [Defect Report](docs/testing/Test-Execution-and-Defect-Report/defect-report.md)
- [Non-Functional Test Record](docs/testing/Test-Execution-and-Defect-Report/non-functional-test-record.md)
- [UAT Report](docs/testing/Test-Execution-and-Defect-Report/uat-report.md)

<br>

---

<br>

## 🧪 Software Quality Engineering

> Quality is built into every phase of the life cycle, not added at the end.

| Phase | What we do |
|:---:|---|
| 📝 **Requirements** | Requirements analysis, SRS and a requirements traceability matrix |
| 🏗️ **Design** | Architecture and design reviews |
| 💻 **Coding** | Coding standards and code reviews |
| 🔀 **Collaboration** | Feature branches, pull requests and GitHub Issues |
| 🧪 **Testing** | Test planning and test-case design; unit, application-context, controller/MVC, component integration and manual system testing |
| 🐞 **Defects** | Identification, classification, tracking and retesting |
| 📊 **Metrics** | Quality measurement using actual project data |

<br>

---

<br>

## 🗺️ Project Scope

<table>
<tr>
<td width="50%" valign="top">

### ✅ In scope

▸ User registration, authentication and role-based authorization<br>
▸ Donor profile and availability management<br>
▸ Emergency blood request creation and management<br>
▸ Rule-based donor matching and search<br>
▸ Request-status tracking and donor responses<br>
▸ Administrative review and donor profile management<br>
▸ Input validation, error handling and data integrity<br>
▸ Controlled disclosure of donor contact information

</td>
<td width="50%" valign="top">

### ❌ Out of scope

▸ Online payments<br>
▸ Real-time chat and video calling<br>
▸ Email, SMS and push notifications<br>
▸ GPS tracking, live maps and routing<br>
▸ External hospital and blood-bank integration<br>
▸ Native mobile applications<br>
▸ Medical advice and automated clinical decisions<br>
▸ AI-based donor recommendations

</td>
</tr>
</table>

> 🔐 Only **dummy or sample personal data** is used during development and testing.

<br>

---

<br>

## 📌 Project Status

**Current phase:** Final academic submission

```text
Accounts, roles and security             ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Donor profiles and availability          ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Blood requests and tracking              ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Matching and consent-based sharing       ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Admin review and donor management        ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Notifications                            ▰▰▰▰▰▰▰▰▰▰   ✅ Done
Dashboards                               ▰▰▰▰▰▰▰▰▰▰   ⚠️ Known chart defects
Automated test suite                     ▰▰▰▰▰▰▰▰▰▰   ✅ 122/122 passed
Test execution, defects and metrics      ▰▰▰▰▰▰▰▰▰▰   ✅ Done within submitted scope
```

| Quality metric | Recorded result |
|---|---:|
| Automated test pass rate | 122/122 (100%) |
| Requirements-to-test mapping | 29/29 (100%) |
| Manual system scenarios | 10 team-reported non-chart workflows passed; ST-10 is partial when charts are included |
| Application defects | 1 reported resolved; 2 deferred / Won't Fix |

> [!NOTE]
> The final automated run on 29 November 2026 covered 24 classes (60 unit tests, 1 application-context test, 47 controller/MVC tests and 14 integration tests), with zero failures, errors or skipped tests. See the [Test Execution Report](docs/testing/Test-Execution-and-Defect-Report/test-execution-report.md) and [Defect Report](docs/testing/Test-Execution-and-Defect-Report/defect-report.md).

> [!IMPORTANT]
> The project is complete within the submitted academic scope. Formal UAT, performance, responsive and cross-browser verification, comprehensive security checks and real MySQL/JPA integration testing were not fully performed due to time constraints. The integration tests cover selected component workflows, not full database integration. Requirements mapping does not mean every requirement passed. The administrator and requester dashboard chart defects are deferred; the Critical request timeline defect is reported resolved, with separate retest evidence not confirmed.

<br>

---

<br>

## 👥 Meet the Team

<table>
<tr>
<td width="33%" align="center">
<h1>👑</h1>
<b>Talha Irfan</b><br>
<sub>Team Lead</sub>
</td>
<td width="33%" align="center">
<h1>🧑‍💻</h1>
<b>Ghulam Mustafa</b><br>
<sub>Team Member</sub>
</td>
<td width="33%" align="center">
<h1>🧑‍💻</h1>
<b>Sumera Naz</b><br>
<sub>Team Member</sub>
</td>
</tr>
</table>

<div align="center">

<sub>All members take part in requirements analysis, design, implementation, testing, documentation and quality reviews.</sub>

</div>

<br>

---

<br>

## 🤝 How We Collaborate

| | Practice |
|:---:|---|
| 🌿 | Create a **feature branch** for every change |
| 💬 | Write **meaningful commit messages**, for example `feat: add donor filter` or `fix: correct request count` |
| 🔍 | Open a **pull request** and ask a teammate to review it |
| 🐞 | Track tasks and defects in **GitHub Issues** using the issue templates |

These are the collaboration practices defined in the project’s quality assurance plan.

<br>

---

<br>

## 📦 Course Deliverables

| # | Deliverable |
|:---:|---|
| 1 | Project Proposal |
| 2 | Software Requirements Specification (SRS) |
| 3 | Software Design and GitHub Repository |
| 4 | Software Quality Assurance Plan |
| 5 | Test Plan and Test Cases |
| 6 | Test Execution and Defect Report |
| 7 | Software Quality Metrics Report |
| 8 | Final Software Product and Report |
| 9 | Final Demonstration and Viva |

<br>

---

<br>

## 📜 License

Released under the **MIT License**. See the [LICENSE](LICENSE) file for details.

<br>

---

<br>

<div align="center">

### 🩸 *Every donation can save a life.*

<br>

**Developed as part of the Software Quality Engineering course**

Department of Computer Science · Sukkur Institute of Business Administration University · Fall 2026

<br>

</div>