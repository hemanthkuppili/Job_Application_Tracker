# Job Application Tracker

A Java Full Stack web application designed to help job seekers manage and track their job applications, company details, interviews, and reminders in one place.

## Project Overview

The Job Application Tracker helps users organize their job search process. Users can register, log in, add job applications, track application statuses, manage interview schedules, and set reminders.

The application also provides an Admin role to manage users and monitor overall application activity.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| JDBC | Database connectivity |
| Servlets | Request handling |
| JSP | Dynamic web pages |
| HTML5 | Web page structure |
| CSS3 | Styling |
| Bootstrap | Responsive UI |
| JavaScript | Frontend interactions |
| MySQL 8 | Database |
| Apache Tomcat 9 | Web server |
| Eclipse IDE | Development environment |
| BCrypt | Password hashing |

## Architecture

The project follows the **MVC architecture with DAO and Service layers**.

```text
JSP (View)
    |
    v
Servlet (Controller)
    |
    v
Service Layer
    |
    v
DAO Interface
    |
    v
DAO Implementation
    |
    v
DBConnection (JDBC)
    |
    v
MySQL Database
```

### Architecture Components

- **Model:** Represents application data using Java classes.
- **View:** Displays the user interface using JSP, HTML and CSS.
- **Controller:** Handles HTTP requests using Servlets.
- **Service:** Contains business logic and validation.
- **DAO:** Performs database operations.
- **Utility:** Provides reusable helper classes such as database connection, password hashing and input validation.
- **Exceptions:** Contains custom exception classes for handling application-specific errors.
- **Filter:** Handles authentication and authorization.
- **Bootstrap:** Performs application startup initialization.

## Project Structure

```text
Job_Application_Tracker/
│
├── .classpath
├── .project
├── .settings/
├── build/
│
└── src/
    └── main/
        ├── java/
        │   └── com/codegnan/
        │       │
        │       ├── DAO/
        │       │   ├── UserDAO.java
        │       │   ├── UserDaoImp.java
        │       │   ├── CompanyDAO.java
        │       │   ├── CompanyDaoImp.java
        │       │   ├── JobApplicationDAO.java
        │       │   ├── JobApplicationDaoImp.java
        │       │   ├── InterviewDAO.java
        │       │   ├── InterviewDaoImp.java
        │       │   ├── ReminderDAO.java
        │       │   ├── ReminderDaoImp.java
        │       │   ├── ReportDAO.java
        │       │   └── ReportDaoImp.java
        │       │
        │       ├── filter/
        │       │   ├── AuthenticationFilter.java
        │       │   └── AuthorizationFilter.java
        │       │
        │       ├── bootstrap/
        │       │   └── AdminBootstrap.java
        │       │
        │       ├── controller/
        │       │   ├── LoginServlet.java
        │       │   ├── RegisterServlet.java
        │       │   ├── LogoutServlet.java
        │       │   ├── DashboardServlet.java
        │       │   ├── CompanyServlet.java
        │       │   ├── JobApplicationServlet.java
        │       │   ├── InterviewServlet.java
        │       │   ├── ReminderServlet.java
        │       │   ├── ProfileServlet.java
        │       │   ├── ReportServlet.java
        │       │   └── AdminServlet.java
        │       │
        │       ├── exceptions/
        │       │   ├── DuplicateEmailException.java
        │       │   ├── InvalidCredentialException.java
        │       │   ├── JobApplicationException.java
        │       │   ├── JobApplicationNotFoundException.java
        │       │   └── UserNotFoundException.java
        │       │
        │       ├── model/
        │       │   ├── User.java
        │       │   ├── Company.java
        │       │   ├── JobApplication.java
        │       │   ├── ApplicationStatusHistory.java
        │       │   ├── Interview.java
        │       │   └── Reminder.java
        │       │
        │       ├── service/
        │       │   ├── UserService.java
        │       │   ├── UserServiceImpl.java
        │       │   ├── CompanyService.java
        │       │   ├── CompanyServiceImpl.java
        │       │   ├── JobApplicationService.java
        │       │   ├── JobApplicationServiceImpl.java
        │       │   ├── InterviewService.java
        │       │   ├── InterviewServiceImpl.java
        │       │   ├── ReminderService.java
        │       │   └── ReminderServiceImpl.java
        │       │
        │       └── utility/
        │           ├── DBConnection.java
        │           ├── PasswordUtil.java
        │           └── ValidationUtil.java
        │
        └── webapp/
            ├── META-INF/
            ├── index.jsp
            ├── login.jsp
            ├── register.jsp
            ├── css/
            │   └── style.css
            ├── js/
            │   └── app.js
            ├── images/
            │
            └── WEB-INF/
                ├── lib/
                ├── views/
                │   ├── dashboard.jsp
                │   ├── admin-dashboard.jsp
                │   ├── profile.jsp
                │   ├── error.jsp
                │   ├── applications/
                │   ├── companies/
                │   ├── interviews/
                │   ├── reminders/
                │   └── reports/
                │
                └── web.xml
```

