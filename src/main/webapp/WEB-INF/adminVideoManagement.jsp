<%-- 
    Document   : adminTricks
    Created on : 13 oct. 2025, 13:15:05
    Author     : Alizee Ramiara
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <title>Administration - Tricks</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>
    <body>
        <%@include file="jspf/header.jspf" %>
        <main>
        <a class="btn btnghost" href="/SK8/admin/video-management">Tricks</a>
        <a class="btn btnghost" href="/SK8/admin/comment-management">Commentaires</a>
        <a class="btn btnghost" href="/SK8/admin/profile-management">Skaters</a>
        <h1>Liste des vidéos postées:</h1>
            <table border="1" cellpadding="5" cellspacing="0">
                <thead>
                    <tr>
                        <th>Titre</th>
                        <th>Pseudo</th>
                        <th>Date de publication</th>
                        <th>Supprimer</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${requestScope.tricks}" var="trick">
                        <tr>
                            <td>${trick.title}</td>
                            <td>${skaterMap[trick.id_skater]}</td>
                            <td>${trick.creationDate}</td>
                            <td>
                                <form action="<c:url value="/admin/video-management"/>" method="post">
                                    <input type="hidden" id="id" name="id" value="${trick.id_trick}">
                                    <button class="btn btnghost" type="submit">Supprimer</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </main>
        <%@include file="jspf/footer.jspf" %>
    </body>
</html>
