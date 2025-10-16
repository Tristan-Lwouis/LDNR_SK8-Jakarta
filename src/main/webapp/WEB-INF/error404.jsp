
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
        <h1 id="P404">404</h1>
        <div>
            <img class="GIF" src="<c:url value="/assets/image/404.gif"/>" alt="404 Not Found">
            <h2 id="T404" >VoUs Etes PeRdU dAns LiMbes De l'inTerWeb...</h2>
            <a id="B404" class="btn btnprimary" href="/SK8">RETOUR A LA MAISON</a>
        </div>
    </main>
<%@include file="jspf/footer.jspf" %>
</body>