## Main Features

### 1. User Management
- User registration.
- Secure login and logout.
- Password hashing.
- Profile management.
- Session management.

### 2. Job Application Management
- Add new job applications.
- View application details.
- Update application information.
- Delete applications.
- Track application status.

### 3. Company Management
- Add company details.
- View company information.
- Update company details.
- Manage associated job applications.

### 4. Interview Management
- Schedule interviews.
- Store interview date and time.
- Maintain interview details.
- Track interview status.

### 5. Reminder Management
- Create reminders.
- Set reminder dates.
- Update reminder status.
- Track follow-up activities.

### 6. Dashboard and Reports
- View total job applications.
- Track application statuses.
- View upcoming interviews.
- Monitor pending reminders.
- Generate application reports.

### 7. Admin Management
- Admin login.
- View registered users.
- Manage user accounts.
- Monitor overall application activity.

## Database Design

**Database Name:** `job_application_tracker`

The project uses six main MySQL tables:

| Table | Description |
|---|---|
| users | Stores user and admin details |
| companies | Stores company information |
| job_applications | Stores job application records |
| application_status_history | Tracks application status changes |
| interviews | Stores interview schedules |
| reminders | Stores user reminders |

### Database Relationships

- One user can have multiple job applications.
- One company can have multiple job applications.
- One job application can have multiple status history records.
- One job application can have multiple interviews.
- One user can create multiple reminders.
- A reminder can optionally be linked to a job application.

## User Roles

### Job Seeker
- Register and log in.
- Manage personal job applications.
- Manage company details.
- Schedule interviews.
- Create reminders.
- View personal reports.

### Admin
- Access the admin dashboard.
- Manage user accounts.
- Monitor application activity.
- View overall reports.

## Installation and Setup

### Prerequisites

Install the following software:

1. Java JDK 17.
2. Eclipse IDE for Enterprise Java and Web Developers.
3. Apache Tomcat 9.
4. MySQL Server 8.
5. MySQL Workbench.

### Step 1: Clone the Repository

```bash
git clone https://github.com/your-username/Job_Application_Tracker.git
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Choose Existing Projects into Workspace.
4. Select the downloaded project folder.
5. Click Finish.

### Step 3: Configure MySQL

Create the database:

```sql
CREATE DATABASE job_application_tracker;
```

Create the six database tables using the project's database schema.

### Step 4: Configure Database Connection

Update the connection details in `DBConnection.java` according to your MySQL configuration.

### Step 5: Add Required JAR Files

Place the required libraries inside:

```text
src/main/webapp/WEB-INF/lib/
```

Required libraries:

- MySQL Connector/J
- JSTL
- jBCrypt

Tomcat 9 provides the Servlet API, so a duplicate Servlet API JAR is not required.

### Step 6: Run the Project

1. Configure Apache Tomcat 9 in Eclipse.
2. Add the project to the Tomcat server.
3. Start the server.
4. Open the application in your browser.

```text
http://localhost:8080/Job_Application_Tracker/
```

## Security Features

- BCrypt password hashing.
- PreparedStatement for database queries.
- Session-based authentication.
- Role-based authorization.
- Input validation.
- Custom exception handling.
- User-specific data access.

## Learning Outcomes

Through this project, I am developing practical knowledge of:

- Core Java and Object-Oriented Programming.
- JDBC and MySQL database connectivity.
- Servlet and JSP development.
- MVC architecture.
- DAO and Service design patterns.
- Exception handling.
- Authentication and authorization.
- Full Stack Java web application development.

## Author

**Kuppili Hemanth**

- GitHub: [github.com/hemanthkuppili](https://github.com/hemanthkuppili)
- LinkedIn: [linkedin.com/in/kuppili-hemanth](https://linkedin.com/in/kuppili-hemanth)

---

**Project:** Job Application Tracker  
**Category:** Java Full Stack Web Application  
**Status:** Development in Progress
