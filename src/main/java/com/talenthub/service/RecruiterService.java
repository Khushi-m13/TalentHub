package com.talenthub.service;

import com.talenthub.dao.RecruiterDAO;
import com.talenthub.entity.Recruiter;

public class RecruiterService {

    private RecruiterDAO recruiterDAO;

    public RecruiterService() {
        recruiterDAO = new RecruiterDAO();
    }

    // Save recruiter
    public boolean addRecruiter(Recruiter recruiter) {
        return recruiterDAO.saveRecruiter(recruiter);
    }

    // Get recruiter ID using logged-in user's ID
    public int getRecruiterIdByUserId(int userId) {
        return recruiterDAO.getRecruiterIdByUserId(userId);
    }

    // Get recruiter by user ID
    public Recruiter getRecruiterByUserId(int userId) {
        return recruiterDAO.getRecruiterByUserId(userId);
    }
}