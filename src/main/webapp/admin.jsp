<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Admin</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="account-card center-text">

        <h1>Admin Panel</h1>

        <p>Welcome, ${sessionScope.logovanKorisnik.naziv}</p>

        <div class="admin-actions">
            <a class="nav-link" href="<c:url value='/admin/addFilm' />">Add Film</a>
            <a class="nav-link" href="<c:url value='/admin/addPravilo' />">Add Rule</a>
            <a class="nav-link" href="<c:url value='/admin/report' />">View Reports</a>
            <a class="nav-link" href="<c:url value='/posts' />">Back</a>
        </div>

    </div>

</div>

</body>
</html>