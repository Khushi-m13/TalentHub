package com.talenthub.entity;

public class Recruiter {

    private int recruiterId;
    private int userId;
    private String companyName;
    private String designation;

    public Recruiter() {
    }

    public Recruiter(int recruiterId, int userId,
                      String companyName, String designation) {

        this.recruiterId = recruiterId;
        this.userId = userId;
        this.companyName = companyName;
        this.designation = designation;
    }

    public int getRecruiterId() {
        return recruiterId;
    }

    public void setRecruiterId(int recruiterId) {
        this.recruiterId = recruiterId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}