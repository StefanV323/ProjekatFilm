<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Posts</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container post-page">

    <div class="page-header center-text">
        <h1>Lista postova</h1>
    </div>

    <c:if test="${sessionScope.logovanKorisnik == null}">
        <div class="top-links center-text">
            <a class="nav-link" href="<c:url value='/login' />">Login</a>
            <a class="nav-link" href="<c:url value='/register' />">Register</a>
        </div>
    </c:if>

    <c:if test="${sessionScope.logovanKorisnik != null}">
        <div class="top-bar">
            <div class="welcome-box">
                <p>Welcome, ${sessionScope.logovanKorisnik.naziv}</p>
            </div>

            <div class="top-links">
                <c:if test="${sessionScope.logovanKorisnik.uloga.equals('ADMIN')}">
                    <a class="nav-link" href="<c:url value='/admin' />">Admin panel</a>
                </c:if>

                <a class="nav-link" href="<c:url value='/account' />">View Account</a>

                <c:if test="${!postBan}">
                    <a class="nav-link" href="<c:url value='/addPost' />">Add post</a>
                </c:if>

                <a class="nav-link logout-link" href="<c:url value='/logout' />">Logout</a>
            </div>
        </div>
    </c:if>

    <c:if test="${sessionScope.logovanKorisnik != null and postBan}">
        <div class="alert-box">
            <p>You are currently restricted from creating posts.</p>

            <c:if test="${aktivnaKazna != null}">
                <p><b>Restriction type:</b> ${aktivnaKazna.tip}</p>
                <p><b>Reason:</b> ${aktivnaKazna.razlog}</p>

                <c:if test="${aktivnaKazna.trajna == 1}">
                    <p><b>Duration:</b> Permanent</p>
                </c:if>

                <c:if test="${aktivnaKazna.trajna == 0}">
                    <p><b>Until:</b> ${datum}</p>
                </c:if>
            </c:if>
        </div>
    </c:if>

    <div class="rules-box center-text">
        <h2>Rules</h2>

        <c:forEach var="pravilo" items="${pravila}">
            <div class="rule-item">
                <p><b>${pravilo.naziv}</b></p>
                <c:if test="${pravilo.opis != null and !pravilo.opis.isEmpty()}">
                    <p>${pravilo.opis}</p>
                </c:if>
            </div>
        </c:forEach>
    </div>

    <div class="posts-list">
        <c:forEach var="post" items="${posts}">
            <div class="post-card" id="post-${post.id}">

                <a class="post-link" href="<c:url value='/post/${post.id}' />">
                    <c:if test="${sessionScope.logovanKorisnik != null and sessionScope.logovanKorisnik.uloga.equals('ADMIN')}">
                        <p class="post-meta">Reports: ${post.brojPrijava}</p>
                    </c:if>

                    <p class="post-author">${post.korisnik.naziv}</p>
                    <h4 class="post-title">${post.naslov}</h4>
                    <p class="post-category">${post.kategorijapost.naziv}</p>
                    <p class="post-movie"><b>Movie:</b> ${post.film.naziv}</p>
                    <p class="post-content">${post.sadrzaj}</p>
                    <p class="post-comments">🗨 ${brojKomentara[post.id]}</p>
                </a>

                <div class="post-actions">
                    <c:if test="${sessionScope.logovanKorisnik != null and (sessionScope.logovanKorisnik.id == post.korisnik.id or sessionScope.logovanKorisnik.uloga.equals('ADMIN'))}">
                        <form class="inline-form" method="post" action="<c:url value='/deletePost/${post.id}' />">
                            <button type="submit">Delete Post</button>
                        </form>
                    </c:if>

                    <c:if test="${sessionScope.logovanKorisnik != null and sessionScope.logovanKorisnik.id != post.korisnik.id and !sessionScope.logovanKorisnik.uloga.equals('ADMIN')}">
                        <form class="inline-form" method="post" action="<c:url value='/reportPost/${post.id}' />">
                            <button type="submit">Report</button>
                        </form>
                    </c:if>
                </div>

            </div>
        </c:forEach>
    </div>

</div>

</body>
</html>