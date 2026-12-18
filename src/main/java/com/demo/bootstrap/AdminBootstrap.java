package com.demo.bootstrap;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Base64;

import com.demo.utility.DBConnection;

public class AdminBootstrap {

    public static void main(String[] args) throws Exception {

        String name = "Administrator";
        String email = "admin@gmail.com";
        String rawPassword = "Admin@123";
        String hashedPassword = hashPassword(rawPassword);

        String sql = "INSERT INTO users (fullname, email, password, contact, role) "
                   + "VALUES (?, ?, ?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE "
                   + "fullname = VALUES(fullname), "
                   + "password = VALUES(password), "
                   + "contact = VALUES(contact), "
                   + "role = VALUES(role)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, hashedPassword);
            ps.setString(4, "9999999999");
            ps.setString(5, "ADMIN");

            ps.executeUpdate();

            System.out.println("Admin account ready!");
            System.out.println("Email: " + email);
            System.out.println("Password: " + rawPassword);
        }
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Password hashing failed", e);
        }
    }
}