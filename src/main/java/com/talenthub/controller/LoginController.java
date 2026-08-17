package com.talenthub.controller;

import com.talenthub.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = trim(request.getParameter("email"));
        String password = request.getParameter("password");
        if (email.isEmpty() || password == null || password.isEmpty()) {
            go(request, response, "/login.jsp?error=Please+enter+email+and+password"); return;
        }

        String sql = "SELECT user_id,full_name,email,role FROM users WHERE email=? AND password=?";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email); ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) { go(request,response,"/login.jsp?error=Invalid+email+or+password"); return; }
                int userId = rs.getInt("user_id");
                String role = rs.getString("role");

                HttpSession session = request.getSession(true);
                session.setAttribute("userId", userId);
                session.setAttribute("fullName", rs.getString("full_name"));
                session.setAttribute("email", rs.getString("email"));
                session.setAttribute("role", role);

                if ("Candidate".equalsIgnoreCase(role)) {
                    int candidateId = findCandidateId(con, userId);
                    if (candidateId <= 0) {
                        // Repairs legacy accounts created before profile creation was fixed.
                        candidateId = createCandidateProfile(con, userId);
                    }
                    session.setAttribute("candidateId", candidateId);
                    go(request,response,"/candidate?action=dashboard"); return;
                }

                if ("Recruiter".equalsIgnoreCase(role)) {
                    int recruiterId = findRecruiterId(con, userId);
                    if (recruiterId <= 0) {
                        recruiterId = createRecruiterProfile(con, userId);
                    }
                    session.setAttribute("recruiterId", recruiterId);
                    try (PreparedStatement rps = con.prepareStatement(
                            "SELECT company_name,designation FROM recruiter WHERE recruiter_id=?")) {
                        rps.setInt(1,recruiterId);
                        try (ResultSet rrs=rps.executeQuery()) {
                            if (rrs.next()) {
                                session.setAttribute("companyName", rrs.getString("company_name"));
                                session.setAttribute("designation", rrs.getString("designation"));
                            }
                        }
                    }
                    go(request,response,"/recruiter?action=dashboard"); return;
                }
                session.invalidate();
                go(request,response,"/login.jsp?error=Invalid+user+role");
            }
        } catch (Exception e) {
            e.printStackTrace();
            go(request,response,"/login.jsp?error=Database+error.+Check+Tomcat+console");
        }
    }

    private int findCandidateId(Connection con,int userId)throws SQLException{
        try(PreparedStatement ps=con.prepareStatement("SELECT candidate_id FROM candidate WHERE user_id=?")){ps.setInt(1,userId);try(ResultSet rs=ps.executeQuery()){return rs.next()?rs.getInt(1):-1;}}
    }
    private int createCandidateProfile(Connection con,int userId)throws SQLException{
        try(PreparedStatement ps=con.prepareStatement("INSERT INTO candidate(user_id,phone,address,college_name,degree,specialization,graduation_year) VALUES(?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,userId);ps.setString(2,"");ps.setString(3,"");ps.setString(4,"");ps.setString(5,"");ps.setString(6,"");ps.setInt(7,0);ps.executeUpdate();
            try(ResultSet rs=ps.getGeneratedKeys()){if(rs.next())return rs.getInt(1);} }
        throw new SQLException("Could not create candidate profile");
    }
    private int findRecruiterId(Connection con,int userId)throws SQLException{
        try(PreparedStatement ps=con.prepareStatement("SELECT recruiter_id FROM recruiter WHERE user_id=?")){ps.setInt(1,userId);try(ResultSet rs=ps.executeQuery()){return rs.next()?rs.getInt(1):-1;}}
    }
    private int createRecruiterProfile(Connection con,int userId)throws SQLException{
        try(PreparedStatement ps=con.prepareStatement("INSERT INTO recruiter(user_id,company_name,designation) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,userId);ps.setString(2,"TalentHub Technologies");ps.setString(3,"HR Recruiter");ps.executeUpdate();
            try(ResultSet rs=ps.getGeneratedKeys()){if(rs.next())return rs.getInt(1);} }
        throw new SQLException("Could not create recruiter profile");
    }
    @Override protected void doGet(HttpServletRequest request,HttpServletResponse response)throws IOException{response.sendRedirect(request.getContextPath()+"/login.jsp");}
    private static String trim(String s){return s==null?"":s.trim();}
    private static void go(HttpServletRequest req,HttpServletResponse res,String path)throws IOException{res.sendRedirect(req.getContextPath()+path);}
}
