package com.campusmarket.controller;

import com.campusmarket.dao.UserDAO;
import com.campusmarket.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** FR-01: sign in. Password is checked with BCrypt, then the user is saved in the session. */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            User user = new UserDAO().login(request.getParameter("username"), request.getParameter("password"));
            if (user == null) {
                request.setAttribute("error", "Wrong username or password");
                request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
                return;
            }
            request.getSession().setAttribute("user", user);
            response.sendRedirect(user.getRole().equals("ADMIN") ? "admin" : "products");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
