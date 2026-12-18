<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
        <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Tracker - Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2>Job Application Tracker</h2>
        <h3>Login</h3>

        <p style="color:red;">
            ${error}
        </p>

        <form action="${pageContext.request.contextPath}/login"
              method="post">

            <label>Email</label>
            <input type="email" name="email" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Login</button>

        </form>

        <p>
            Don't have an account?
            <a href="${pageContext.request.contextPath}/register.jsp">
                Register
            </a>
        </p>

    </div>

</body>
</html>