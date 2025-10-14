<%-- 
    Document   : newTrick
    Created on : 13 oct. 2025, 18:49:49
    Author     : Auriane Mignon
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <title>Poster un Trick • SK'8</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>

    <body>
        <%@include file="jspf/header.jspf" %>
        <main class="auth-page">
            <h1>Poster un Trick</h1>
            <section class="card">
                <img id="kurt" src="<c:url value="/assets/image/Kurt-smile.png"/>" alt="kurtSmille">
                <form class="form" action="/newTrick" method="post" novalidate>
                    <div class="formLabelInput">
                        <label for="titre">Titre du trick</label>
                        <input id="titre" name="titre" type="text" placeholder="Kickflip sur le rail du bowl" required>
                    </div>
                    <div class="formLabelInput">
                        <label for="description">Description</label>
                        <textarea id="description" name="description" placeholder="Décris ton trick, le spot, la difficulté, les conseils..." rows="6" required></textarea>
                    </div>
                    <div class="formLabelInput">
                        <label for="video-url">URL de la vidéo</label>
                        <input id="video-url" name="video-url" type="url" placeholder="https://youtube.com/michel?=..." required>
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="btn btnprimary" >Poster mon trick</button>
                        <a class="btn btnghost" href="./home.html">Annuler</a>
                    </div>
                </form>
            </section>
        </main>
        <%@include file="jspf/footer.jspf" %>
    </body>
</html>

