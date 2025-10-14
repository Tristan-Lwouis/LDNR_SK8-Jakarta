/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package middlewares;

import entities.Skater;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author Alizee Ramiara
 */
@WebFilter(urlPatterns = {"/admin/profile-management", "/admin/comment-management", "/admin/video-management"})
public class ShouldBeAdmin implements Filter {

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        var req = (HttpServletRequest) sr;
        var resp = (HttpServletResponse) sr1;

        // quand pas connecté:
        var session = req.getSession(false);
        // Vérifie si l'utilisateur est connecté
        if (session == null || session.getAttribute("skater") == null) {
            resp.sendRedirect(req.getContextPath() + "/public/logIn");
            return;
        }

        // quand connécté:
        Skater skater = (Skater) session.getAttribute("skater");
        // Vérifie si c'est pas l'admin (!=1)
        if (skater.getId() != 1) {
            resp.sendRedirect(req.getContextPath() + "/public/logIn");
            return;
        }

        // chaine de filtres
        fc.doFilter(sr, sr1);
    }
}
