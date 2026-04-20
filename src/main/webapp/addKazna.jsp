<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Restriction</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Restriction</h1>

        <form:form method="post" action="/admin/kazna" modelAttribute="kaznaDTO">

            <form:hidden path="korisnikId"/>

            <div class="form-field">
                <label>Type</label>
                <form:select path="tip">
                    <form:option value="POST_BAN" label="Post ban"/>
                    <form:option value="COMMENT_BAN" label="Comment ban"/>
                    <form:option value="FULL_BAN" label="Full ban"/>
                </form:select>
                <div class="error-text">
                    <form:errors path="tip"/>
                </div>
            </div>

            <div class="form-field">
                <label>Reason</label>
                <form:textarea path="razlog"/>
                <div class="error-text">
                    <form:errors path="razlog"/>
                </div>
            </div>

            <div class="checkbox-row">
                <form:checkbox path="trajna" id="trajna"/>
                <label for="trajna">Permanent</label>
            </div>

            <div class="form-actions center-text">
                <input type="submit" value="Restrict User"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/admin/report' />">Back</a>
        </div>

    </div>

</div>
</body>
</html>