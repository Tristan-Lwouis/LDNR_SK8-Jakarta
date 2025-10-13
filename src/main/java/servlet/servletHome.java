package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = "/public/home")
public class servletHome extends HttpServlet {
    
    private static final String VIEW = "/WEB-INF/home.jsp";
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        var user = (DTOUser) req.getSession().getAttribute("user");
//        req.setAttribute("articles", ServiceFactory.getArticleService().listByAuthor(user.getId()));
//        req.setAttribute("comments", ServiceFactory.getCommentService().listByAuthor(user.getId()));
        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }
}
