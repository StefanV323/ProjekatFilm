<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>


<html>
<head>
    <meta charset="UTF-8">
    <title>Add Movie</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Add Movie</h1>

        <form:form method="post" action="/admin/addFilm" modelAttribute="filmDTO">

            <div class="form-field">
                <label>Name</label>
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

            <div class="form-field">
                <label>Year</label>
                <form:input path="godina" type="number"/>
                <div class="error-text">
                    <form:errors path="godina"/>
                </div>
            </div>

            <div class="form-field">
                <label>Duration (in minutes)</label>
                <form:input path="trajanje" type="number"/>
                <div class="error-text">
                    <form:errors path="trajanje"/>
                </div>
            </div>

            <div class="form-field">
                <label>Genre</label>
                <form:select path="zanrId">
                    <c:forEach var="zanr" items="${zanrovi}">
                        <form:option value="${zanr.id}" label="${zanr.naziv}"/>
                    </c:forEach>
                </form:select>
                <div class="error-text">
                    <form:errors path="zanrId"/>
                </div>
            </div>

            <div class="form-actions center-text">
                <input type="submit" value="Add Movie"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/admin' />">Back</a>
        </div>

    </div>

</div>
</body>
</html>