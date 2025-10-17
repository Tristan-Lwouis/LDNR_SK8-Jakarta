package servlet;

import checkers.ProfileChecker;
import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import services.ServiceFactory;
import services.SkaterService;

@WebServlet(urlPatterns = "/profile")
public class servletProfil extends HttpServlet{

    private static final String VIEW = "/WEB-INF/profile.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {

            //Récupérer la session
            var session = req.getSession();
            var skater = (Skater) session.getAttribute("skater");

            //récupérer le service skater
            var skaterService = ServiceFactory.getSkaterService();

            //récupérer l'ID du user en session
            long skaterID = skaterService.read(skater.getEmail()).getId();

            //rechercher dans un tableau de tricks ceux correspondant au skater en session
            ArrayList<Trick> myTricks = ServiceFactory.getTrickService().getListTricksBySkaterId(skaterID);

            // Ajout dans la requête pour que la JSP puisse l'utiliser
            req.setAttribute("myTrick", myTricks);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //Afficher la vue
        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("Entre dans le doPost servlet profil");
        //pour la désactivation du compte
        String btnDesactivate = req.getParameter("btnDesactivate");

        System.out.println("Tjrs dans le doPost servlet profil");

        if ("desactivateValue".equals(btnDesactivate)) {

            System.out.println("xxxxxxxxxxx");

            var skaterService = ServiceFactory.getSkaterService();
            //Récupérer la session et le skater en session
            var session = req.getSession();
            var skater = (Skater) session.getAttribute("skater");

            //changer le status du skater en session pour le mettre en désactiver
            System.out.println("Avant setStatus" + skater);
            skater.setStatusSkater(1);
            System.out.println("Apres setStatus" + skater);

            //Les mettre en BDD grâce à un Service
            System.out.println("Le skater a été update en BDD" + skater);
            skaterService.update(skater);

            //message
            req.setAttribute("message", "Votre status a bien été mis à jour.");
            System.out.println("status à jour");

            // invalider la session et rediriger vers la page profile
            session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/");

        }

        //pour le changement de mdp
        String formMdpChange = req.getParameter("formMdpChange");

        if ("mdpChange".equals(formMdpChange)) {

            //creer un checker
            var checker = new ProfileChecker(req);
            var isFormOk = checker.checkForm();

            if (isFormOk) { // Formulaire accepté

                //Récupérer les données intéressantes pour modifier le skater du formulaire (cad le nouveau pwd)
                var newPassword = req.getParameter("new-password");

                //Créer un Service pour le skater
                var skaterService = ServiceFactory.getSkaterService();

                //Récupérer la session et le skater en session
                var session = req.getSession();
                var skater = (Skater) session.getAttribute("skater");

                //changer le mdp du skater en session
                skater.setPassword(newPassword);

                //Les mettre en BDD grâce à un Service
                System.out.println("Le skater a été update en BDD" + skater);
                skaterService.update(skater);

                //message
                req.setAttribute("success", "✅ Votre mot de passe a bien été mis à jour !");
                System.out.println("mdp mis à jour");

                // r&afficher la page profile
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
}
