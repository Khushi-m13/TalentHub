package com.talenthub.entity;
public class Application {
    private int applicationId,candidateId,jobId; private String applicationStatus;
    private String candidateName,candidateEmail,jobTitle,location;
    public Application(){}
    public Application(int applicationId,int candidateId,int jobId,String applicationStatus){this.applicationId=applicationId;this.candidateId=candidateId;this.jobId=jobId;this.applicationStatus=applicationStatus;}
    public int getApplicationId(){return applicationId;} public void setApplicationId(int v){applicationId=v;}
    public int getCandidateId(){return candidateId;} public void setCandidateId(int v){candidateId=v;}
    public int getJobId(){return jobId;} public void setJobId(int v){jobId=v;}
    public String getApplicationStatus(){return applicationStatus;} public void setApplicationStatus(String v){applicationStatus=v;}
    public String getCandidateName(){return candidateName;} public void setCandidateName(String v){candidateName=v;}
    public String getCandidateEmail(){return candidateEmail;} public void setCandidateEmail(String v){candidateEmail=v;}
    public String getJobTitle(){return jobTitle;} public void setJobTitle(String v){jobTitle=v;}
    public String getLocation(){return location;} public void setLocation(String v){location=v;}
}
