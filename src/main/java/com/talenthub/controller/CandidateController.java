package com.talenthub.controller;

import com.talenthub.entity.Candidate;
import com.talenthub.service.CandidateService;
import com.talenthub.service.JobService;
import com.talenthub.service.ApplicationService;
import com.talenthub.service.InterviewService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/candidate")
public class CandidateController extends HttpServlet {
    private static final long serialVersionUID=1L;
    private final CandidateService candidateService=new CandidateService();
    private final JobService jobService=new JobService();
    private final ApplicationService applicationService=new ApplicationService();
    private final InterviewService interviewService=new InterviewService();

    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        HttpSession s=req.getSession(false);
        if(s==null||s.getAttribute("userId")==null||!"Candidate".equalsIgnoreCase(String.valueOf(s.getAttribute("role")))){res.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        int uid=(Integer)s.getAttribute("userId"); String action=req.getParameter("action"); if(action==null)action="dashboard";
        if("logout".equals(action)){s.invalidate();res.sendRedirect(req.getContextPath()+"/login.jsp?logout=1");return;}
        Candidate c=candidateService.getCandidateByUserId(uid); req.setAttribute("candidate",c);
        if("dashboard".equals(action)){req.setAttribute("jobCount",jobService.getAllJobs().size());req.setAttribute("applicationCount",applicationService.getApplicationsByCandidate(c==null?-1:c.getCandidateId()).size());req.getRequestDispatcher("/candidate/dashboard.jsp").forward(req,res);}
        else if("profile".equals(action)){req.getRequestDispatcher("/candidate/profile.jsp").forward(req,res);}
        else if("jobs".equals(action)){req.setAttribute("jobs",jobService.getAllJobs());req.getRequestDispatcher("/candidate/jobs.jsp").forward(req,res);}
        else if("applications".equals(action)){req.setAttribute("applications",applicationService.getApplicationsByCandidate(c==null?-1:c.getCandidateId()));req.getRequestDispatcher("/candidate/applications.jsp").forward(req,res);}
        else if("interviews".equals(action)){req.setAttribute("interviews",interviewService.getByCandidate(c==null?-1:c.getCandidateId()));req.getRequestDispatcher("/candidate/interviews.jsp").forward(req,res);}
        else res.sendRedirect(req.getContextPath()+"/candidate?action=dashboard");
    }
    @Override protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
        HttpSession s=req.getSession(false); if(s==null||s.getAttribute("userId")==null){res.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        int uid=(Integer)s.getAttribute("userId"); String action=req.getParameter("action");
        if("saveProfile".equals(action)){
            Candidate c=candidateService.getCandidateByUserId(uid); if(c==null){c=new Candidate();c.setUserId(uid);}
            c.setPhone(req.getParameter("phone"));c.setAddress(req.getParameter("address"));c.setCollegeName(req.getParameter("collegeName"));c.setDegree(req.getParameter("degree"));c.setSpecialization(req.getParameter("specialization"));
            try{c.setGraduationYear(Integer.parseInt(req.getParameter("graduationYear")));}catch(Exception e){c.setGraduationYear(0);}
            boolean ok=c.getCandidateId()>0?candidateService.updateCandidate(c):candidateService.saveCandidate(c);
            res.sendRedirect(req.getContextPath()+"/candidate?action=profile&"+(ok?"success=1":"error=1")); return;
        }
        if("apply".equals(action)){
            Candidate c=candidateService.getCandidateByUserId(uid); if(c==null){res.sendRedirect(req.getContextPath()+"/candidate?action=profile&error=complete+profile+first");return;}
            int jobId=Integer.parseInt(req.getParameter("jobId")); boolean ok=applicationService.apply(c.getCandidateId(),jobId); res.sendRedirect(req.getContextPath()+"/candidate?action=jobs&"+(ok?"applied=1":"error=already+applied+or+failed")); return;
        }
        res.sendRedirect(req.getContextPath()+"/candidate?action=dashboard");
    }
}
