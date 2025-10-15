/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import entities.Skater;
import entities.Trick;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import services.SkaterService;
import services.TrickService;

/**
 *
 * @author Alizee Ramiara
 */
@WebServlet(urlPatterns = "/admin/video-management")
public class servletAdminVideoManagement extends HttpServlet {

    private static final String VIEW = "/WEB-INF/adminVideoManagement.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        TrickService trickService = new TrickService();
        SkaterService skaterService = new SkaterService();

        Collection<Trick> tricks = trickService.list();
        Collection<Skater> skaters = skaterService.list();

        Map<Long, String> skaterMap = new HashMap<>();
        for (Skater s : skaters) {
            skaterMap.put(s.getId_skater(), s.getPseudo());
        }

        req.setAttribute("tricks", tricks);
        req.setAttribute("skaterMap", skaterMap);

        this.getServletContext()
                .getRequestDispatcher(VIEW)
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

            String idStr = req.getParameter("id");
            if (idStr != null) {
                try {
                    int id = Integer.parseInt(idStr);
                    TrickService trickService = new TrickService();
                    trickService.delete(id); // supprime la video en DB
                } catch (NumberFormatException e) {
                    // gérer l'erreur si id invalide
                    req.setAttribute("error", "Identifiant invalide");
                }
        }

        // Après suppression, rediriger vers la liste des articles
        resp.sendRedirect(req.getContextPath() + "/admin/video-management"); // recharge la page admin

    }
}
