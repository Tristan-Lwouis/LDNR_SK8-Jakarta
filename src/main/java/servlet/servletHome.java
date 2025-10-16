package servlet;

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

        try {
            ArrayList<Trick> monthTrick = ServiceFactory.getTrickService().getMonthTricks();
            /*todo : initialiser un hashmap (sans doublon ?) de tous les id_trick et pour chacun d'entre eux comptabiliser les true et false
            *  -> A faire dans voteService avec une fonction qui prend la monthTrick en entrée */
        // Ajout dans la requête pour que la JSP puisse l'utiliser
            req.setAttribute("monthTrick", monthTrick);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }
}
