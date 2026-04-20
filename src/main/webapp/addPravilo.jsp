<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>


<html>
<head>
    <meta charset="UTF-8">
    <title>Add Rule</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Add Rule</h1>

        <c:if test="${error != null}">
            <p class="error-text center-text">${error}</p>
        </c:if>

        <form:form method="post" action="/admin/addPravilo" modelAttribute="praviloDTO">

            <div class="form-field">
                <label>Rule name</label>
                <form:input path="naziv"/>
                <div class="error-text">
                    <form:errors path="naziv"/>
                </div>
            </div>

            <div class="form-field">
                <label>Description</label>
                <form:textarea path="opis"/>
                <div class="error-text">
                    <form:errors path="opis"/>
                </div>
            </div>

            <div class="form-actions center-text">
                <input type="submit" value="Add Rule"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/admin' />">Back</a>
        </div>

    </div>

</div>
</body>
</html>