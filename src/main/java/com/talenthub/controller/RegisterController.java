package com.talenthub.controller;

import com.talenthub.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;

@WebServlet("/register")
public class RegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email"));
        String password = request.getParameter("password");
        String role = trim(request.getParameter("role"));

        if (isBlank(fullName) || isBlank(email) || isBlank(password) || isBlank(role)) {
            redirect(response, request, "/register.jsp?error=Please+fill+all+required+fields");
            return;
        }
        if (!"Candidate".equalsIgnoreCase(role) && !"Recruiter".equalsIgnoreCase(role)) {
            redirect(response, request, "/register.jsp?error=Invalid+role");
            return;
        }

        String companyName = trim(request.getParameter("companyName"));
        String designation = trim(request.getParameter("designation"));
        if (isBlank(companyName)) companyName = "TalentHub Technologies";
        if (isBlank(designation)) designation = "HR Recruiter";

        try (Connection con = DBUtil.getConnection()) {
            con.setAutoCommit(false);
            try {
                int userId;
                String userSql = "INSERT INTO users(full_name,email,password,role) VALUES(?,?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, fullName);
                    ps.setString(2, email);
                    ps.setString(3, password);
                    ps.setString(4, normalizeRole(role));
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("Could not obtain generated user_id");
                        userId = keys.getInt(1);
                    }
                }

                if ("Candidate".equalsIgnoreCase(role)) {
                    String sql = "INSERT INTO candidate(user_id,phone,address,college_name,degree,specialization,graduation_year) VALUES(?,?,?,?,?,?,?)";
                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setInt(1, userId);
                        ps.setString(2, nullToEmpty(request.getParameter("phone")));
                        ps.setString(3, nullToEmpty(request.getParameter("address")));
                        ps.setString(4, nullToEmpty(request.getParameter("collegeName")));
                        ps.setString(5, nullToEmpty(request.getParameter("degree")));
                        ps.setString(6, nullToEmpty(request.getParameter("specialization")));
                        ps.setInt(7, parseInt(request.getParameter("graduationYear"), 0));
                        ps.executeUpdate();
                    }
                } else {
                    String sql = "INSERT INTO recruiter(user_id,company_name,designation) VALUES(?,?,?)";
                    try (PreparedStatement ps = con.prepareStatement(sql)) {
                        ps.setInt(1, userId);
                        ps.setString(2, companyName);
                        ps.setString(3, designation);
                        ps.executeUpdate();
                    }
                }

                con.commit();
                redirect(response, request, "/login.jsp?registered=1");
            } catch (Exception e) {
                try { con.rollback(); } catch (SQLException ignored) { }
                e.printStackTrace();
                String msg = e instanceof SQLIntegrityConstraintViolationException
                        ? "Email+already+exists+or+profile+already+exists"
                        : "Registration+failed.+Check+Tomcat+console";
                redirect(response, request, "/register.jsp?error=" + msg);
            } finally {
                try { con.setAutoCommit(true); } catch (SQLException ignored) { }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            redirect(response, request, "/register.jsp?error=Database+connection+failed");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/register.jsp");
    }

    private static String normalizeRole(String role) {
        return "Recruiter".equalsIgnoreCase(role) ? "Recruiter" : "Candidate";
    }
    private static String trim(String s) { return s == null ? "" : s.trim(); }
    private static String nullToEmpty(String s) { return s == null ? "" : s.trim(); }
    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    private static int parseInt(String s, int fallback) {
        try { return Integer.parseInt(trim(s)); } catch (Exception e) { return fallback; }
    }
    private static void redirect(HttpServletResponse response, HttpServletRequest request, String path)
            throws IOException { response.sendRedirect(request.getContextPath() + path); }
}
