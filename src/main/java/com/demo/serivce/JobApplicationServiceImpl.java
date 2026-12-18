package com.demo.serivce;

import java.sql.SQLException;
import java.util.List;

import com.demo.DAO.JobApplicationDao;
import com.demo.DAO.JobApplicationDaoImpl;
import com.demo.exceptions.DuplicateJobApplicationException;
import com.demo.exceptions.JobApplicationException;
import com.demo.exceptions.JobApplicationNotFoundException;
import com.demo.model.JobApplication;

public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationDao applicationDao = new JobApplicationDaoImpl();

    @Override
    public boolean addApplication(JobApplication app)
            throws JobApplicationException {

        validateRequiredFields(app);

        try {
            if (applicationDao.exists(app.getUserId(), app.getCompany(),
                    app.getJobTitle(), 0)) {
                throw new DuplicateJobApplicationException(
                        "You have already applied for this job");
            }

            return applicationDao.add(app);

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to add application", e);
        }
    }

    @Override
    public boolean updateApplication(JobApplication app)
            throws JobApplicationException {

        validateRequiredFields(app);

        try {
            JobApplication existing = applicationDao.findById(app.getId());

            if (existing == null || existing.getUserId() != app.getUserId()
                    || existing.getStatus() == null
                    || !"APPLIED".equalsIgnoreCase(existing.getStatus().trim())) {
                throw new JobApplicationNotFoundException(
                        "Application not found or cannot be edited");
            }

            if (applicationDao.exists(app.getUserId(), app.getCompany(),
                    app.getJobTitle(), app.getId())) {
                throw new DuplicateJobApplicationException(
                        "Duplicate job application");
            }

            return applicationDao.update(app);

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to update application", e);
        }
    }

    @Override
    public boolean deleteApplication(int id, int userId)
            throws JobApplicationException {

        try {
            JobApplication existing = applicationDao.findById(id);

            if (existing == null || existing.getUserId() != userId
                    || existing.getStatus() == null
                    || !"APPLIED".equalsIgnoreCase(existing.getStatus().trim())) {
                throw new JobApplicationNotFoundException(
                        "Application cannot be deleted");
            }

            return applicationDao.delete(id, userId);

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to delete application", e);
        }
    }

    @Override
    public boolean updateStatus(int id, String status, String remarks)
            throws JobApplicationException {

        String normalizedStatus = status == null ? "" : status.trim().toUpperCase();

        if (!"APPLIED".equals(normalizedStatus)
                && !"INTERVIEW".equals(normalizedStatus)
                && !"SELECTED".equals(normalizedStatus)
                && !"REJECTED".equals(normalizedStatus)) {
            throw new JobApplicationException("Invalid application status");
        }

        try {
            if (applicationDao.findById(id) == null) {
                throw new JobApplicationNotFoundException("Application not found");
            }

            return applicationDao.updateStatus(id, normalizedStatus, remarks);

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to update status", e);
        }
    }

    @Override
    public JobApplication getApplicationById(int id)
            throws JobApplicationException {

        try {
            JobApplication app = applicationDao.findById(id);

            if (app == null) {
                throw new JobApplicationNotFoundException("Application not found");
            }

            return app;

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to find application", e);
        }
    }

    @Override
    public List<JobApplication> getUserApplications(int userId)
            throws JobApplicationException {

        try {
            return applicationDao.findByUserId(userId);

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to retrieve applications", e);
        }
    }

    @Override
    public List<JobApplication> getAllApplications()
            throws JobApplicationException {

        try {
            return applicationDao.findAll();

        } catch (SQLException e) {
            throw new JobApplicationException("Unable to retrieve applications", e);
        }
    }

    private void validateRequiredFields(JobApplication app)
            throws JobApplicationException {

        if (app == null
                || app.getCompany() == null || app.getCompany().trim().isEmpty()
                || app.getJobTitle() == null || app.getJobTitle().trim().isEmpty()
                || app.getJobType() == null || app.getJobType().trim().isEmpty()) {
            throw new JobApplicationException("Please enter all required details");
        }
    }
}