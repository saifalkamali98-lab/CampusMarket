package com.campusmarket.dao;

import com.campusmarket.model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Database operations for the PRODUCTS and CATEGORIES tables. */
public class ProductDAO {

    private static final String SELECT =
            "SELECT p.*, u.full_name, c.category_name FROM products p "
            + "JOIN users u ON p.seller_id = u.user_id "
            + "JOIN categories c ON p.category_id = c.category_id ";

    /** Browse + search: AVAILABLE listings, filtered by keyword and category (0 = all categories). */
    public List<Product> search(String keyword, int categoryId) throws Exception {
        String sql = SELECT + "WHERE p.status = 'AVAILABLE' AND p.title LIKE ? AND (? = 0 OR p.category_id = ?) "
                + "ORDER BY p.created_at DESC";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + (keyword == null ? "" : keyword) + "%");
            ps.setInt(2, categoryId);
            ps.setInt(3, categoryId);
            return toList(ps.executeQuery());
        }
    }

    public Product getById(int id) throws Exception {
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(SELECT + "WHERE p.product_id = ?")) {
            ps.setInt(1, id);
            List<Product> list = toList(ps.executeQuery());
            return list.isEmpty() ? null : list.get(0);
        }
    }

    public List<Product> getBySeller(int sellerId) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT + "WHERE p.seller_id = ? ORDER BY p.created_at DESC")) {
            ps.setInt(1, sellerId);
            return toList(ps.executeQuery());
        }
    }

    public List<Product> getAll() throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT + "ORDER BY p.status, p.created_at DESC")) {
            return toList(ps.executeQuery());
        }
    }

    /** New listings start as PENDING until the admin approves them. */
    public void add(Product p) throws Exception {
        String sql = "INSERT INTO products (seller_id, category_id, title, description, price, item_condition, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, 'PENDING')";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getSellerId());
            ps.setInt(2, p.getCategoryId());
            ps.setString(3, p.getTitle());
            ps.setString(4, p.getDescription());
            ps.setBigDecimal(5, p.getPrice());
            ps.setString(6, p.getItemCondition());
            ps.executeUpdate();
        }
    }

    public void update(Product p) throws Exception {
        String sql = "UPDATE products SET category_id = ?, title = ?, description = ?, price = ?, item_condition = ? "
                + "WHERE product_id = ?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getCategoryId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getDescription());
            ps.setBigDecimal(4, p.getPrice());
            ps.setString(5, p.getItemCondition());
            ps.setInt(6, p.getId());
            ps.executeUpdate();
        }
    }

    public void updateStatus(int id, String status) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE products SET status = ? WHERE product_id = ?")) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE product_id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /** All categories as id -> name (used in the drop-down lists). */
    public Map<Integer, String> getCategories() throws Exception {
        Map<Integer, String> map = new LinkedHashMap<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM categories ORDER BY category_name")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                map.put(rs.getInt("category_id"), rs.getString("category_name"));
            }
        }
        return map;
    }

    private List<Product> toList(ResultSet rs) throws Exception {
        List<Product> list = new ArrayList<>();
        while (rs.next()) {
            Product p = new Product();
            p.setId(rs.getInt("product_id"));
            p.setSellerId(rs.getInt("seller_id"));
            p.setSellerName(rs.getString("full_name"));
            p.setCategoryId(rs.getInt("category_id"));
            p.setCategoryName(rs.getString("category_name"));
            p.setTitle(rs.getString("title"));
            p.setDescription(rs.getString("description"));
            p.setPrice(rs.getBigDecimal("price"));
            p.setItemCondition(rs.getString("item_condition"));
            p.setStatus(rs.getString("status"));
            list.add(p);
        }
        return list;
    }
}
