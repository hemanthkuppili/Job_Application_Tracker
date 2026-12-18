package com.demo.serivce;




import java.util.List;

import com.demo.model.JobApplication;
import com.demo.exceptions.JobApplicationException;

public interface JobApplicationService {

    boolean addApplication(JobApplication app)
            throws JobApplicationException;

    boolean updateApplication(JobApplication app)
            throws JobApplicationException;

    boolean deleteApplication(int id, int userId)
            throws JobApplicationException;

    boolean updateStatus(int id, String status, String remarks)
            throws JobApplicationException;

    JobApplication getApplicationById(int id)
            throws JobApplicationException;

    List<JobApplication> getUserApplications(int userId)
            throws JobApplicationException;

    List<JobApplication> getAllApplications()
            throws JobApplicationException;
}
