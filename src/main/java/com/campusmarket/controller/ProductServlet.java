package com.campusmarket.controller;

import com.campusmarket.dao.ProductDAO;
import com.campusmarket.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * FR-02: browse listings and view details (products?id=5).
 * FR-03: search by keyword and filter by category (products?q=java&category=1).
 */
@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            ProductDAO dao = new ProductDAO();
            String id = request.getParameter("id");
            if (id != null) {
                Product product = dao.getById(Integer.parseInt(id));
                if (product == null) {
                    response.sendError(404);
                    return;
                }
                request.setAttribute("product", product);
                request.getRequestDispatcher("/WEB-INF/views/product.jsp").forward(request, response);
                return;
            }
            String q = request.getParameter("q");
            String category = request.getParameter("category");
            int categoryId = (category == null || category.isEmpty()) ? 0 : Integer.parseInt(category);

            request.setAttribute("products", dao.search(q, categoryId));
            request.setAttribute("categories", dao.getCategories());
            request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
