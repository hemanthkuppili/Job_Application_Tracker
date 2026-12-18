<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Job Tracker - Dashboard</title>

    <link rel="icon" type="image/svg+xml"
          href="data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 24 24' fill='%232457a7'%3E%3Crect width='24' height='24' rx='5'/%3E%3Cpath fill='none' stroke='%23ffffff' stroke-width='2' d='M6 9h12v9H6zm3-2V5h6v2'/%3E%3C/svg%3E">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <div class="container">

        <h2><span class="icon icon-lg icon-briefcase"></span> Job Application Tracker</h2>

        <h3>
            Welcome, <c:out value="${not empty sessionScope.loggedInUser ? sessionScope.loggedInUser.fullname : 'User'}" />!
        </h3>

        <p>Manage and track your job applications in one place.</p>

        <div class="dashboard-links">

            <a href="${pageContext.request.contextPath}/applications">
                <span class="icon icon-list"></span> View My Applications
            </a>

            <a href="${pageContext.request.contextPath}/applications?action=new">
                <span class="icon icon-plus"></span> Add New Application
            </a>

            <c:if test="${sessionScope.role eq 'ADMIN' or sessionScope.loggedInUser.role eq 'ADMIN'}">
                <a href="${pageContext.request.contextPath}/applications?view=all">
                    <span class="icon icon-users"></span> All User Applications
                </a>
            </c:if>

            <a href="${pageContext.request.contextPath}/logout">
                <span class="icon icon-logout"></span> Logout
            </a>

        </div>

    </div>

</body>
</html>