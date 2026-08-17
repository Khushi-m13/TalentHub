package com.talenthub.controller;

import com.talenthub.entity.Job;
import com.talenthub.service.ApplicationService;
import com.talenthub.service.JobService;
import com.talenthub.service.RecruiterService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/recruiter")
public class RecruiterController extends HttpServlet {
    private static final long serialVersionUID=1L;
    private final RecruiterService recruiterService=new RecruiterService();
    private final JobService jobService=new JobService();
    private final ApplicationService applicationService=new ApplicationService();
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        HttpSession s=req.getSession(false); if(s==null||s.getAttribute("userId")==null||!"Recruiter".equalsIgnoreCase(String.valueOf(s.getAttribute("role")))){res.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        int uid=(Integer)s.getAttribute("userId"); int rid=recruiterService.getRecruiterIdByUserId(uid); if(rid>0)s.setAttribute("recruiterId",rid);
        String action=req.getParameter("action"); if(action==null)action="dashboard";
        if("logout".equals(action)){s.invalidate();res.sendRedirect(req.getContextPath()+"/login.jsp?logout=1");return;}
        if("dashboard".equals(action)){
            req.setAttribute("jobs",jobService.getJobsByRecruiter(rid));
            req.setAttribute("applicationCount",applicationService.getApplicationsByRecruiter(rid).size());
            req.getRequestDispatcher("/recruiter/dashboard.jsp").forward(req,res);
        } else if("postJob".equals(action)){req.getRequestDispatcher("/recruiter/postJob.jsp").forward(req,res);}
        else if("applications".equals(action)){req.setAttribute("applications",applicationService.getApplicationsByRecruiter(rid));req.getRequestDispatcher("/recruiter/applications.jsp").forward(req,res);}
        else if("manageJobs".equals(action)){req.setAttribute("jobs",jobService.getJobsByRecruiter(rid));req.getRequestDispatcher("/recruiter/manageJobs.jsp").forward(req,res);}
        else res.sendRedirect(req.getContextPath()+"/recruiter?action=dashboard");
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res)throws IOException{
        HttpSession s=req.getSession(false);if(s==null){res.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        int rid=Integer.parseInt(String.valueOf(s.getAttribute("recruiterId")));String action=req.getParameter("action");
        if("deleteJob".equals(action)){int id=Integer.parseInt(req.getParameter("jobId"));jobService.deleteJob(id);res.sendRedirect(req.getContextPath()+"/recruiter?action=manageJobs");return;}
        if("updateApplication".equals(action)){int id=Integer.parseInt(req.getParameter("applicationId"));applicationService.updateStatus(id,req.getParameter("status"));res.sendRedirect(req.getContextPath()+"/recruiter?action=applications");return;}
        res.sendRedirect(req.getContextPath()+"/recruiter?action=dashboard");
    }
}
