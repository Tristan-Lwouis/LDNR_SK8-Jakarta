<%-- 
    Document   : signup
    Created on : 13 oct. 2025, 14:08:06
    Author     : stag
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <title>SignUp</title>
        <c:if test="${not empty success}">
            <meta http-equiv="refresh" content="4;<c:url value="/public/signup"/>">
        </c:if>
        <%@include file="jspf/headContent.jspf" %>
    </head>
    <body>
        <%@include file="jspf/header.jspf" %>
        <main class="auth-page">
            <h1>InScRiPtIon</h1>
            <section class="card">
                <img id="cross" src="<c:url value="/assets/image/Cross.png"/>" alt="cross">
                <img id="arrow" src="<c:url value="/assets/image/Arrow.png"/>" alt="arrow">

                <form class="form" action="<c:url value="/public/signup"/>" method="post">
                    <div class="formLabelInput">
                        <label for="pseudo">Pseudo</label>
                        <input id="pseudo" name="pseudo" type="text" placeholder="Ton blaze" value="<c:out value="${requestScope.data.pseudo}"/>">
                        <span class="form-help">${errors.pseudo}</span>
                    </div>
                    <div class="formLabelInput">
                        <label for="email">Email</label>
                        <input id="email" name="email" type="text" placeholder="tony-hawk@proskater.com" value="<c:out value="${requestScope.data.pseudo}"/>">
                        <span class="form-help">${errors.email}</span>
                    </div>
                    <div class="formLabelInput">
                        <label for="password">Mot de passe</label>
                        <input id="password" name="password" type="password" placeholder="••••••••" value="<c:out value="${requestScope.data.password}"/>">
                        <span class="form-help">${errors.password}</span>
                    </div>
                    <div class="formLabelInput">
                        <label for="confirm">Confirmer le mot de passe</label>
                        <input id="confirm" name="confirm" type="password" placeholder="••••••••" value="<c:out value="${requestScope.data.password}"/>">
                        <span class="form-help">${errors.confirm}</span>
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="btn btnprimary">Créer mon compte</button>
                        <button type="reset" class="btn btnprimary">Annuler</button>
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
