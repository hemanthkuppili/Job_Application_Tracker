package com.demo.DAO;

import java.sql.SQLException;
import java.util.List;

import com.demo.model.User;

public interface UserDao {

    boolean register(User user) throws SQLException;

    User findByEmail(String email) throws SQLException;

    List<User> findAll() throws SQLException;
}