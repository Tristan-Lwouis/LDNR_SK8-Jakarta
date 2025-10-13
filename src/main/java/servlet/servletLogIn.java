package servlet;

import checkers.LogInChecker;
import entities.Skater;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = "/public/logIn")
public class servletLogIn extends HttpServlet {

    private static final String VIEW = "/WEB-INF/logIn.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Appel de la vue
        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        //todo : Création d'un checker de LogIn()
        var checker = new LogInChecker(req);
        var isFormOk = checker.checkForm();

        // récupérer ou créer la session
        var session = req.getSession();

        if (isFormOk) { // Formulaire accepté
            // Mettre l'utilisateur en session
            session.setAttribute("skater", checker.getFormData());
            System.out.println("Objet mis en session" + session.getAttribute("skater"));
            // S'il est admin le signaler. On pourra utiliser une table des rôles plus tard !
            if (checker.getFormData().getId().equals(1L)) {
                session.setAttribute("isAdmin", true);
            }
            // rediriger vers la page d'accueil
            resp.sendRedirect(req.getContextPath() + "/");
        } else { // Formulaire refusé.
            // Je supprime l'utilisateur de la session
            session.setAttribute("user", null);
            session.setAttribute("isAdmin", null);
            // Réafficher la vue en cas d'erreur
            // Associer tout ça à notre requête
            req.setAttribute("checker", checker);
            req.setAttribute("message", "Il y a des erreurs dans votre formulaire.");
            this.getServletContext()
                    .getRequestDispatcher(VIEW)
                    .forward(req, resp);
        }
    }
}
