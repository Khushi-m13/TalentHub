package com.talenthub.service;

import com.talenthub.dao.CandidateDAO;
import com.talenthub.entity.Candidate;

import java.util.List;

public class CandidateService {

    private CandidateDAO candidateDAO = new CandidateDAO();

    public boolean saveCandidate(Candidate candidate) {
        return candidateDAO.saveCandidate(candidate);
    }

    public Candidate getCandidateById(int id) {
        return candidateDAO.getCandidateById(id);
    }

    public Candidate getCandidateByUserId(int userId) {
        return candidateDAO.getCandidateByUserId(userId);
    }

    public List<Candidate> getAllCandidates() {
        return candidateDAO.getAllCandidates();
    }

    public boolean updateCandidate(Candidate candidate) {
        return candidateDAO.updateCandidate(candidate);
    }

    public boolean deleteCandidate(int id) {
        return candidateDAO.deleteCandidate(id);
    }
}