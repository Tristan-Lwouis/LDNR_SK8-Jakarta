/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package middlewares;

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
 * @author Auriane Mignon
 */
@WebFilter(urlPatterns = {"/profile"})
public class ShouldBeConnected implements Filter {

    @Override
    public void doFilter(ServletRequest sr, ServletResponse sr1, FilterChain fc) throws IOException, ServletException {
        var req = (HttpServletRequest) sr;
        var resp = (HttpServletResponse) sr1;
        var session = req.getSession(false);
        if (session == null || session.getAttribute("skater") == null) {
            // Pas connecté = redirection vers /signin
            resp.sendRedirect(req.getContextPath() + "/public/logIn");
        } else {
            // Connecté = on laisse passer la requête
            fc.doFilter(sr, sr1);
        }
    }

}
