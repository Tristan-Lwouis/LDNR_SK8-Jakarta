/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author Auriane Mignon
 */
@WebServlet(urlPatterns = "/profil/newTrick")
public class servletNewTrick extends HttpServlet {

    private static final String VIEW = "/WEB-INF/newTrick.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        //Afficher la vue
        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

}
