<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>403 - Access Denied</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="account-card center-text">

        <h1>403 - Access Denied</h1>

        <div class="alert-box">
            <p>You do not have permission to access this page.</p>
        </div>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/posts' />">Back to posts</a>
        </div>

    </div>

</div>

</body>
</html>