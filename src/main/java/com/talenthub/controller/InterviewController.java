package com.talenthub.controller;
import com.talenthub.entity.Interview;import com.talenthub.service.InterviewService;import com.talenthub.service.ApplicationService;
import javax.servlet.ServletException;import javax.servlet.annotation.WebServlet;import javax.servlet.http.*;import java.io.IOException;
@WebServlet("/interview") public class InterviewController extends HttpServlet{
 private static final long serialVersionUID=1L; private final InterviewService service=new InterviewService();
 @Override protected void doPost(HttpServletRequest r,HttpServletResponse p)throws ServletException,IOException{HttpSession s=r.getSession(false);if(s==null||!"Recruiter".equalsIgnoreCase(String.valueOf(s.getAttribute("role")))){p.sendRedirect(r.getContextPath()+"/login.jsp");return;}try{Interview i=new Interview();i.setApplicationId(Integer.parseInt(r.getParameter("applicationId")));i.setInterviewDate(r.getParameter("interviewDate"));i.setInterviewTime(r.getParameter("interviewTime"));if(service.saveInterview(i))p.sendRedirect(r.getContextPath()+"/recruiter?action=applications&scheduled=1");else p.sendRedirect(r.getContextPath()+"/recruiter?action=applications&error=interview");}catch(Exception e){e.printStackTrace();p.sendRedirect(r.getContextPath()+"/recruiter?action=applications&error=interview");}}
}
