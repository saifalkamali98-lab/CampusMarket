package com.campusmarket.controller;

import com.campusmarket.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** FR-01: create a new student account. */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String fullName = request.getParameter("fullName");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // server-side validation
        String error = null;
        if (fullName.isBlank() || username.isBlank() || email.isBlank()) {
            error = "All fields are required";
        } else if (password.length() < 6) {
            error = "Password must be at least 6 characters";
        }
        try {
            if (error == null && !new UserDAO().register(username, email, fullName, password)) {
                error = "Username or email already exists";
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
        } else {
            request.setAttribute("message", "Account created. Please sign in.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}
