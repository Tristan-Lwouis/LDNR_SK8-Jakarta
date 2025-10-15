/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import services.CommentService;
import services.SkaterService;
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

        SkaterService skaterService = new SkaterService();
        CommentService commentService = new CommentService();

        Collection<Skater> skaters = skaterService.list();
        Collection<Comment> comments = commentService.list();

        Map<Long, String> skaterMapPseudo = new HashMap<>();
        for (Skater s : skaters) {
            skaterMapPseudo.put(s.getId_skater(), s.getPseudo());
        }

        Map<Long, String> skaterMapEmail = new HashMap<>();
        for (Skater s : skaters) {
            skaterMapEmail.put(s.getId_skater(), s.getEmail());
        }

        req.setAttribute("comments", comments);
        req.setAttribute("skaterMapPseudo", skaterMapPseudo);
        req.setAttribute("skaterMapEmail", skaterMapEmail);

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
                    int id = Integer.parseInt(idStr);

                    CommentService commentService = new CommentService();
                    Comment comment = commentService.getCommentById(id);
                    if (comment != null) {
                        comment.setStatusCom(2); // on met le statut à 2
                        commentService.persist(comment); // on met à jour dans la base
                    } else {
                        req.setAttribute("error", "Commentaire non trouvé");
                    }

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
                    commentService.delete(id); // supprime la video en DB
                } catch (NumberFormatException e) {
                    // gérer l'erreur si id invalide
                    req.setAttribute("error", "Identifiant invalide");
                }
        }

        // Après suppression, rediriger vers la liste des articles
        resp.sendRedirect(req.getContextPath() + "/admin/comment-management"); // recharge la page admin

        }
    }

}
