<%-- 
    Document   : adminSkaters
    Created on : 13 oct. 2025, 13:18:44
    Author     : Alizee Ramiara
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Administration - Skaters</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>
    <body>
        <%@include file="jspf/header.jspf" %>
        <main>
            <a class="btn btnghost" href="/SK8/admin/video-management">Tricks</a>
            <a class="btn btnghost" href="/SK8/admin/comment-management">Commentaires</a>
            <a class="btn btnghost" href="/SK8/admin/profile-management">Skaters</a>
            <h1>Liste des utilisateurs désactivés:</h1>
            <table border="1" cellpadding="5" cellspacing="0">
                <thead>
                    <tr>
                        <th>Pseudo</th>
                        <th>Mail</th>
                        <th>Ré-activer</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${requestScope.skaters}" var="skater">
                        <c:if test="${skater.statusSkater == 1 && skater.id_skater != 1}">
                        <tr>
                            <td>${skater.pseudo}</td>
                            <td>${skater.email}</td>
                            <td>
                                <form action="<c:url value="/admin/profile-management"/>" method="post">
                                    <input type="hidden" id="id" name="id" value="${skater.id_skater}">
                                    <input type="hidden" name="action" value="reactivate">
                                    <button class="btn btnghost" type="submit">Ré-activer</button>
                                </form>
                            </td>
                        </tr>
                        </c:if>
                    </c:forEach>
                </tbody>
            </table>
        <h1>Liste des utilisateurs:</h1>
            <table border="1" cellpadding="5" cellspacing="0">
                <thead>
                    <tr>
                        <th>Pseudo</th>
                        <th>Mail</th>
                        <th>Désactiver</th>
                        <th>Supprimer</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${requestScope.skaters}" var="skater">
                        <--<!-- j'affiche tout les skateurs actifs sauf l'admin -->
                        <c:if test="${skater.statusSkater == 0 && skater.id_skater != 1}"> 
                            <tr>
                                <td>${skater.pseudo}</td>
                                <td>${skater.email}</td>
                                <td>
                                    <form action="<c:url value="/admin/profile-management"/>" method="post">
                                        <input type="hidden" id="id" name="id" value="${skater.id_skater}">
                                        <input type="hidden" name="action" value="desactivate">
                                        <button class="btn btnghost" type="submit">Désactiver</button>
                                    </form>
                                </td>
                                <td>
                                    <form action="<c:url value="/admin/profile-management"/>" method="post">
                                        <input type="hidden" id="id" name="id" value="${skater.id_skater}">
                                        <input type="hidden" name="action" value="delete">
                                        <button class="btn btnghost" type="submit">Supprimer</button>
                                    </form>
                                </td>
                            </tr>
                        </c:if>
                    </c:forEach>
                </tbody>
            </table>
        </main>
        <%@include file="jspf/footer.jspf" %>
    </body>
</html>
