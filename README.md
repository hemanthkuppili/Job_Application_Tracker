# Job Application Tracker

A Java Full Stack web application that helps job seekers manage their job applications, companies, interviews, and follow-up reminders in one centralized platform.

## Project Overview

The Job Application Tracker is developed to simplify the job search process. Users can maintain their job application records, monitor application progress, schedule interviews, and manage reminders.

The application provides two roles:

- **Job Seeker:** Manages personal job applications, companies, interviews, reminders, and reports.
- **Admin:** Manages registered users and monitors overall application activity.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| JDBC | Database connectivity |
| Servlets | Request processing |
| JSP | Dynamic web pages |
| HTML5 | Page structure |
| CSS3 | Page styling |
| Bootstrap | Responsive design |
| JavaScript | Frontend interactions |
| MySQL 8 | Database management |
| Apache Tomcat 9 | Application server |
| BCrypt | Password hashing |
| Eclipse IDE | Development environment |

## Application Architecture

This project follows **MVC Architecture with DAO and Service layers**.

```text
             USER / BROWSER
                    |
                    v
               JSP (VIEW)
                    |
                    v
          SERVLET (CONTROLLER)
                    |
                    v
              SERVICE LAYER
                    |
                    v
              DAO INTERFACE
                    |
                    v
           DAO IMPLEMENTATION
                    |
                    v
             DB CONNECTION
                    |
                    v
              MYSQL DATABASE
```

### Layer Responsibilities

| Layer | Responsibility |
|---|---|
| Model | Holds application data using Java objects |
| View | Displays information using JSP |
| Controller | Receives HTTP requests and controls navigation |
| Service | Handles business logic and validation |
| DAO | Defines database operation methods |
| DAO Implementation | Executes SQL queries and processes results |
| Utility | Provides reusable helper methods |
| Filter | Handles authentication and authorization |
| Exceptions | Handles application-specific errors |
| Bootstrap | Initializes application resources at startup |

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

## Main Modules

### 1. User Management
- User registration.
- User login and logout.
- Password hashing using BCrypt.
- User profile management.
- Session management.

### 2. Job Application Management
- Add job applications.
- View all personal applications.
- Update application details.
- Delete application records.
- Track application status.
- Maintain application status history.

### 3. Company Management
- Add company details.
- View company information.
- Update company information.
- Associate companies with job applications.

### 4. Interview Management
- Schedule interviews.
- Maintain interview date and time.
- Store interview type and location.
- Track interview status.

### 5. Reminder Management
- Create reminders.
- Set reminder dates.
- Add reminder descriptions.
- Update reminder status.
- Manage job application follow-ups.

### 6. Dashboard and Reports
- Display application statistics.
- Track different application statuses.
- View upcoming interviews.
- Monitor pending reminders.
- Generate application reports.

### 7. Admin Management
- Access the admin dashboard.
- View registered users.
- Activate or deactivate user accounts.
- Monitor overall application activity.

## Internal Application Workflow

### Login Process

1. User enters email and password on the login page.
2. Browser sends an HTTP POST request to LoginServlet.
3. LoginServlet passes the credentials to UserService.
4. UserService validates the input.
5. UserDAO retrieves the user record using the email.
6. UserDaoImp executes the SQL query using PreparedStatement.
7. The database returns the user record.
8. DAO maps the ResultSet into a User object.
9. UserService verifies the password using BCrypt.
10. LoginServlet creates an HTTP session.
11. User is redirected to the appropriate dashboard.

### Job Application Process

1. User opens the job application page.
2. JobApplicationServlet receives the request.
3. Controller identifies the logged-in user.
4. JobApplicationService validates the application data.
5. JobApplicationDAO receives the database operation request.
6. JobApplicationDaoImp executes the SQL query.
7. MySQL stores or retrieves the application data.
8. DAO maps database records into model objects.
9. Controller forwards the results to the JSP.
10. JSP displays the application information.

## Database Design

**Database Name:** `job_application_tracker`

The application uses six main tables:

| Table | Purpose |
|---|---|
| users | Stores user and admin information |
| companies | Stores company details |
| job_applications | Stores job application information |
| application_status_history | Stores application status changes |
| interviews | Stores interview details |
| reminders | Stores reminder information |

### Database Relationships

- One user can have multiple job applications.
- One company can have multiple job applications.
- One job application can have multiple status history records.
- One job application can have multiple interviews.
- One user can have multiple reminders.
- One reminder can optionally belong to a job application.

## Security and Validation

- BCrypt password hashing.
- PreparedStatement to execute parameterized SQL queries.
- Session-based user authentication.
- Role-based authorization.
- Input validation through ValidationUtil.
- Custom exceptions for application-specific errors.
- User-specific application data access.

## Installation and Setup

### Prerequisites

- Java JDK 17
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 9
- MySQL Server 8
- MySQL Workbench

### Step 1: Clone the Repository

```bash
git clone https://github.com/hemanthkuppili/Job_Application_Tracker.git
```

### Step 2: Import into Eclipse

1. Open Eclipse.
2. Select File → Import.
3. Select Existing Projects into Workspace.
4. Browse to the project folder.
5. Select the project and click Finish.

### Step 3: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE job_application_tracker;
```

Create the six tables using the project's database schema.

### Step 4: Configure Database Connection

Open `DBConnection.java` and configure your MySQL connection:

```java
private static final String url =
    "jdbc:mysql://localhost:3306/job_application_tracker";

private static final String user = "root";

private static final String pwd = "";
```

Update the username and password if your MySQL configuration is different.

### Step 5: Add Required Libraries

Place the required JAR files inside:

```text
src/main/webapp/WEB-INF/lib/
```

Required libraries:

- MySQL Connector/J
- JSTL 1.2
- jBCrypt 0.4

Tomcat 9 provides the Servlet API.

### Step 6: Run the Application

1. Configure Tomcat 9 in Eclipse.
2. Add Job Application Tracker to the server.
3. Start the Tomcat server.
4. Open the application in your browser.

```text
http://localhost:8080/Job_Application_Tracker/
```

## Learning Outcomes

Through this project, I am gaining practical experience in:

- Java and Object-Oriented Programming.
- JDBC database connectivity.
- Servlet and JSP development.
- MVC architecture.
- DAO and Service layer architecture.
- SQL queries and relational database design.
- Exception handling.
- Authentication and authorization.
- Session management.
- Full Stack Java web application development.

## Author

**Kuppili Hemanth**

GitHub: https://github.com/hemanthkuppili

LinkedIn: https://linkedin.com/in/kuppili-hemanth

---

**Project Name:** Job Application Tracker

**Project Type:** Java Full Stack Web Application

**Development Environment:** Eclipse IDE

**Project Status:** Development in Progress
