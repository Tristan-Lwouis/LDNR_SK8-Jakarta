/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import checkers.newTrickChecker;
import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import services.ServiceFactory;

/**
 *
 * @author Auriane Mignon
 */
@WebServlet(urlPatterns = "/profile/newTrick")
public class servletNewTrick extends HttpServlet {

    private static final String VIEW = "/WEB-INF/newTrick.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Afficher la vue
        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Entrée dans le DOPOST new trick !");
        //creer un checker
        var checker = new newTrickChecker(req);
        var isFormOk = checker.checkForm();

        if (isFormOk) { // Formulaire accepté

            //Récupérer les données du formulaire
            var title = req.getParameter("titre");
            var description = req.getParameter("description");
            var video_url = req.getParameter("video-url");

            //Créer un Service pour le skater
            var skaterService = ServiceFactory.getSkaterService();

            //Récupérer la session
            var session = req.getSession();
            var skater = (Skater) session.getAttribute("skater");

            //récupérer l'ID du user en session
            long skaterID = skaterService.read(skater.getEmail()).getId();

            //Les mettre dans un entity Trick
            var trick = new Trick();
            trick.setTitle(title);
            trick.setDescription(description);
            trick.setVideoUrl(video_url);
            trick.setId_skater(skaterID);

            //Les mettre en BDD grâce à un Service
            var trickService = ServiceFactory.getTrickService();
            System.out.println("Le trick envoyé en BDD" + trick);
            trickService.create(trick);

            //message
            req.setAttribute("success", "✅ Votre trick a bien été créé !");
            System.out.println("trick créé");

            // réafficher la vue de la page de trick
            this.getServletContext()
                    .getRequestDispatcher(VIEW)
                    .forward(req, resp);

        } else { // Formulaire refusé.
            System.out.println("formulaire a été refusé");
            // Réafficher la vue en cas d'erreur
            // Associer tout ça à notre requête
            req.setAttribute("checker", checker);

            //Erreurs dans le formulaire
            req.setAttribute("message", "Il y a des erreurs dans votre formulaire.");
            this.getServletContext()
                    .getRequestDispatcher(VIEW)
                    .forward(req, resp);
        }
    }


}
