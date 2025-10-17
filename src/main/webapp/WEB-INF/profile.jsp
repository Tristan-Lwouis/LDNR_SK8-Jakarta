<%@page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">

<head>
    <title>Home SK'8</title>
    <c:if test="${not empty success}">
        <meta http-equiv="refresh" content="4;<c:url value="/profile"/>">
    </c:if>
    
    <%@include file="jspf/headContent.jspf" %>
</head>
<body>
    <%@include file="jspf/header.jspf" %>

    <main class="profil-page">
        <h1>Mon ProFiL</h1>

    <!-- Section info perso -->
        <section class="card">
            <h2>InformATions PerSoNneLleS</h2>
            <div class="profile-info">
                <div class="profile-avatar">
                    <img id="profile-photo" src="https://i.pravatar.cc/300" alt="Photo de profil">
                    <div class="avatar-button">
                        <button type="button" class="btn btnghost">CHANGER</button>
                    </div>
                </div>
                <div class="profile-details">
                    <div>
                        <span>Pseudo :</span>
                        <span>${sessionScope.skater.pseudo}</span>
                    </div>
                    <div>
                        <span>Email :</span>
                        <span>${sessionScope.skater.email}</span>
                    </div>
                    <form class="form" id="password-form" action="<c:url value="/profile"/>" method="post">
                        <div>
                            <button type="submit" class="btn btnprimary" id="desactivate"  name="btnDesactivate" value="desactivateValue">DÉSACTIVER MON PROFIL</button>
                        </div>
                    </form>
                </div>
            </div>
        </section>
        <!-- Section Statistiques -->
        <section class="card">
            <h2>MEs StAtiStiQues</h2>
            <div class="stats-grid">
                <div class="stat-item">
                    <h3>🔥</h3>
                    <p>Tricks postés</p>
                    <span class="stat-number">12</span>
                </div>
                <div class="stat-item">
                    <h3>👍</h3>
                    <p>Likes reçus</p>
                    <span class="stat-number">247</span>
                </div>
                <div class="stat-item">
                    <h3>🏆</h3>
                    <p>Top 3 atteints</p>
                    <span class="stat-number">3</span>
                </div>
                <div class="stat-item">
                    <h3>⭐</h3>
                    <p>Note moyenne</p>
                    <span class="stat-number">4.2/10</span>
                </div>
            </div>
        </section>
        <!-- Section Modification du mot de passe -->
        <section class="card">
            <h2>m0difier le Mot De PasSe</h2>
            <form class="form" id="password-form" action="<c:url value="/profile"/>" method="post">
                <div class="formLabelInput">
                    <label for="current-password">Mot de passe actuel</label>
                    <input id="current-password" name="current-password" type="password" placeholder="••••••••">
                    <span class="form-help">${requestScope.checker.errors.currentPassword}</span>
                </div>
                <div class="formLabelInput">
                    <label for="new-password">Nouveau mot de passe</label>
                    <input id="new-password" name="new-password" type="password" placeholder="••••••••">
                    <span class="form-help">${requestScope.checker.errors.newPasswordLength}</span> 
                    <span class="form-help">${requestScope.checker.errors.newPassword}</span>
                    
                </div>
                <div class="formLabelInput">
                    <label for="confirm-new-password">Confirmer le nouveau mot de passe</label>
                    <input id="confirm-new-password" name="confirm-new-password" type="password" placeholder="••••••••">
                    <span class="form-help">${requestScope.checker.errors.confirmPassword}</span>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn btnprimary" name="formMdpChange" value="mdpChange">METTRE À JOUR</button>
                    <button type="reset" class="btn btnghost">ANNULER</button>
                </div>
                <c:if test="${not empty success}">
                    <p class="success">${success}</p>
                </c:if>
            </form>
        </section>
        <section>
            <c:if test="${sessionScope.skater.id_skater != 1}">
                <div class="posterUnNouveauTrick">
                    <a class="btn btnprimary articleItemButton"
                       href="<c:url value="/profile/newTrick"/>">PoSteR un NouVeaU TriCK !</a>
                </div>
            </c:if>
        </section>
    </main>
                
        <!-- Section mes vidéos -->
    <section class="lastArticleTitle">
        <h2>MeS viDé0s</h2>
        
        <c:forEach var="trick" items="${requestScope.myTrick}">
            <c:if test="${empty trick}">
                <div>
                    <p>Vous n'avez pas de vidéos à afficher !</p>
                </div>
            </c:if>
            <c:if test="${not empty trick}">
                <div class="lastArticles">
                    <article class="articleItem">
                        <div>
                            <div class="player">
                                <iframe src="${trick.videoUrl}" title="Skate video" width="560"
                                        height="315" frameborder="0"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                                        referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                            </div>

                            <div class="actions">
                                <button>👍 <span>0</span></button>
                                <button>👎 <span>0</span></button>
                                <!-- Valeur a calculer en java -->
                                <span>8</span><span>/ 10</span>
                            </div>
                            <div class="likebar">
                                <div class="likebar-fill"></div>
                            </div>
                        </div>
                        <div>
                            <div class="articleItemDescription">
                                <h3 class="title">${trick.title}</h3>

                                <p>${trick.description}</p>
                                <a class="btn btnprimary articleItemButton" href="<c:url value="/public/tricks?id=${trick.id_trick}"/>">VOIR PLUS !</a>
                            </div>
                        </div>
                    </article>
                </div>
            </c:if>                
        </c:forEach>
    </section>
    <%@include file="jspf/footer.jspf" %>
</body>