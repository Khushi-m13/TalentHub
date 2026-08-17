package com.talenthub.dao;

import com.talenthub.entity.Candidate;
import com.talenthub.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {

    // Save Candidate
    public boolean saveCandidate(Candidate candidate) {

        String sql = "INSERT INTO candidate " +
                "(user_id, phone, address, college_name, degree, specialization, graduation_year) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, candidate.getUserId());
            ps.setString(2, candidate.getPhone());
            ps.setString(3, candidate.getAddress());
            ps.setString(4, candidate.getCollegeName());
            ps.setString(5, candidate.getDegree());
            ps.setString(6, candidate.getSpecialization());
            ps.setInt(7, candidate.getGraduationYear());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Candidate by Candidate ID
    public Candidate getCandidateById(int id) {

        String sql = "SELECT * FROM candidate WHERE candidate_id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractCandidate(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get Candidate by User ID
    public Candidate getCandidateByUserId(int userId) {

        String sql = "SELECT * FROM candidate WHERE user_id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractCandidate(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get All Candidates
    public List<Candidate> getAllCandidates() {

        List<Candidate> list = new ArrayList<>();

        String sql = "SELECT * FROM candidate";

        try (
                Connection con = DBUtil.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {
                list.add(extractCandidate(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update Candidate
    public boolean updateCandidate(Candidate candidate) {

        String sql = "UPDATE candidate SET " +
                "phone=?, address=?, college_name=?, degree=?, " +
                "specialization=?, graduation_year=? " +
                "WHERE candidate_id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, candidate.getPhone());
            ps.setString(2, candidate.getAddress());
            ps.setString(3, candidate.getCollegeName());
            ps.setString(4, candidate.getDegree());
            ps.setString(5, candidate.getSpecialization());
            ps.setInt(6, candidate.getGraduationYear());
            ps.setInt(7, candidate.getCandidateId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Candidate
    public boolean deleteCandidate(int id) {

        String sql = "DELETE FROM candidate WHERE candidate_id=?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Convert ResultSet into Candidate object
    private Candidate extractCandidate(ResultSet rs) throws SQLException {

        Candidate candidate = new Candidate();

        candidate.setCandidateId(rs.getInt("candidate_id"));
        candidate.setUserId(rs.getInt("user_id"));
        candidate.setPhone(rs.getString("phone"));
        candidate.setAddress(rs.getString("address"));
        candidate.setCollegeName(rs.getString("college_name"));
        candidate.setDegree(rs.getString("degree"));
        candidate.setSpecialization(rs.getString("specialization"));
        candidate.setGraduationYear(rs.getInt("graduation_year"));

        return candidate;
    }
}