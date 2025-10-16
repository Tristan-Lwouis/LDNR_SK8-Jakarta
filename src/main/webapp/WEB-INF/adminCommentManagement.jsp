<%-- 
    Document   : adminComments
    Created on : 13 oct. 2025, 13:17:51
    Author     : Alizee Ramiara
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Administration - Commentaires</title>
        <%@include file="jspf/headContent.jspf" %>
    </head>
    <body>
        <%@include file="jspf/header.jspf" %>
        <main>
            <a class="btn btnghost" href="/SK8/admin/video-management">Tricks</a>
            <a class="btn btnghost" href="/SK8/admin/comment-management">Commentaires</a>
            <a class="btn btnghost" href="/SK8/admin/profile-management">Skaters</a>
            <h1>Commentaires signalés:</h1>
            <table border="1" cellpadding="5" cellspacing="0">
                <thead>
                    <tr>
                        <th>Pseudo</th>
                        <th>Mail</th>
                        <th>Contenu</th>
                        <th>Valider</th>
                        <th>Supprimer</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${requestScope.comments}" var="comment">
                        <c:if test="${comment.statusCom == 1}">
                        <tr>
                            <td>${skaterMapPseudo[comment.id_skater]}</td>
                            <td>${skaterMapEmail[comment.id_skater]}</td>
                            <td>${comment.content}</td>
                            <td>
                                <form action="<c:url value="/admin/comment-management"/>" method="post">
                                    <input type="hidden" id="id" name="id" value="${comment.id_comment}">
                                    <input type="hidden" name="action" value="validate">
                                    <button class="btn btnghost" type="submit">Valider</button>
                                </form>
                            </td>
                            <td>
                                <form action="<c:url value="/admin/comment-management"/>" method="post">
                                    <input type="hidden" id="id" name="id" value="${comment.id_comment}">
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
