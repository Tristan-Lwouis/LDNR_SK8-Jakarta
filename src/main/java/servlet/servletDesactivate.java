/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import services.CommentService;
import services.ServiceFactory;
import services.SkaterService;
import services.TrickService;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author stag
 */

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/public/desactivate")
public class servletDesactivate extends HttpServlet{

     private static final String VIEW = "/WEB-INF/desactivate.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //appel de la vue
        this.getServletContext()
            .getRequestDispatcher(VIEW)
            .forward(req, resp);
    }
}
