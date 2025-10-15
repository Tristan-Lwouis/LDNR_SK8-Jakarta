<%@page contentType="text/html" pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <title>Détail du Trick</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>
    <body>
        <%@include file="jspf/header.jspf" %>

        <h1>TrIcKs</h1>

        <section class="lastArticleTitle">
            <h2>TriCK Détail :</h2>
            <div class="lastArticles">
                <article class="articleItem">

                    <!-- Bloc vidéo -->
                    <div class="player">
                        <c:if test="${not empty trick}">
                            <iframe src="${trick.videoUrl}" title="${trick.title}"
                                    width="560" height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin"
                                    allowfullscreen></iframe>
                            </c:if>
                    </div>

                    <!-- Actions (likes / notes) -->
                    <div class="actions">
                        <button>👍 <span>0</span></button>
                        <button>👎 <span>0</span></button>
                        <span>8</span><span>/ 10</span>
                    </div>
                    <div class="likebar">
                        <div class="likebar-fill"></div>
                    </div>

                    <!-- Description -->
                    <div class="articleItemDescription">
                        <c:if test="${not empty trick}">
                            <h3>${trick.title}</h3>
                            <p>${trick.description}</p>
                        </c:if>
                    </div>

                    <!-- Bloc commentaires -->
                    <section class="comments">
                        <h3>Commentaires :</h3>
                        <c:forEach var="com" items="${comments}">
                            <div class="comment">
                                <p><strong>${com.skaterPseudo != null ? com.skaterPseudo : 'Utilisateur ' + com.id_skater}:</strong> ${com.content}</p>
                            </div>
                        </c:forEach>
                        <c:if test="${empty comments}">
                            <p>Aucun commentaire pour ce trick pour le moment.</p>
                        </c:if>
                    </section>

                </article>
            </div>
        </section>

        <%@include file="jspf/footer.jspf" %>
    </body>
</html>
