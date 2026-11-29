package com.campusmarket.dao;

import com.campusmarket.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;

/** Database operations for the USERS table. */
public class UserDAO {

    /** Returns the user if username + password are correct, otherwise null. */
    public User login(String username, String password) throws Exception {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (Connection con = DB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next() && BCrypt.checkpw(password, rs.getString("password_hash"))) {
                return toUser(rs);
            }
            return null;
        }
    }

    /** Creates a STUDENT account. The password is saved as a BCrypt hash. Returns false if username/email is taken. */
    public boolean register(String username, String email, String fullName, String password) throws Exception {
        try (Connection con = DB.getConnection()) {
            PreparedStatement check = con.prepareStatement("SELECT 1 FROM users WHERE username = ? OR email = ?");
            check.setString(1, username);
            check.setString(2, email);
            if (check.executeQuery().next()) {
                return false;
            }
            String hash = BCrypt.hashpw(password, BCrypt.gensalt());
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users (username, email, password_hash, full_name, role) VALUES (?, ?, ?, ?, 'STUDENT')");
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, hash);
            ps.setString(4, fullName);
            ps.executeUpdate();
            return true;
        }
    }

    public List<User> getAll() throws Exception {
        List<User> list = new ArrayList<>();
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM users ORDER BY user_id")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(toUser(rs));
            }
        }
        return list;
    }

    private User toUser(ResultSet rs) throws Exception {
        User u = new User();
        u.setId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setFullName(rs.getString("full_name"));
        u.setRole(rs.getString("role"));
        return u;
    }
}
