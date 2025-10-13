/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Comment;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import services.CommentService;
import services.TrickService;

/**
 *
 * @author Alizee Ramiara
 */
@WebServlet(urlPatterns = "/admin/comment-management")
public class servletAdminCommentManagement extends HttpServlet {

    private static final String VIEW = "/WEB-INF/adminCommentManagement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        CommentService commentService = new CommentService();
        Collection<Comment> comments = commentService.list();
        req.setAttribute("comments", comments);

        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    }

}
