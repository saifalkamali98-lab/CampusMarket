package com.campusmarket.controller;

import com.campusmarket.dao.ProductDAO;
import com.campusmarket.model.Product;
import com.campusmarket.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

/** FR-04: the seller adds, edits, deletes their own listings and changes availability. */
@WebServlet("/myListings")
public class ListingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        try {
            ProductDAO dao = new ProductDAO();
            String edit = request.getParameter("edit");          // myListings?edit=5 fills the form
            if (edit != null) {
                Product p = dao.getById(Integer.parseInt(edit));
                if (p != null && p.getSellerId() == user.getId()) {      // only your own listing
                    request.setAttribute("editProduct", p);
                }
            }
            request.setAttribute("listings", dao.getBySeller(user.getId()));
            request.setAttribute("categories", dao.getCategories());
            request.getRequestDispatcher("/WEB-INF/views/myListings.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        String action = request.getParameter("action");
        try {
            ProductDAO dao = new ProductDAO();

            if (action.equals("add")) {
                Product p = readForm(request, user);
                if (p == null) {
                    response.sendError(400, "Please fill all fields and enter a price greater than 0");
                    return;
                }
                dao.add(p);
            } else {
                // edit / delete / status: only the owner may change the listing
                int id = Integer.parseInt(request.getParameter("id"));
                Product existing = dao.getById(id);
                if (existing == null || existing.getSellerId() != user.getId()) {
                    response.sendError(403, "Not your listing");
                    return;
                }
                if (action.equals("update")) {
                    Product p = readForm(request, user);
                    if (p == null) {
                        response.sendError(400, "Please fill all fields and enter a price greater than 0");
                        return;
                    }
                    p.setId(id);
                    dao.update(p);
                } else if (action.equals("delete")) {
                    dao.delete(id);
                } else if (action.equals("status")) {
                    String status = request.getParameter("status");
                    if (status.equals("AVAILABLE") || status.equals("SOLD")) {   // only these two are allowed
                        dao.updateStatus(id, status);
                    }
                }
            }
            response.sendRedirect("myListings");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    /** Reads the form. Returns null if a field is empty or the price is not a number greater than 0. */
    private Product readForm(HttpServletRequest request, User user) {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        BigDecimal price;
        try {
            price = new BigDecimal(request.getParameter("price"));
        } catch (Exception e) {
            return null;
        }
        if (title == null || title.isBlank() || description == null || description.isBlank()
                || price.compareTo(BigDecimal.ZERO) <= 0) {
            return null;
        }
        Product p = new Product();
        p.setSellerId(user.getId());
        p.setTitle(title.trim());
        p.setDescription(description.trim());
        p.setPrice(price);
        p.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
        p.setItemCondition(request.getParameter("itemCondition"));
        return p;
    }
}
