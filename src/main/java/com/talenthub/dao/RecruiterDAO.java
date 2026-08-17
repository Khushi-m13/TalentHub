package com.talenthub.dao;

import com.talenthub.entity.Recruiter;
import com.talenthub.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RecruiterDAO {

    // Save recruiter
    public boolean saveRecruiter(Recruiter recruiter) {

        String sql = "INSERT INTO recruiter " +
                     "(user_id, company_name, designation) " +
                     "VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, recruiter.getUserId());
            ps.setString(2, recruiter.getCompanyName());
            ps.setString(3, recruiter.getDesignation());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get recruiter ID using user ID
    public int getRecruiterIdByUserId(int userId) {

        String sql = "SELECT recruiter_id " +
                     "FROM recruiter " +
                     "WHERE user_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("recruiter_id");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Get complete recruiter using user ID
    public Recruiter getRecruiterByUserId(int userId) {

        String sql = "SELECT recruiter_id, user_id, " +
                     "company_name, designation " +
                     "FROM recruiter WHERE user_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Recruiter recruiter = new Recruiter();

                    recruiter.setRecruiterId(
                            rs.getInt("recruiter_id"));

                    recruiter.setUserId(
                            rs.getInt("user_id"));

                    recruiter.setCompanyName(
                            rs.getString("company_name"));

                    recruiter.setDesignation(
                            rs.getString("designation"));

                    return recruiter;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
