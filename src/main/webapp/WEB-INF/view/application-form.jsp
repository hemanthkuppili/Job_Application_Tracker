<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="com.demo.model.JobApplication" %>

<%
    JobApplication app = (JobApplication) request.getAttribute("application");
    boolean editing = (app != null);

    String company = (editing && app.getCompany() != null) ? app.getCompany() : "";
    String jobTitle = (editing && app.getJobTitle() != null) ? app.getJobTitle() : "";
    String jobType = (editing && app.getJobType() != null) ? app.getJobType() : "";
    String description = (editing && app.getDescription() != null) ? app.getDescription() : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= editing ? "Edit Job Application" : "Add Job Application" %></title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2><%= editing ? "Edit Job Application" : "Add Job Application" %></h2>

        <form action="${pageContext.request.contextPath}/applications"
              method="post">

            <input type="hidden" name="action"
                   value="<%= editing ? "update" : "add" %>">

            <% if (editing) { %>
                <input type="hidden" name="id"
                       value="<%= app.getId() %>">
            <% } %>

            <label for="company">Company Name</label>
            <input id="company" type="text" name="company"
                   value="<c:out value='<%= company %>' />"
                   placeholder="Enter company name" required>

            <label for="jobTitle">Job Title</label>
            <input id="jobTitle" type="text" name="jobTitle"
                   value="<c:out value='<%= jobTitle %>' />"
                   placeholder="Enter job title" required>

            <label for="jobType">Job Type</label>
            <select id="jobType" name="jobType" required>
                <option value="">Select Job Type</option>
                <option value="Full Time" <%= "Full Time".equals(jobType) ? "selected" : "" %>>Full Time</option>
                <option value="Internship" <%= "Internship".equals(jobType) ? "selected" : "" %>>Internship</option>
                <option value="Part Time" <%= "Part Time".equals(jobType) ? "selected" : "" %>>Part Time</option>
            </select>

            <label for="description">Job Description</label>
            <textarea id="description" name="description"
                      placeholder="Enter job description"
                      required><c:out value='<%= description %>' /></textarea>

            <button type="submit">
                <%= editing ? "Update Application" : "Save Application" %>
            </button>

        </form>

        <p>
            <a href="${pageContext.request.contextPath}/applications">
                Back to Applications
            </a>
        </p>

    </div>

</body>
</html>