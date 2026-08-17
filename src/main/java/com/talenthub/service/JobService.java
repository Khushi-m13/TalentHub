package com.talenthub.service;

import com.talenthub.dao.JobDAO;
import com.talenthub.entity.Job;

import java.util.List;

public class JobService {

    private JobDAO jobDAO;

    public JobService() {
        jobDAO = new JobDAO();
    }

    // Save / add a new job
    public boolean saveJob(Job job) {
        return jobDAO.saveJob(job);
    }

    // Add new job
    public boolean addJob(Job job) {
        return jobDAO.saveJob(job);
    }

    public List<Job> getJobsByRecruiter(int recruiterId) {
        return jobDAO.getJobsByRecruiter(recruiterId);
    }

    // Get job by ID
    public Job getJobById(int jobId) {
        return jobDAO.getJobById(jobId);
    }

    // Get all jobs
    public List<Job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

    // Update job
    public boolean updateJob(Job job) {
        return jobDAO.updateJob(job);
    }

    // Delete job
    public boolean deleteJob(int jobId) {
        return jobDAO.deleteJob(jobId);
    }
}
