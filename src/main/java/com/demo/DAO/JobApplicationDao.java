package com.demo.DAO;

import java.sql.SQLException;
import java.util.List;

import com.demo.model.JobApplication;

public interface JobApplicationDao {

    boolean add(JobApplication app) throws SQLException;

    boolean update(JobApplication app) throws SQLException;

    boolean delete(int id, int userId) throws SQLException;

    boolean updateStatus(int id, String status, String remarks) throws SQLException;

    JobApplication findById(int id) throws SQLException;

    List<JobApplication> findByUserId(int userId) throws SQLException;

    List<JobApplication> findAll() throws SQLException;

    boolean exists(int userId, String company, String jobTitle, int excludeId) throws SQLException;
}
