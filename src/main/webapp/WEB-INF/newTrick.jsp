<%-- 
    Document   : newTrick
    Created on : 13 oct. 2025, 18:49:49
    Author     : Auriane Mignon
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <c:if test="${not empty success}">
            <meta http-equiv="refresh" content="4;<c:url value="/profile/newTrick"/>">
        </c:if>
        <title>Poster un Trick • SK'8</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>

    <body>
        <%@include file="jspf/header.jspf" %>
        <main class="auth-page">
            <h1>Poster un Trick</h1>
            <section class="card">
                <img id="kurt" src="<c:url value="/assets/image/Kurt-smile.png"/>" alt="kurtSmille">
                <form class="form" action="<c:url value="/profile/newTrick"/>" method="post">
                    <div class="formLabelInput">
                        <label for="titre">Titre du trick</label>
                        <input id="titre" name="titre" type="text" placeholder="Kickflip sur le rail du bowl">
                        <span class="form-help">${requestScope.checker.errors.title}</span>
                    </div>
                    <div class="formLabelInput">
                        <label for="description">Description</label>
                        <textarea id="description" name="description" placeholder="Décris ton trick, le spot, la difficulté, les conseils..." rows="6"></textarea>
                        <span class="form-help">${requestScope.checker.errors.description}</span>
                    </div>
                    <div class="formLabelInput">
                        <label for="video-url">URL de la vidéo</label>
                        <input id="video-url" name="video-url" type="text" placeholder="https://youtube.com/michel?=...">
                        <span class="form-help">${requestScope.checker.errors.videoUrl}</span>
                    </div>
                    <div class="form-actions" >
                        <button type="submit" class="btn btnprimary" >Poster mon trick</button>
                        <button type="reset" class="btn btnghost">Annuler</button>
                    </div>
                </form>
                <c:if test="${not empty success}">
                    <p class="success">${success}</p>
                </c:if>
            </section>
        </main>
        <%@include file="jspf/footer.jspf" %>
    </body>
</html>

