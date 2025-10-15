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

        <section>
            <h1>TriCK DétAiL</h1>
            <div class="lastArticles">
                <article class="articleItem">
                    <div>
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

                        <div class="player">
                            <iframe src="https://www.youtube.com/embed/Q_5yQ-5zLXM" title="Skate video"
                                width="560" height="315" frameborder="0"
                                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                        </div>
                        <div class="videoInfo">
                            <h3 class="title">SuperTricks - Holy no grind</h3>
                            <p class="author">Joe Jordison</p>
                        </div>
                        <!-- Actions (likes / notes) -->
                        <div class="actions">
                            <button>👍<span>0</span></button>
                            <button>👎<span>0</span></button>
                            <span>8.3</span><span>/ 10</span>
                        </div>

                        <div class="likebar">
                            <div class="likebar-fill"></div>
                        </div>
                    </div>
                    <!-- Description -->
                    <div>
                        <h2>DeScripTioN</h2>      
                            <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit. Mauris euismod ex non leo rutrum, quis lacinia lacus condimentum. Maecenas nec justo eget sem facilisis sagittis id non velit. Sed efficitur sem laoreet, elementum est id, laoreet nisl. Suspendisse vehicula leo dignissim odio pellentesque, non iaculis sapien pretium. Nam dignissim nulla vitae turpis placerat accumsan. Etiam convallis consectetur pulvinar. Vestibulum lacinia risus at dui mollis, ut feugiat dolor pretium. Morbi tincidunt id leo ut facilisis. Aliquam nec blandit nulla. Quisque porta metus ac ipsum ultricies ultricies. In nec pretium est, placerat fringilla lectus. Integer nec tellus posuere, finibus lectus vel, tincidunt mi. </p>

                        <c:if test="${not empty trick}">
                            <p>${trick.description}</p>
                        </c:if>
                    </div>  
                </article>                            

                <!-- Bloc commentaires -->
                <div class="comments">
                    <h3>Commentaires :</h3>
                    <c:forEach var="com" items="${comments}">
                        <div class="comment">
                            <p><strong>${com.skaterPseudo != null ? com.skaterPseudo : 'Utilisateur ' + com.id_skater}:</strong> ${com.content}</p>
                        </div>
                    </c:forEach>
                    <c:if test="${empty comments}">
                        <p>Aucun commentaire pour ce trick pour le moment.</p>
                    </c:if>
                </div>

                
            </div>
        </section>

        <%@include file="jspf/footer.jspf" %>
    </body>
</html>
