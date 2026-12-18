<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Tracker - Error</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2>Something Went Wrong!</h2>

        <p class="error">
            <c:out value="${not empty requestScope.error ? requestScope.error : 'An unexpected error occurred. Please try again.'}" />
        </p>

        <p>
            <a href="${pageContext.request.contextPath}/dashboard">
                Back to Dashboard
            </a>
        </p>

        <p>
            <a href="${pageContext.request.contextPath}/applications">
                Back to Applications
            </a>
        </p>

        <p>
            <a href="${pageContext.request.contextPath}/login.jsp">
                Back to Login
            </a>
        </p>

    </div>

</body>
</html>