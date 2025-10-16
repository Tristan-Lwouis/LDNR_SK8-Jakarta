/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Skater;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import checkers.SignUpChecker;
import services.SkaterService;

/**
 *
 * @author stag
 */
@WebServlet(urlPatterns = "/public/signup")
public class servletSignUp extends HttpServlet{

    private static final String VIEW = "/WEB-INF/signup.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }

     @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Utiliser le SignUpChecker
        var checker = new SignUpChecker(req);
        checker.checkForm();

        // Envoyer les résultats à la vue
        req.setAttribute("data", checker.getData());
        req.setAttribute("errors", checker.getErrors());

        if (checker.getErrors().isEmpty()) {
            // Si pas d'erreurs, enregistrer en DB

            Skater skater= new Skater();
            var pseudo=req.getParameter("pseudo");
            var email=req.getParameter("email");
            var password=req.getParameter("password");

            skater.setPseudo(pseudo);
            skater.setEmail(email);
            skater.setPassword(password);
            skater.setStatusSkater(0);  //valeur par defaut
            skater.setImageUrl("https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Fstatic.vecteezy.com%2Fsystem%2Fresources%2Fpreviews%2F021%2F986%2F108%2Fnon_2x%2Fbroken-skateboard-flat-vector.jpg&f=1&nofb=1&ipt=c2122fc9463c55fb0ba5c27b7db6f2a0ed2d9a735a54e663f5391cf23ad58a7e"); // avatar par défaut

            //Les mettre en BDD
            SkaterService skaterService=new SkaterService();
            skaterService.create(skater);

            //skaterService.persist(skater);


            req.setAttribute("success", "✅ Données enregistrées avec succès !");

        }
        //acceder au context depuis la servlet (sans accès hors la servlet)
        /*this.getServletContext()
                .getRequestDispatcher("/WEB-INF/signup.jsp")
                .forward(req, resp);*/

        this.getServletContext().getRequestDispatcher(VIEW).forward(req, resp);

    }
}



