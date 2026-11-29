package com.campusmarket.controller;

import com.campusmarket.dao.ProductDAO;
import com.campusmarket.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** FR-08: admin dashboard - review users and approve, reject or remove listings. Protected by AuthFilter. */
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("users", new UserDAO().getAll());
            request.setAttribute("products", new ProductDAO().getAll());
            request.getRequestDispatcher("/WEB-INF/views/admin.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("productId"));
        String action = request.getParameter("action");
        try {
            ProductDAO dao = new ProductDAO();
            if (action.equals("approve")) {
                dao.updateStatus(id, "AVAILABLE");
            } else if (action.equals("reject")) {
                dao.updateStatus(id, "REJECTED");
            } else if (action.equals("remove")) {
                dao.delete(id);
            }
            response.sendRedirect("admin");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
