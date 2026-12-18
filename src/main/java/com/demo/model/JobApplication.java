package com.demo.model;

import java.sql.Timestamp;

public class JobApplication {

    private int id;
    private int userId;
    private String company;
    private String jobTitle;
    private String jobType;
    private String description;
    private String status;
    private String remarks;
    private Timestamp createdAt;

    public JobApplication() {
    }

    public JobApplication(int userId, String company, String jobTitle,
                          String jobType, String description) {
    	super();
        this.userId = userId;
        this.company = company;
        this.jobTitle = jobTitle;
        this.jobType = jobType;
        this.description = description;
        this.status = "APPLIED";
        this.remarks = "";
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

   
}