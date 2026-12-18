package com.demo.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.JobApplication;
import com.demo.utility.DBConnection;

public class JobApplicationDaoImpl implements JobApplicationDao {

    @Override
    public boolean add(JobApplication app) throws SQLException {
        String status = (app.getStatus() == null || app.getStatus().trim().isEmpty())
                ? "APPLIED"
                : app.getStatus().trim();
        String remarks = (app.getRemarks() == null) ? "" : app.getRemarks();

        String sql = "INSERT INTO job_applications "
                   + "(user_id, company, job_title, job_type, description, status, remarks) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, app.getUserId());
            ps.setString(2, app.getCompany());
            ps.setString(3, app.getJobTitle());
            ps.setString(4, app.getJobType());
            ps.setString(5, app.getDescription());
            ps.setString(6, status);
            ps.setString(7, remarks);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean update(JobApplication app) throws SQLException {
        String sql = "UPDATE job_applications "
                   + "SET company = ?, job_title = ?, job_type = ?, description = ?, remarks = ? "
                   + "WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, app.getCompany());
            ps.setString(2, app.getJobTitle());
            ps.setString(3, app.getJobType());
            ps.setString(4, app.getDescription());
            ps.setString(5, app.getRemarks() == null ? "" : app.getRemarks());
            ps.setInt(6, app.getId());
            ps.setInt(7, app.getUserId());

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean delete(int id, int userId) throws SQLException {
        String sql = "DELETE FROM job_applications WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, userId);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean updateStatus(int id, String status, String remarks) throws SQLException {
        String sql = "UPDATE job_applications SET status = ?, remarks = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, remarks == null ? "" : remarks);
            ps.setInt(3, id);

            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public JobApplication findById(int id) throws SQLException {
        String sql = "SELECT * FROM job_applications WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapJobApplication(rs);
            }
        }
    }

    @Override
    public List<JobApplication> findByUserId(int userId) throws SQLException {
        List<JobApplication> list = new ArrayList<>();
        String sql = "SELECT * FROM job_applications WHERE user_id = ? ORDER BY created_at DESC, id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapJobApplication(rs));
                }
            }
        }

        return list;
    }

    @Override
    public List<JobApplication> findAll() throws SQLException {
        List<JobApplication> list = new ArrayList<>();
        String sql = "SELECT * FROM job_applications ORDER BY created_at DESC, id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapJobApplication(rs));
            }
        }

        return list;
    }

    @Override
    public boolean exists(int userId, String company, String jobTitle, int excludeId) throws SQLException {
        String sql = "SELECT 1 FROM job_applications "
                   + "WHERE user_id = ? AND LOWER(TRIM(company)) = LOWER(TRIM(?)) "
                   + "AND LOWER(TRIM(job_title)) = LOWER(TRIM(?)) AND id <> ? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, company);
            ps.setString(3, jobTitle);
            ps.setInt(4, excludeId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private JobApplication mapJobApplication(ResultSet rs) throws SQLException {
        JobApplication app = new JobApplication();
        app.setId(rs.getInt("id"));
        app.setUserId(rs.getInt("user_id"));
        app.setCompany(rs.getString("company"));
        app.setJobTitle(rs.getString("job_title"));
        app.setJobType(rs.getString("job_type"));
        app.setDescription(rs.getString("description"));
        app.setStatus(rs.getString("status"));
        app.setRemarks(rs.getString("remarks"));
        app.setCreatedAt(rs.getTimestamp("created_at"));
        return app;
    }
}