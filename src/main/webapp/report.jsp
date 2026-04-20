<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Reports</title>
    <link rel="stylesheet" href="<c:url value='/css/stil.css' />">
</head>
<body>

<div class="container center-card">

    <div class="page-header center-text">
        <h1>Reports</h1>
    </div>

    <div class="report-section">
        <h2 class="center-text">Reported Posts</h2>

        <c:forEach var="post" items="${grupisanPostReport}">
            <div class="report-card" id="post-report-${post.key.id}">

                <div class="report-header">
                    <p><b>Post:</b> ${post.key.naslov}</p>
                    <p><b>Author:</b> ${post.key.korisnik.naziv}</p>
                    <p><b>Reports count:</b> ${post.value.size()}</p>
                </div>

                <div class="report-top-actions">
                    <c:if test="${!restrictionPost[post.key.korisnik.id]}">
                        <a class="nav-link"
                           href="<c:url value='/admin/kazna/${post.key.korisnik.id}' />">Restriction</a>
                    </c:if>

                    <c:if test="${restrictionPost[post.key.korisnik.id]}">
                        <p class="alert-box">User already has an active restriction</p>
                    </c:if>
                </div>

                <div class="report-items">
                    <c:forEach var="prijava" items="${post.value}">
                        <div class="report-item">
                            <p><b>Reported by:</b> ${prijava.korisnik.naziv}</p>
                            <p><b>Reason:</b> ${prijava.razlog}</p>
                            <p><b>Status:</b> ${prijava.status}</p>

                            <form class="inline-form" method="post"
                                  action="<c:url value='/admin/postReport/${prijava.id}' />">
                                <button type="submit">Resolve</button>
                            </form>
                        </div>
                    </c:forEach>
                </div>

                <div class="report-actions">
                    <form class="inline-form" method="post" action="<c:url value='/admin/deletePost/${post.key.id}' />">
                        <button type="submit">Delete Post</button>
                    </form>
                </div>

            </div>
        </c:forEach>
    </div>

    <div class="report-section">
        <h2 class="center-text">Reported Comments</h2>

        <c:forEach var="comment" items="${grupisanCommentReport}">
            <div class="report-card" id="comment-report-${comment.key.id}">

                <div class="report-header">
                    <p><b>Post:</b> ${comment.key.post.naslov}</p>
                    <p><b>Comment author:</b> ${comment.key.korisnik.naziv}</p>
                    <p><b>Comment:</b> ${comment.key.sadrzaj}</p>
                    <p><b>Reports count:</b> ${comment.value.size()}</p>
                </div>

                <div class="report-top-actions">
                    <c:if test="${!restrictionComment[comment.key.korisnik.id]}">
                        <a class="nav-link"
                           href="<c:url value='/admin/kazna/${comment.key.korisnik.id}' />">Restriction</a>
                    </c:if>

                    <c:if test="${restrictionComment[comment.key.korisnik.id]}">
                        <p class="alert-box">User already has an active restriction</p>
                    </c:if>
                </div>

                <div class="report-items">
                    <c:forEach var="prijava" items="${comment.value}">
                        <div class="report-item">
                            <p><b>Reported by:</b> ${prijava.korisnik.naziv}</p>
                            <p><b>Reason:</b> ${prijava.razlog}</p>
                            <p><b>Status:</b> ${prijava.status}</p>

                            <form class="inline-form" method="post"
                                  action="<c:url value='/admin/commentReport/${prijava.id}' />">
                                <button type="submit">Resolve</button>
                            </form>
                        </div>
                    </c:forEach>
                </div>

                <div class="report-actions">
                    <form class="inline-form" method="post"
                          action="<c:url value='/admin/deleteComment/${comment.key.id}' />">
                        <button type="submit">Delete Comment</button>
                    </form>
                </div>

            </div>
        </c:forEach>
    </div>

    <div class="bottom-links center-text">
        <a class="nav-link" href="<c:url value='/admin' />">Back</a>
    </div>

</div>

</body>
</html>