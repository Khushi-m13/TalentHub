package com.talenthub.entity;

public class Candidate {

    private int candidateId;
    private int userId;
    private String phone;
    private String address;
    private String collegeName;
    private String degree;
    private String specialization;
    private int graduationYear;

    public Candidate() {
    }

    public Candidate(int candidateId, int userId, String phone,
                     String address, String collegeName,
                     String degree, String specialization,
                     int graduationYear) {

        this.candidateId = candidateId;
        this.userId = userId;
        this.phone = phone;
        this.address = address;
        this.collegeName = collegeName;
        this.degree = degree;
        this.specialization = specialization;
        this.graduationYear = graduationYear;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(int candidateId) {
        this.candidateId = candidateId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }
}