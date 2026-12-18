# Job Application Tracker

## Project Overview

The **Job Application Tracker** is a Java-based web application designed to help users manage and track their job applications in one place. Users can register, log in, add job applications, update application details, monitor application statuses, and manage their job search progress.

The application provides a simple and organized interface with separate user authentication and database management functionality.

## Features

### User Features
- User registration and login.
- Secure session-based authentication.
- Add new job applications.
- View all personal job applications.
- Update job application details.
- Delete job applications.
- Track application status.
- Add remarks and interview updates.
- Logout functionality.

### Admin Features
- Initial admin account creation using AdminBootstrap.
- Admin role management.
- Role-based access structure.

### Application Status
Each job application can have one of the following statuses:

- APPLIED
- INTERVIEW
- SELECTED
- REJECTED

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend development |
| JSP | Dynamic web pages |
| Servlets | Request handling and controllers |
| JDBC | Database connectivity |
| MySQL | Database management |
| HTML5 | Web page structure |
| CSS3 | Styling and responsive design |
| JSTL | JSP page functionality |
| Apache Tomcat 9 | Web application server |
| Eclipse IDE | Development environment |

## Project Architecture

The project follows a layered architecture to separate responsibilities and improve maintainability.

```text
JSP Pages
    |
    v
Controller (Servlets)
    |
    v
Service Layer
    |
    v
DAO Layer
    |
    v
MySQL Database
```

## Project Structure

```text
Job_Application_Tracker/
│
├── database.sql
│
├── src/main/java/com/demo/
│   │
│   ├── util/
│   │   └── DBConnection.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   └── JobApplication.java
│   │
│   ├── exceptions/
│   │   ├── JobApplicationException.java
│   │   ├── JobApplicationNotFoundException.java
│   │   ├── DuplicateJobApplicationException.java
│   │   ├── DuplicateEmailException.java
│   │   └── InvalidCredentialsException.java
│   │
│   ├── DAO/
│   │   ├── UserDao.java
│   │   ├── UserDaoImpl.java
│   │   ├── JobApplicationDao.java
│   │   └── JobApplicationDaoImpl.java
│   │
│   ├── service/
│   │   ├── UserService.java
│   │   ├── UserServiceImpl.java
│   │   ├── JobApplicationService.java
│   │   └── JobApplicationServiceImpl.java
│   │
│   ├── controller/
│   │   ├── RegisterServlet.java
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── DashboardServlet.java
│   │   └── JobApplicationServlet.java
│   │
│   ├── filter/
│   │   └── AuthenticationFilter.java
│   │
│   └── bootstrap/
│       └── AdminBootstrap.java
│
└── src/main/webapp/
    ├── index.jsp
    ├── login.jsp
    ├── register.jsp
    ├── css/
    │   └── style.css
    └── WEB-INF/
        ├── web.xml
        ├── lib/
        └── views/
            ├── dashboard.jsp
            ├── application-list.jsp
            ├── application-form.jsp
            ├── user-applications.jsp
            └── error.jsp
```

## Database Design

Database name: `job_tracker_db`

### 1. Users Table

Stores user account information.

| Column | Description |
|---|---|
| id | Unique user ID |
| fullname | User's full name |
| email | Unique email address |
| password | User password hash |
| contact | Contact number |
| role | ADMIN or USER |

### 2. Job Applications Table

Stores job application details.

| Column | Description |
|---|---|
| id | Unique application ID |
| user_id | Reference to the user |
| company | Company name |
| job_title | Job position |
| job_type | Employment type |
| description | Job description |
| status | Current application status |
| remarks | Additional notes |
| created_at | Application creation date |

Each job application is associated with a user through the `user_id` foreign key.

## Installation and Setup

### Prerequisites

Install the following software:

1. Java JDK.
2. Eclipse IDE for Enterprise Java and Web Developers.
3. Apache Tomcat 9.
4. MySQL Server.
5. MySQL Connector/J.
6. JSTL library.

### Step 1: Clone the Repository

```bash
git clone https://github.com/your-username/Job_Application_Tracker.git
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Select Existing Projects into Workspace.
4. Choose the project folder.
5. Click Finish.

### Step 3: Configure MySQL Database

1. Open MySQL Workbench.
2. Open the `database.sql` file.
3. Execute the SQL script.
4. Verify that `job_tracker_db` is created.

### Step 4: Configure Database Connection

Update the database credentials in `DBConnection.java`.

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/job_tracker_db";

private static final String USER = "root";

private static final String PASSWORD = "your_mysql_password";
```

Replace the password with your actual MySQL password.

### Step 5: Configure Dependencies

Add the following libraries to the project:

- MySQL Connector/J
- JSTL 1.2

Ensure they are available to the deployed web application.

### Step 6: Configure Apache Tomcat

1. Add Apache Tomcat 9 in Eclipse.
2. Right-click the project.
3. Select Run As → Run on Server.
4. Choose Apache Tomcat 9.
5. Start the application.

### Step 7: Create Admin Account

Run `AdminBootstrap.java` as a Java Application to create the initial administrator account.

Use the configured admin credentials to log in.

**Note:** The bootstrap password must be hashed using the same password-hashing method used by the application before running it.

## Application URL

```text
http://localhost:8080/Job_Application_Tracker/
```

## Future Enhancements

- Dashboard analytics and application statistics.
- Search and filter job applications.
- Interview scheduling and reminders.
- Resume upload functionality.
- Email notifications.
- Export job application reports.
- Advanced admin dashboard.
- Pagination for application records.

## Learning Outcomes

This project demonstrates practical implementation of:

- Java OOP concepts.
- MVC architecture.
- JSP and Servlet integration.
- JDBC database connectivity.
- CRUD operations.
- Session management.
- Authentication and authorization.
- Exception handling.
- MySQL relational database design.

## Author

**Kuppili Hemanth**

GitHub: https://github.com/hemanthkuppili

LinkedIn: https://linkedin.com/in/kuppili-hemanth

---

**Project:** Job Application Tracker  
**Category:** Java Full Stack Web Application  
**Backend:** Java, JSP, Servlets, JDBC  
**Database:** MySQL
