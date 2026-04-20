<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Add Post</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="form-card">

        <h1 class="center-text">Add Post</h1>

        <form:form method="post" action="/addPost" modelAttribute="postDTO">

            <div class="form-field">
                <label>Title</label>
                <form:input path="naslov"/>
                <form:errors path="naslov"/>
            </div>

            <div class="form-field">
                <label>Content</label>
                <form:textarea path="sadrzaj"/>
            </div>

            <div class="form-user-box">
                <label>User</label>
                <p>${sessionScope.logovanKorisnik.naziv}</p>
            </div>

            <div class="form-field">
                <label>Film</label>
                <form:select path="filmId">
                    <c:forEach var="film" items="${filmovi}">
                        <form:option value="${film.id}" label="${film.naziv}"/>
                    </c:forEach>
                </form:select>
            </div>

            <div class="form-field">
                <label>Category</label>
                <form:select path="kategorijaId">
                    <c:forEach var="kategorija" items="${kategorije}">
                        <form:option value="${kategorija.id}" label="${kategorija.naziv}"/>
                    </c:forEach>
                </form:select>
            </div>

            <div class="form-actions">
                <input type="submit" value="Submit"/>
            </div>

        </form:form>

        <div class="bottom-links center-text">
            <a class="nav-link" href="<c:url value='/posts' />">Back</a>
        </div>

    </div>

</div>
</body>
</html>