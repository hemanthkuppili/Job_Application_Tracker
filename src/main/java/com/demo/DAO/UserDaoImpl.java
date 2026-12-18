package com.demo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.User;
import com.demo.utility.DBConnection;

public class UserDaoImpl implements UserDao {

    @Override
    public boolean register(User user) throws SQLException {
        String role = (user.getRole() == null || user.getRole().trim().isEmpty())
                ? "USER"
                : user.getRole().trim();

        String sql = "INSERT INTO users (fullname, email, password, contact, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getFullname());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getContact());
            ps.setString(5, role);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public User findByEmail(String email) throws SQLException {
        if (email == null || email.trim().isEmpty()) {
            return null;
        }

        String sql = "SELECT id, fullname, email, password, contact, role FROM users WHERE LOWER(TRIM(email)) = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email.trim().toLowerCase());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapUser(rs, true);
            }
        }
    }

    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT id, fullname, email, contact, role FROM users ORDER BY id ASC";
        List<User> users = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(mapUser(rs, false));
            }
        }

        return users;
    }

    private User mapUser(ResultSet rs, boolean includePassword) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setFullname(rs.getString("fullname"));
        user.setEmail(rs.getString("email"));
        if (includePassword) {
            user.setPassword(rs.getString("password"));
        }
        user.setContact(rs.getString("contact"));
        user.setRole(rs.getString("role"));
        return user;
    }
}