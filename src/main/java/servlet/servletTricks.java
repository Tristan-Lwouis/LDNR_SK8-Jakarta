/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import checkers.SignUpChecker;
import entities.Comment;
import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import services.CommentService;
import services.ServiceFactory;
import services.SkaterService;
import services.TrickService;

/**
 *
 * @author stag
 */

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/public/tricks")
public class servletTricks extends HttpServlet{

     private static final String VIEW = "/WEB-INF/tricks.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long idTrick = 3; // fijamos el trick que queremos probar test avec celui là tant que pas de lien home
//faire l'affichage sur home et quand c'est fait décommenter la prochaine ligne et commenter le idTrick=2

        //convertir une String en int
//        int id = Integer.parseInt(req.getParameter("id"));

        //invoquer les services
        TrickService trickService = ServiceFactory.getTrickService();
        CommentService commentService = ServiceFactory.getCommentService();

        //mettre les données dans le nouveau trick
        Trick myTrick = trickService.read(idTrick);

        //récupération de la liste des commentaires via une méthode spécifiquement créée dans le service
        var comments = commentService.listByTrick(idTrick);

        //passer le nouveau trick et la liste des comments à la JSP
        req.setAttribute("trick", myTrick);
        req.setAttribute("comments", comments);

        //appel de la vue
        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("report".equals(action)) {
            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
                    int id = Integer.parseInt(idStr);

                    CommentService commentService = new CommentService();
                    Comment comment = commentService.getCommentById(id);
                    if (comment != null) {
                        comment.setStatusCom(1); // on met le statut à 1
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
        // Après suppression, rediriger vers la liste des articles
        resp.sendRedirect(req.getContextPath() + "/public/tricks"); // recharge la page du trick
    }
}