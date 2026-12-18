package com.demo.serivce;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.Base64;

import com.demo.DAO.UserDao;
import com.demo.DAO.UserDaoImpl;
import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.JobApplicationException;
import com.demo.model.User;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public boolean register(User user) throws JobApplicationException {

        if (user == null
                || user.getFullname() == null || user.getFullname().trim().isEmpty()
                || user.getEmail() == null || user.getEmail().trim().isEmpty()
                || user.getPassword() == null || user.getPassword().length() < 8
                || user.getContact() == null || user.getContact().trim().isEmpty()) {

            throw new JobApplicationException("Please enter valid details");
        }

        String normalizedEmail = user.getEmail().trim().toLowerCase();

        try {
            if (userDao.findByEmail(normalizedEmail) != null) {
                throw new DuplicateEmailException("Email already registered");
            }

            user.setFullname(user.getFullname().trim());
            user.setEmail(normalizedEmail);
            user.setContact(user.getContact().trim());
            user.setPassword(hashPassword(user.getPassword()));

            if (user.getRole() == null || user.getRole().trim().isEmpty()) {
                user.setRole("USER");
            }

            return userDao.register(user);

        } catch (SQLException e) {
            throw new JobApplicationException("Registration failed", e);
        }
    }

    @Override
    public User login(String email, String password) throws JobApplicationException {

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String normalizedEmail = email.trim().toLowerCase();

        try {
            User user = userDao.findByEmail(normalizedEmail);

            if (user == null || !verifyPassword(password, user.getPassword())) {
                throw new InvalidCredentialsException("Invalid email or password");
            }

            return user;

        } catch (SQLException e) {
            throw new JobApplicationException("Login failed", e);
        }
    }

    private boolean verifyPassword(String password, String storedHash) {
        if (password == null || storedHash == null || storedHash.isEmpty()) {
            return false;
        }

        String computedHash = hashPassword(password);
        return MessageDigest.isEqual(
                computedHash.getBytes(StandardCharsets.UTF_8),
                storedHash.getBytes(StandardCharsets.UTF_8));
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hashed);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Password hashing failed", e);
        }
    }
}