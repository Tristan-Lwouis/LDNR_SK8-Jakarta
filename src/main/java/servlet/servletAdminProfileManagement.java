/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Skater;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import services.CommentService;
import services.SkaterService;

/**
 *
 * @author Alizee Ramiara
 */
@WebServlet(urlPatterns = "/admin/profile-management")
public class servletAdminProfileManagement extends HttpServlet {

    private static final String VIEW = "/WEB-INF/adminProfileManagement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        SkaterService skaterService = new SkaterService();
        Collection<Skater> skaters = skaterService.list();
        req.setAttribute("skaters", skaters);

        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("reactivate".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
                    int id = Integer.parseInt(idStr);

                    SkaterService skaterService = new SkaterService();
                    Skater skater = skaterService.getSkaterById(id);
                    if (skater != null) {
                        skater.setStatusSkater(0); // on met le statut à 1 pour "désactivé"
                        skaterService.persist(skater); // on met à jour dans la base
                    } else {
                        req.setAttribute("error", "Commentaire non trouvé");
                    }

                } catch (NumberFormatException e) {
                    // gérer l'erreur si id invalide
                    req.setAttribute("error", "Identifiant invalide");
                }
            }
        }

        if ("desactivate".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
                    int id = Integer.parseInt(idStr);

                    SkaterService skaterService = new SkaterService();

                    Skater skater = skaterService.getSkaterById(id);
                    if (skater != null) {
                        skater.setStatusSkater(1); // on met le statut à 1 pour "désactivé"
                        skaterService.persist(skater); // on met à jour dans la base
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

                    SkaterService skaterService = new SkaterService();
                    CommentService commentService = new CommentService();
                    Skater skater = skaterService.getSkaterById(id);
                    if (skater != null) {
                        skater.setStatusSkater(2); // on met le statut à 2 pour "supprimé"

                        // récupère tous les commentaires liés à ce skater
                        List<Comment> comments = commentService.readCommentsBySkater(id);
                        // met à jour le contenu de chaque commentaires
                        for (Comment c : comments) {
                            c.setContent("Commentaire supprimé, c’est ce qui arrive aux lourds !");
                            commentService.persist(c); // update le com
                        }

                        skaterService.persist(skater); // on met à jour dans la base
                    } else {
                        req.setAttribute("error", "Commentaire non trouvé");
                    }

                } catch (NumberFormatException e) {
                    // gérer l'erreur si id invalide
                    req.setAttribute("error", "Identifiant invalide");
                }
            }
        }
        resp.sendRedirect(req.getContextPath() + "/admin/profile-management");
    }

}
