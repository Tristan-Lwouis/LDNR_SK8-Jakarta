package servlet;

import entities.Skater;
import services.ServiceFactory;
import services.TrickService;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(urlPatterns = "/public/home")
public class servletHome extends HttpServlet {
    
    private static final String VIEW = "/WEB-INF/home.jsp";
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Passage par le doGet de HOME");

        var session = req.getSession();
        var skater = (Skater) session.getAttribute("skater");

        try {
            ArrayList<Trick> monthTrick = ServiceFactory.getTrickService().getMonthTricks();
            ServiceFactory.getVoteService().attachVotesToTricks(monthTrick);
            ServiceFactory.getVoteService().attachAlreadyVoted(monthTrick);
            /*todo : initialiser un hashmap (sans doublon ?) de tous les id_trick et pour chacun d'entre eux comptabiliser les true et false
            *  -> A faire dans voteService avec une fonction qui prend la monthTrick en entrée */
        // Ajout dans la requête pour que la JSP puisse l'utiliser
//            for (Trick trick : monthTrick) {
//                trick.checkVote()
//            }
            req.setAttribute("monthTrick", monthTrick);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // Vérification du vote par l'user en session :
        /* todo :
            * 1- Recuperer l'user en session
            * 2- faire un checker qui regarde si l'user en session a déja voté
            * 2.1 - Si oui le boutton n'est pas cliquable et la valeur voté est mise en surbrillance
         */

        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }

    @Override
    protected  void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Passage par le doPost de HOME");
        /* todo :
            * 0- Si le bouton est cliquable alors l'utilisateur n'a pas voté
            * 1- Ajouter un vote dans la table vote en fonction du bouton cliqué soit 0 soit 1
        */

        var session = req.getSession();

        String vote = req.getParameter("vote");
        long trick_id = Long.parseLong(req.getParameter("trick_id"));
        var skater = (Skater) session.getAttribute("skater");

        if ("upvote".equals(vote)) {
            try {
                ServiceFactory.getVoteService().create(trick_id, skater.getId(), true);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else if ("downvote".equals(vote)) {
            try {
                ServiceFactory.getVoteService().create(trick_id, skater.getId(), false);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        this.getServletContext()
                .getRequestDispatcher(req.getContextPath() + "/")
                .forward(req,resp);
    }
}
