<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Tracker - Register</title>

    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2>Job Application Tracker</h2>
        <h3>Create Account</h3>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error">
                <%= request.getAttribute("error") %>
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <label>Full Name</label>
            <input type="text" name="fullname"
                   placeholder="Enter your full name" required>

            <label>Email</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Create a password" required>

            <label>Contact Number</label>
            <input type="tel" name="contact"
                   placeholder="Enter your contact number" required>

            <button type="submit">Register</button>

        </form>

        <p>
            Already have an account?
            <a href="${pageContext.request.contextPath}/login.jsp">
                Login here
            </a>
        </p>

    </div>

</body>
</html>