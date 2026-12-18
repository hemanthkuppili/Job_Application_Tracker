<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="java.util.List" %>
<%@ page import="com.demo.model.JobApplication" %>

<%
    List<JobApplication> applications =
        (List<JobApplication>) request.getAttribute("applications");
    String role = (String) session.getAttribute("role");
    boolean isAdmin = "ADMIN".equalsIgnoreCase(role);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Applications</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2><%= isAdmin ? "All Job Applications" : "My Job Applications" %></h2>

        <p>
            <a href="${pageContext.request.contextPath}/applications?action=new">
                Add New Application
            </a>
            |
            <a href="${pageContext.request.contextPath}/dashboard">
                Dashboard
            </a>
        </p>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Company</th>
                    <th>Job Title</th>
                    <th>Job Type</th>
                    <th>Status</th>
                    <th>Remarks</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>

                <% if (applications != null && !applications.isEmpty()) {
                    for (JobApplication app : applications) {
                        String company = app.getCompany() != null ? app.getCompany() : "";
                        String jobTitle = app.getJobTitle() != null ? app.getJobTitle() : "";
                        String jobType = app.getJobType() != null ? app.getJobType() : "";
                        String status = app.getStatus() != null ? app.getStatus() : "APPLIED";
                        String remarks = app.getRemarks() != null ? app.getRemarks() : "";
                %>

                    <tr>
                        <td><%= app.getId() %></td>
                        <td><c:out value="<%= company %>" /></td>
                        <td><c:out value="<%= jobTitle %>" /></td>
                        <td><c:out value="<%= jobType %>" /></td>
                        <td><c:out value="<%= status %>" /></td>
                        <td><c:out value="<%= remarks %>" /></td>

                        <td>
                            <form action="${pageContext.request.contextPath}/applications"
                                  method="get" style="display:inline;">
                                <input type="hidden" name="action" value="edit">
                                <input type="hidden" name="id" value="<%= app.getId() %>">
                                <button type="submit">Edit</button>
                            </form>

                            <form action="${pageContext.request.contextPath}/applications"
                                  method="post" style="display:inline;"
                                  onsubmit="return confirm('Are you sure you want to delete this application?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="<%= app.getId() %>">
                                <button type="submit">Delete</button>
                            </form>

                            <% if (isAdmin) { %>
                                <form action="${pageContext.request.contextPath}/applications"
                                      method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="status">
                                    <input type="hidden" name="id" value="<%= app.getId() %>">
                                    <select name="status">
                                        <option value="APPLIED" <%= "APPLIED".equals(status) ? "selected" : "" %>>APPLIED</option>
                                        <option value="INTERVIEW" <%= "INTERVIEW".equals(status) ? "selected" : "" %>>INTERVIEW</option>
                                        <option value="SELECTED" <%= "SELECTED".equals(status) ? "selected" : "" %>>SELECTED</option>
                                        <option value="REJECTED" <%= "REJECTED".equals(status) ? "selected" : "" %>>REJECTED</option>
                                    </select>
                                    <input type="text" name="remarks"
                                           value="<c:out value='<%= remarks %>' />"
                                           placeholder="Remarks">
                                    <button type="submit">Update Status</button>
                                </form>
                            <% } %>
                        </td>
                    </tr>

                <%  }
                   } else { %>

                    <tr>
                        <td colspan="7">No job applications found.</td>
                    </tr>

                <% } %>

            </tbody>
        </table>

        <p>
            <a href="${pageContext.request.contextPath}/logout">
                Logout
            </a>
        </p>

    </div>

</body>
</html>