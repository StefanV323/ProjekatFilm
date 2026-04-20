<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Post Detail</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container post-details-page">

    <div class="post-card post-main-card">
        <h1 class="center-text">${post.naslov}</h1>
        <p class="post-author center-text">${post.korisnik.naziv}</p>
        <p class="post-category center-text">${post.kategorijapost.naziv}</p>
        <p class="post-movie center-text"><b>Movie:</b> ${post.film.naziv}</p>
        <div class="post-body">
            <p>${post.sadrzaj}</p>
        </div>
    </div>

    <div class="comment-section-header center-text">
        <h3>Add Comment</h3>
    </div>

    <c:if test="${sessionScope.logovanKorisnik != null and !commentBan}">
        <div class="form-card comment-form-card">
            <form:form method="post" action="/addComment" modelAttribute="komentarDTO">

                <form:hidden path="postId" value="${post.id}"/>

                <div class="form-user-box">
                    <label>User</label>
                    <p>${sessionScope.logovanKorisnik.naziv}</p>
                </div>

                <div class="form-field">
                    <form:textarea path="sadrzaj" placeholder="Join the conversation"/>
                    <div class="error-text">
                        <form:errors path="sadrzaj"/>
                    </div>
                </div>

                <div class="form-actions">
                    <input type="submit" value="Add comment"/>
                </div>

            </form:form>
        </div>
    </c:if>

    <c:if test="${sessionScope.logovanKorisnik != null and commentBan}">
        <div class="alert-box">
            <p>You are currently restricted from commenting.</p>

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

    <c:if test="${sessionScope.logovanKorisnik == null}">
        <div class="alert-box">
            <p>You must be logged in to comment.</p>
            <a class="nav-link" href="<c:url value='/login' />">Login</a>
        </div>
    </c:if>

    <div class="comment-section-header center-text">
        <h3>Comments</h3>
    </div>

    <div class="comments-list">
        <c:forEach var="komentar" items="${komentari}">
            <div class="comment-card" id="comment-${komentar.id}">

                <c:if test="${sessionScope.logovanKorisnik != null and sessionScope.logovanKorisnik.uloga.equals('ADMIN') and komentar.aktivan == 1}">
                    <p class="post-meta">Reports: ${komentar.brojPrijava}</p>
                </c:if>

                <p class="comment-user"><b>User:</b> ${komentar.korisnik.naziv}</p>

                <c:if test="${komentar.aktivan == 1}">
                    <p class="comment-content">${komentar.sadrzaj}</p>
                </c:if>

                <c:if test="${komentar.aktivan == 0}">
                    <p class="deleted-comment"><i>Deleted comment</i></p>
                </c:if>

                <div class="comment-actions">
                    <c:if test="${sessionScope.logovanKorisnik != null and (sessionScope.logovanKorisnik.id == komentar.korisnik.id or sessionScope.logovanKorisnik.uloga.equals('ADMIN')) and komentar.aktivan == 1}">
                        <form class="inline-form" method="post"
                              action="<c:url value='/deleteComment/${komentar.id}' />">
                            <button type="submit">Delete comment</button>
                        </form>
                    </c:if>

                    <c:if test="${sessionScope.logovanKorisnik != null and sessionScope.logovanKorisnik.id != komentar.korisnik.id and !sessionScope.logovanKorisnik.uloga.equals('ADMIN') and komentar.aktivan == 1}">
                        <form class="inline-form" method="post"
                              action="<c:url value='/reportComment/${komentar.id}' />">
                            <button type="submit">Report comment</button>
                        </form>
                    </c:if>
                </div>

            </div>
        </c:forEach>
    </div>

    <div class="bottom-links center-text">
        <a class="nav-link" href="<c:url value='/posts' />">Back</a>
    </div>

</div>

</body>
</html>