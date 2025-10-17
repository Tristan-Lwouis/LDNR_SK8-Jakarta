<%-- Document : Home Created on : 13 oct. 2025, 10:51:09 Author : Tristan Regnier --%>

    <%@page contentType="text/html" pageEncoding="UTF-8" %>
        <!DOCTYPE html>
        <html lang="fr">

        <head>
            <title>Home SK'8</title>
            <%@include file="jspf/headContent.jspf" %>
        </head>

        <body>
            <%@include file="jspf/header.jspf" %>
            <main>
                <img src="<c:url value="/assets/image/Wall.png"/>" alt="skate>r" id="wallpaper">
                <div id="TextWelcome">
<%--                    <img id="fire" src="<c:url value="/assets/image/fire.png"/>" alt="fire">--%>
                    <h1>SK'8 - VIDEOBLOG</h1>
                    <p>Bienvenue sur SK'8, le blog de skate. Retrouvez les meilleurs articles et videos de skate
                        ! Partage
                        tes
                        vidéos, montre ton style, casse ta board s’il le faut — le spot est à toi.
                        Chaque rider peut poster ses tricks, les décrire et les soumettre aux votes de la
                        communauté.
                        Les autres skaters votent, commentent, valident… ou descendent ton trick sans pitié.
                        À la fin du mois, seuls les plus chauds gardent leur place dans le Top 3.</p>
                    <div class="trick-post">
                        <c:choose>
                            <%-- Ce qui n'apparaît que lorsqu'on est déconnecté --%>
                            <c:when test="${empty sessionScope.skater}">
                                <span class="posterTrick form-help"> Tu dois être connecté si tu veux poster un trick 🔥</span>
                            </c:when>
                            <%--  Ce qui apparait lorsque l'utilisateur est connecté--%>
                            <c:otherwise>
                                <c:if test="${sessionScope.skater.id_skater != 1}">
                                    <a class="btn btnghost" href="<c:url value='/profile/newTrick'/>">POSTER UN TRICK !</a>
                                </c:if>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
                <section class="month-video">
                    <h2>ToP 3 VidEos dU mOis</h2>
                    <div class="top3">
                        <!-- DEUXIEME VIDEO -->
                        <article class="videoCard notFirst">
                            <div class="crown">
                                <img src="<c:url value="/assets/image/Crown.png"/>" alt="crown">
                                <span class="rank">2#</span>
                            </div>
                            <div class="player">
<%--                                https://www.youtube.com/shorts/5-iQs5ASwt4--%>
                                <iframe src="https://www.youtube.com/embed/5-iQs5ASwt4" title="Skate video"
                                    width="560" height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>
                            <div class="videoInfo">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <p class="author">Joe Jordison</p>
                            </div>
                            <div class="actions">
                                <button>👍<span>0</span></button>
                                <button>👎<span>0</span></button>
                                <span>8.3</span><span>/ 10</span>
                            </div>

                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>

                        </article>

                        <!-- PREMIERE VIDEO -->
                        <article class="videoCard">
                            <div class="crown">
                                <img src="<c:url value="/assets/image/Crown.png"/>" alt="crown">
                                <span class="rank">1#</span>
                            </div>
                            <div class="player">
                                <iframe src="https://www.youtube.com/embed/04aoOravwhE" title="Skate video"
                                    width="560" height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>
                            <div class="videoInfo">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <p class="author">Joe Jordison</p>
                            </div>
                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <span>9.8</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </article>

                        <!-- TROISIEME VIDEO -->
                        <article class="videoCard notFirst">
                            <div class="crown">
                                <img src="<c:url value="/assets/image/Crown.png"/>" alt="crown">
                                <span class="rank">3#</span>
                            </div>
                            <div class="player">
                                <iframe src="https://www.youtube.com/embed/aiJLTpF2i9k" title="Skate video"
                                    width="560" height="315" frameborder="0"
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                    referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>
                            <div class="videoInfo">
                                <h3 class="title">SuperTricks - Holy no grind</h3>
                                <p class="author">Joe Jordison</p>
                            </div>
                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <span>7.7</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </article>
                    </div>
                </section>

                <!-- Les autres articles -->
                <section class="lastArticleTitle">
                    <h2>DErnIers TriCKs :</h2>
                    <div class="lastArticles">
                        <c:forEach var="trick" items="${requestScope.monthTrick}">
<%--                            <p>${requestScope.trick.name}</p>--%>
                        <article class="articleItem">
                            <div>
                                <div class="player" >
                                    <iframe src="${trick.videoUrl}" title="Skate video"
                                        width="560" height="315" frameborder="0"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                        referrerpolicy="strict-origin-when-cross-origin"
                                        allowfullscreen></iframe>
                                </div>

                                <div class="actions">
                                    <c:if test="${sessionScope.skater != null}">
                                    <form action="<c:url value="/public/home"/>" method="post">
                                        <input type="hidden" name="trick_id" value="${trick.id_trick}"/>

<%--                                        <c:if test="${trick.alreadyVoted == 1}"> disabled style="background-color: #424141; color: #fe6665; cursor: not-allowed" </c:if>--%>

                                        <button type="submit" name="vote" value="upvote"
                                                <c:if test="${sessionScope.skater.id_skater == trick.skater.id_skater }"> disabled style="background-color: #424141; color: #fe6665; cursor: not-allowed" </c:if>
                                        >👍
                                            <span>${trick.upVoteStr}</span>
                                        </button>

                                        <button type="submit" name="vote" value="downvote" <c:if test="${sessionScope.skater.id_skater == trick.skater.id_skater}">disabled style="background-color: #424141; color: #fe6665; cursor: not-allowed"</c:if>>
                                                👎 <span>${trick.downVoteStr}</span>
                                        </button>
                                    </form>
                                    </c:if>
                                    <!-- Valeur a calculer en java -->
                                    <span>${trick.calculVote}</span><span>/ 10</span>
                                </div>
                                <div class="likebar">
                                    <div class="likebar-fill" style="width: ${trick.calculVote * 10}%"></div>
                                </div>
                            </div>
                            <div>
                                <div class="articleItemDescription">
                                    <h3 class="title">${trick.title}</h3>


                                    <%-- todo : lien vers la page de l'auteur de la video--%>
                                    <c:url var="profileUrl" value="/public/profile">
                                        <c:param name="id" value="${trick.skater.id_skater}" />
                                    </c:url>
                                    <a href="<c:url value="/profile?id=${trick.skater.id_skater}"/>">
                                        <p class="author">${trick.skater.pseudo}</p>
                                    </a>
                                    <p>${trick.description}</p>
                                    <%-- todo : lien vers la page de la video avec un parametre dans l'URL !--%>
                                    <c:url var="trickUrl" value="/public/trick">
                                        <c:param name="id" value="${trick.id_trick}" />
                                    </c:url>
                                    <a class="btn btn-primary articleItemButton" href="<c:url value="/public/tricks?id=${trick.id_trick}"/>">
                                        VOIR PLUS !
                                    </a>
                                </div>
                            </div>
                        </article>
                    </c:forEach>
                    </div>
                </section>
            </main>
            <%@include file="jspf/footer.jspf" %>
        </body>