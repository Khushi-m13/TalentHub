package com.talenthub.controller;

import com.talenthub.entity.Job;
import com.talenthub.service.JobService;
import com.talenthub.service.RecruiterService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/job")
public class JobController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final JobService jobService = new JobService();
    private final RecruiterService recruiterService = new RecruiterService();

    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{
        HttpSession session=request.getSession(false);
        if(session==null || !"Recruiter".equalsIgnoreCase(String.valueOf(session.getAttribute("role")))){response.sendRedirect(request.getContextPath()+"/login.jsp?error=Recruiter+login+required");return;}
        try{
            int recruiterId=toInt(session.getAttribute("recruiterId"));
            if(recruiterId<=0) recruiterId=recruiterService.getRecruiterIdByUserId(toInt(session.getAttribute("userId")));
            if(recruiterId<=0){response.sendRedirect(request.getContextPath()+"/recruiter/postJob.jsp?error=Recruiter+profile+not+found");return;}
            String title=trim(request.getParameter("jobTitle")), desc=trim(request.getParameter("description")), loc=trim(request.getParameter("location"));
            if(title.isEmpty()||desc.isEmpty()||loc.isEmpty()){response.sendRedirect(request.getContextPath()+"/recruiter/postJob.jsp?error=Please+fill+all+fields");return;}
            double salary=Double.parseDouble(request.getParameter("salary")); int exp=Integer.parseInt(request.getParameter("experienceRequired"));
            if(salary<0||exp<0)throw new NumberFormatException();
            Job job=new Job(); job.setRecruiterId(recruiterId);job.setJobTitle(title);job.setDescription(desc);job.setLocation(loc);job.setSalary(salary);job.setExperienceRequired(exp);
            if(jobService.saveJob(job)) response.sendRedirect(request.getContextPath()+"/recruiter?action=dashboard&posted=1");
            else response.sendRedirect(request.getContextPath()+"/recruiter/postJob.jsp?error=Job+could+not+be+posted");
        }catch(NumberFormatException e){response.sendRedirect(request.getContextPath()+"/recruiter/postJob.jsp?error=Salary+and+experience+must+be+valid+numbers");}
        catch(Exception e){e.printStackTrace();response.sendRedirect(request.getContextPath()+"/recruiter/postJob.jsp?error=Database+error+while+posting+job");}
    }
    private static int toInt(Object o){try{return Integer.parseInt(String.valueOf(o));}catch(Exception e){return -1;}}
    private static String trim(String s){return s==null?"":s.trim();}
}
