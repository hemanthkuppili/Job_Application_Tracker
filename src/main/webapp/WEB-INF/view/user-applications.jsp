<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.demo.model.JobApplication" %>

<%
    List<JobApplication> applications =
        (List<JobApplication>) request.getAttribute("applications");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Applications</title>

    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2>My Applications</h2>

        <table>
            <thead>
                <tr>
                    <th>Company</th>
                    <th>Job Title</th>
                    <th>Job Type</th>
                    <th>Status</th>
                    <th>Applied Date</th>
                </tr>
            </thead>

            <tbody>

                <% if (applications != null && !applications.isEmpty()) {
                    for (JobApplication app : applications) { %>

                    <tr>
                        <td><%= app.getCompany() %></td>
                        <td><%= app.getJobTitle() %></td>
                        <td><%= app.getJobType() %></td>
                        <td><%= app.getStatus() %></td>
                        <td><%= app.getCreatedAt() %></td>
                    </tr>

                <%  }
                   } else { %>

                    <tr>
                        <td colspan="5">No applications found.</td>
                    </tr>

                <% } %>

            </tbody>
        </table>

        <br>

        <a href="${pageContext.request.contextPath}/applications">
            Manage Applications
        </a>

        <a href="${pageContext.request.contextPath}/logout">
            Logout
        </a>

    </div>

</body>
</html>