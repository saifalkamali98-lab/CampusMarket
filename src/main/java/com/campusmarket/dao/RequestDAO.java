package com.campusmarket.dao;

import com.campusmarket.model.PurchaseRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/** Database operations for PURCHASE_REQUESTS and MEETING_ARRANGEMENTS. */
public class RequestDAO {

    private static final String SELECT =
            "SELECT r.*, p.title, p.price, p.seller_id, b.full_name AS buyer_name, s.full_name AS seller_name, "
            + "m.proposed_location, m.proposed_time, m.meeting_status "
            + "FROM purchase_requests r "
            + "JOIN products p ON r.product_id = p.product_id "
            + "JOIN users b ON r.buyer_id = b.user_id "
            + "JOIN users s ON p.seller_id = s.user_id "
            + "LEFT JOIN meeting_arrangements m ON m.request_id = r.request_id ";

    /** Buyer sends a request. offeredPrice = null means "buy at the listed price". */
    public void send(int productId, int buyerId, BigDecimal offeredPrice) throws Exception {
        String sql = "INSERT INTO purchase_requests (product_id, buyer_id, offered_price, request_status) VALUES (?, ?, ?, 'PENDING')";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ps.setInt(2, buyerId);
            if (offeredPrice == null) {
                ps.setNull(3, Types.DECIMAL);
            } else {
                ps.setBigDecimal(3, offeredPrice);
            }
            ps.executeUpdate();
        }
    }

    public PurchaseRequest getById(int id) throws Exception {
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(SELECT + "WHERE r.request_id = ?")) {
            ps.setInt(1, id);
            List<PurchaseRequest> list = toList(ps.executeQuery());
            return list.isEmpty() ? null : list.get(0);
        }
    }

    /** Requests the user SENT (as a buyer). */
    public List<PurchaseRequest> getByBuyer(int buyerId) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT + "WHERE r.buyer_id = ? ORDER BY r.request_date DESC")) {
            ps.setInt(1, buyerId);
            return toList(ps.executeQuery());
        }
    }

    /** Requests the user RECEIVED on their listings (as a seller). */
    public List<PurchaseRequest> getBySeller(int sellerId) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT + "WHERE p.seller_id = ? ORDER BY r.request_date DESC")) {
            ps.setInt(1, sellerId);
            return toList(ps.executeQuery());
        }
    }

    /** Seller accepts or rejects: status = ACCEPTED or REJECTED. */
    public void updateStatus(int id, String status) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE purchase_requests SET request_status = ? WHERE request_id = ?")) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    /** Buyer proposes a meeting. A new proposal replaces the old one. */
    public void proposeMeeting(int requestId, String location, Timestamp time) throws Exception {
        try (Connection con = DB.getConnection()) {
            PreparedStatement del = con.prepareStatement("DELETE FROM meeting_arrangements WHERE request_id = ?");
            del.setInt(1, requestId);
            del.executeUpdate();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO meeting_arrangements (request_id, proposed_location, proposed_time, meeting_status) "
                    + "VALUES (?, ?, ?, 'PROPOSED')");
            ps.setInt(1, requestId);
            ps.setString(2, location);
            ps.setTimestamp(3, time);
            ps.executeUpdate();
        }
    }

    /** Seller confirms or rejects the meeting: status = CONFIRMED or REJECTED. */
    public void updateMeetingStatus(int requestId, String status) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE meeting_arrangements SET meeting_status = ? WHERE request_id = ?")) {
            ps.setString(1, status);
            ps.setInt(2, requestId);
            ps.executeUpdate();
        }
    }

    private List<PurchaseRequest> toList(ResultSet rs) throws Exception {
        List<PurchaseRequest> list = new ArrayList<>();
        while (rs.next()) {
            PurchaseRequest r = new PurchaseRequest();
            r.setId(rs.getInt("request_id"));
            r.setProductId(rs.getInt("product_id"));
            r.setProductTitle(rs.getString("title"));
            r.setProductPrice(rs.getBigDecimal("price"));
            r.setBuyerId(rs.getInt("buyer_id"));
            r.setBuyerName(rs.getString("buyer_name"));
            r.setSellerId(rs.getInt("seller_id"));
            r.setSellerName(rs.getString("seller_name"));
            r.setOfferedPrice(rs.getBigDecimal("offered_price"));
            r.setStatus(rs.getString("request_status"));
            r.setRequestDate(rs.getString("request_date"));
            r.setMeetingLocation(rs.getString("proposed_location"));
            r.setMeetingTime(rs.getString("proposed_time"));
            r.setMeetingStatus(rs.getString("meeting_status"));
            list.add(r);
        }
        return list;
    }
}
