package com.campusmarket.controller;

import com.campusmarket.dao.ProductDAO;
import com.campusmarket.dao.RequestDAO;
import com.campusmarket.model.Product;
import com.campusmarket.model.PurchaseRequest;
import com.campusmarket.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * FR-05: buyer sends a purchase request or price offer and sees its status.
 * FR-06: seller accepts or rejects incoming requests.
 * FR-07: buyer proposes a campus meeting, seller confirms or rejects it.
 */
@WebServlet("/requests")
public class RequestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        try {
            RequestDAO dao = new RequestDAO();
            request.setAttribute("sent", dao.getByBuyer(user.getId()));        // I am the buyer
            request.setAttribute("received", dao.getBySeller(user.getId()));   // I am the seller
            request.getRequestDispatcher("/WEB-INF/views/requests.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        String action = request.getParameter("action");
        try {
            RequestDAO dao = new RequestDAO();

            if (action.equals("send")) {
                Product p = new ProductDAO().getById(Integer.parseInt(request.getParameter("productId")));
                if (p == null) {
                    response.sendError(404);
                    return;
                }
                // a student cannot request their own item, and the item must still be available
                if (p.getSellerId() == user.getId() || !p.getStatus().equals("AVAILABLE")) {
                    response.sendError(400, "You cannot request this item");
                    return;
                }
                String offer = request.getParameter("offeredPrice");
                BigDecimal offeredPrice = (offer == null || offer.isEmpty()) ? null : new BigDecimal(offer);
                if (offeredPrice != null && offeredPrice.compareTo(BigDecimal.ZERO) <= 0) {
                    response.sendError(400, "The offer must be greater than 0");
                    return;
                }
                dao.send(p.getId(), user.getId(), offeredPrice);
                response.sendRedirect("requests");
                return;
            }

            int requestId = Integer.parseInt(request.getParameter("requestId"));
            PurchaseRequest r = dao.getById(requestId);
            if (r == null) {
                response.sendError(404);
                return;
            }

            if (action.equals("accept") || action.equals("reject")) {           // seller only
                if (r.getSellerId() != user.getId()) {
                    response.sendError(403);
                    return;
                }
                dao.updateStatus(requestId, action.equals("accept") ? "ACCEPTED" : "REJECTED");

            } else if (action.equals("propose")) {                              // buyer only
                if (r.getBuyerId() != user.getId() || !r.getStatus().equals("ACCEPTED")) {
                    response.sendError(403);
                    return;
                }
                // the form sends "2026-12-01T11:00" -> convert to "2026-12-01 11:00:00"
                Timestamp time = Timestamp.valueOf(request.getParameter("time").replace("T", " ") + ":00");
                dao.proposeMeeting(requestId, request.getParameter("location"), time);

            } else if (action.equals("confirmMeeting") || action.equals("rejectMeeting")) {   // seller only
                if (r.getSellerId() != user.getId()) {
                    response.sendError(403);
                    return;
                }
                dao.updateMeetingStatus(requestId, action.equals("confirmMeeting") ? "CONFIRMED" : "REJECTED");
            }
            response.sendRedirect("requests");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
