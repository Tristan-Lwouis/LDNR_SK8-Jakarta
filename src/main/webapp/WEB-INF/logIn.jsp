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
        <form class="form" action="<c:url value="/public/logIn"/>" method="post">
            <div class="formLabelInput">
                <label for="email">Email</label>
                <input id="email" name="email" type="text" placeholder="tony-hawk@proskater.com">
                <span class="form-help">${requestScope.checker.errors.email}</span>
                <span class="form-help">${requestScope.checker.errors.statusSkater}</span>
            </div>
            <div class="formLabelInput">
                <label for="password">Mot de passe</label>
                <input id="password" name="password" type="password" placeholder="••••••••">
                <span class="form-help">${requestScope.checker.errors.password}</span>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btnprimary">SE CONNECTER</button>
                <button type="reset" class="btn btnghost">ANNULER</button>
            </div>
        </form>
    </section>
</main>
<%@include file="jspf/footer.jspf" %>
</body>