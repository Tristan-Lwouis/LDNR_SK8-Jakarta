<%@page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">

<head>
    <title>Home SK'8</title>
    <%@include file="jspf/headContent.jspf" %>
</head>

<body>
<%@include file="jspf/header.jspf" %>
<main class="auth-page">
    <h1>CoNneXiOn</h1>
    <section class="card">
        <img id="eye" src="<c:url value="/assets/image/eye.png"/>" alt="eye">
        <form class="form" action="#" method="post" novalidate>
            <div class="formLabelInput">
                <label for="email">Email</label>
                <input id="email" name="email" type="email" placeholder="tony-hawk@proskater.com" required>
            </div>
            <div class="formLabelInput">
                <label for="password">Mot de passe</label>
                <input id="password" name="password" type="password" placeholder="••••••••" required>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btnprimary">SE CONNECTER</button>
                <a class="btn btnghost" href="./singin.html">CRÉER UN COMPTE</a>
            </div>
        </form>
        <img src="" alt="">
    </section>
</main>
<%@include file="jspf/footer.jspf" %>
</body>