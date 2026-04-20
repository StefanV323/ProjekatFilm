<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
    <script src="<c:url value='/js/js.js' />"></script>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Register</h1>

        <form:form method="post" action="/register" modelAttribute="registerDTO">

            <div class="form-field">
                <label>Username</label>
                <form:input path="naziv"/>
                <div class="error-text">
                    <form:errors path="naziv"/>
                </div>
                <small class="helper-text">Visible to other users</small>
            </div>

            <div class="form-field">
                <label>Email</label>
                <form:input path="email"/>
                <div class="error-text">
                    <form:errors path="email"/>
                </div>
            </div>

            <div class="form-field">
                <label>Password</label>
                <form:password path="sifra" id="lozinkaRegister"/>
                <div class="error-text">
                    <form:errors path="sifra"/>
                </div>
            </div>

            <div class="form-field">
                <label>Confirm Password</label>
                <form:password path="confirmSifra" id="lozinkaConfirmRegister"/>
                <div class="error-text">
                    <form:errors path="confirmSifra"/>
                </div>
            </div>

            <div class="checkbox-row">
                <input type="checkbox" id="showRegisterPassword" onclick="prikaziLozinkuRegister()"/>
                <label for="showRegisterPassword">Show password</label>
            </div>

            <c:if test="${error != null}">
                <p class="error-text center-text">${error}</p>
            </c:if>

            <div class="form-actions center-text">
                <input type="submit" value="Register"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/login' />">Back to login</a>
            <a class="nav-link" href="<c:url value='/posts' />">Back to posts</a>
        </div>

    </div>

</div>

</body>
</html>