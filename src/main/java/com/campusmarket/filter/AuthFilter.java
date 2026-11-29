package com.campusmarket.filter;

import com.campusmarket.model.User;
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
 * Protects the pages that need a login.
 * - Not logged in  -> sent to the login page.
 * - /admin by a non-admin -> 403 Forbidden.
 */
@WebFilter(urlPatterns = {"/myListings", "/requests", "/admin"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        if (request.getServletPath().equals("/admin") && !user.getRole().equals("ADMIN")) {
            response.sendError(403, "Admins only");
            return;
        }
        chain.doFilter(req, res);
    }
}
