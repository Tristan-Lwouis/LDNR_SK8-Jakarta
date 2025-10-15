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
import java.util.List;
import services.CommentService;
import services.SkaterService;
import services.TrickService;

/**
 *
 * @author stag
 */


@WebServlet(urlPatterns = "/public/tricks")
public class servletTricks extends HttpServlet{
    
     private static final String VIEW = "/WEB-INF/tricks.jsp";
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
long idTrick = 2; // fijamos el trick que queremos probar

        TrickService trickService = new TrickService();
        CommentService commentService = new CommentService();

        Trick trick = trickService.read(idTrick);
        /*List<Comment> comments = commentService.readByTrickId(idTrick);

        req.setAttribute("trick", trick);
        req.setAttribute("comments", comments);*/

        
        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }
    
    
}