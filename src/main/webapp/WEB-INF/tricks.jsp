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
                        <c:if test="${not empty trick}">
                            <div class="player">              
                                    <iframe src="${trick.videoUrl}" title="${trick.title}"
                                        width="560" height="315" frameborder="0"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                        referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>
                            <div class="videoInfo">
                                    <h3 class="title">${trick.title}</h3>
                                    <p class="author">Un sup3r sk8ter :)</p>                         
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
                        </c:if> 
                    </div>                  
                    <!-- Description -->
                    <div>
                        <h2>DeScripTioN</h2>      
                        <c:if test="${not empty trick}">
                            <p>${trick.description}</p>
                        </c:if>
                    </div>  
                </article>
                
                <!-- Bloc add commentaire -->
                <!-- s'affiche que si l'utilisateur est cpnncté -->
                <c:if test="${not empty sessionScope.skater}">
                    <div class="formLabelInput">
                        <h3>Lâche ton com'</h3>

                        <form action="<c:url value='/public/tricks' />" method="post">
                            <textarea id="addComment" name="comment" rows="5" cols="60" placeholder="Écris ton commentaire ici..."></textarea>
                            <input type="hidden" name="id" value="${trick.id_trick}">
                            <input type="hidden" name="action" value="addComment">
                            <button class="btn btnghost" type="submit">Ajouter</button>
                        </form>
                    </div>
                </c:if>

                <!-- Bloc liste commentaires -->
                <div class="comments">
                    <h3>Commentaires :</h3>
                    <table>
                        <c:forEach var="com" items="${comments}">
                            <c:if test="${com.statusCom == 0}">
                                <tr>
                                    <td>
                                        <c:url var="imgUrl" value="${skaterMapImage[com.id_skater]}" />
                                        <img src="${imgUrl}" class="profile-pic" alt="image de profil">
                                    </td>
                                    <td>${skaterMapPseudo[com.id_skater]}</td>
                                    <td>
                                        <div class="comment">
                                            <p>${com.content}</p>
                                        </div>
                                    </td>
                                    <td>
                                        <form action="<c:url value='/public/tricks' />" method="post">
                                            <input type="hidden" id="id" name="id" value="${com.id_comment}">
                                            <input type="hidden" name="action" value="report">
                                            <button class="btn btnghost" type="submit">Signaler</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:if>
                        </c:forEach>
                    </table>
                    <c:if test="${empty comments}">
                        <p>Aucun commentaire pour ce trick pour le moment.</p>
                    </c:if>
                </div>

                
            </div>
        </section>

        <%@include file="jspf/footer.jspf" %>
    </body>
</html>
