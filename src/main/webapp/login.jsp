<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <script src="<c:url value='/js/js.js' />"></script>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Login</h1>

        <form:form method="post" action="/login" modelAttribute="loginDTO">

            <div class="form-field">
                <label>Email</label>
                <form:input path="email"/>
                <form:errors path="email"/>
            </div>

            <div class="form-field">
                <label>Password</label>
                <form:password path="password" id="lozinka"/>
                <form:errors path="password"/>
            </div>

            <div>
                <input type="checkbox" onclick="prikaziLozinku()"/>
                <label>Show password</label>
            </div>

            <c:if test="${param.error != null}">
                <p class="error-text">Invalid email or password</p>
            </c:if>

            <div class="form-actions">
                <input type="submit" value="Login"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/register' />">Register</a>
            <a class="nav-link" href="<c:url value='/posts' />">Back</a>
        </div>

    </div>

</div>
</body>
</html>