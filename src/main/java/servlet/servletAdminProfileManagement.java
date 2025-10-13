/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Skater;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import services.CommentService;
import services.SkaterService;

/**
 *
 * @author Alizee Ramiara
 */
@WebServlet(urlPatterns = "/admin/profile-management")
public class servletAdminProfileManagement extends HttpServlet {

    private static final String VIEW = "/WEB-INF/adminProfileManagement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        SkaterService skaterService = new SkaterService();
        Collection<Skater> skaters = skaterService.list();
        req.setAttribute("skaters", skaters);

        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    }

}
