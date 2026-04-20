<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Account</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="account-card center-text">

        <h1>Account</h1>

        <div class="account-info">
            <p><b>Username:</b> ${korisnik.naziv}</p>
            <p><b>Email:</b> ${korisnik.email}</p>
            <p><b>Role:</b> ${korisnik.uloga}</p>
        </div>

        <div class="account-stats">
            <p><b>Posts:</b> ${brojPost}</p>
            <p><b>Comments:</b> ${brojKomentara}</p>
        </div>

        <div class="alert-box">

            <c:if test="${aktivnaKazna != null}">
                <h3>Restriction</h3>
                <p><b>Type:</b> ${aktivnaKazna.tip}</p>
                <p><b>Reason:</b> ${aktivnaKazna.razlog}</p>

                <c:if test="${aktivnaKazna.trajna == 1}">
                    <p><b>Duration:</b> Permanent</p>
                </c:if>

                <c:if test="${aktivnaKazna.trajna == 0}">
                    <p><b>Until:</b> ${datum}</p>
                </c:if>
            </c:if>

            <c:if test="${aktivnaKazna == null}">
                <p>No restriction</p>
            </c:if>

        </div>

        <div class="top-links center-text">
            <a class="nav-link" href="<c:url value='/account/report' />">Download PDF</a>
            <a class="nav-link" href="<c:url value='/posts' />">Back</a>
        </div>

    </div>

</div>

</body>
</html>