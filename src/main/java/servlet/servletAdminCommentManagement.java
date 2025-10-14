/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import services.CommentService;
import services.TrickService;

/**
 *
 * @author Alizee Ramiara
 */
@WebServlet(urlPatterns = "/admin/comment-management")
public class servletAdminCommentManagement extends HttpServlet {

    private static final String VIEW = "/WEB-INF/adminCommentManagement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        CommentService commentService = new CommentService();
        Collection<Comment> comments = commentService.list();
        req.setAttribute("comments", comments);

        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("validate".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
//                    int id = Integer.parseInt(idStr);
//                    CommentService commentService = new CommentService();
//                    commentService.delete(id); // supprime l'article en DB
                } catch (NumberFormatException e) {
                    // gérer l'erreur si id invalide
                    req.setAttribute("error", "Identifiant invalide");
                }
            }
        }

        if ("delete".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
                    int id = Integer.parseInt(idStr);
                    CommentService commentService = new CommentService();
                    commentService.delete(id); // supprime l'utilisateur en DB
                } catch (NumberFormatException e) {
                    req.setAttribute("error", "Identifiant invalide");
                }
            }
        }

        // Après suppression, rediriger vers la liste des articles
        resp.sendRedirect(req.getContextPath() + "/admin"); // recharge la page admin

    }

}
