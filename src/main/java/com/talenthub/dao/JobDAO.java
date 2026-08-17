package com.talenthub.dao;

import com.talenthub.entity.Job;
import com.talenthub.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {


    // =========================================================
    // SAVE JOB
    // =========================================================

    public boolean saveJob(Job job) {

        String sql =
                "INSERT INTO job " +
                "(recruiter_id, job_title, description, location, salary, experience_required) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    job.getRecruiterId()
            );

            ps.setString(
                    2,
                    job.getJobTitle()
            );

            ps.setString(
                    3,
                    job.getDescription()
            );

            ps.setString(
                    4,
                    job.getLocation()
            );

            ps.setDouble(
                    5,
                    job.getSalary()
            );

            ps.setInt(
                    6,
                    job.getExperienceRequired()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // GET JOB BY ID
    // =========================================================

    public Job getJobById(int jobId) {

        String sql =
                "SELECT * FROM job WHERE job_id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, jobId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Job job = new Job();

                job.setJobId(
                        rs.getInt("job_id")
                );

                job.setRecruiterId(
                        rs.getInt("recruiter_id")
                );

                job.setJobTitle(
                        rs.getString("job_title")
                );

                job.setDescription(
                        rs.getString("description")
                );

                job.setLocation(
                        rs.getString("location")
                );

                job.setSalary(
                        rs.getDouble("salary")
                );

                job.setExperienceRequired(
                        rs.getInt("experience_required")
                );

                return job;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // GET ALL JOBS
    // =========================================================

    public List<Job> getAllJobs() {

        List<Job> list = new ArrayList<Job>();

        String sql = "SELECT * FROM job";

        try (
                Connection con = DBUtil.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Job job = new Job();

                job.setJobId(
                        rs.getInt("job_id")
                );

                job.setRecruiterId(
                        rs.getInt("recruiter_id")
                );

                job.setJobTitle(
                        rs.getString("job_title")
                );

                job.setDescription(
                        rs.getString("description")
                );

                job.setLocation(
                        rs.getString("location")
                );

                job.setSalary(
                        rs.getDouble("salary")
                );

                job.setExperienceRequired(
                        rs.getInt("experience_required")
                );

                list.add(job);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }


    // =========================================================
    // UPDATE JOB
    // =========================================================

    public boolean updateJob(Job job) {

        String sql =
                "UPDATE job SET " +
                "job_title = ?, " +
                "description = ?, " +
                "location = ?, " +
                "salary = ?, " +
                "experience_required = ? " +
                "WHERE job_id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    job.getJobTitle()
            );

            ps.setString(
                    2,
                    job.getDescription()
            );

            ps.setString(
                    3,
                    job.getLocation()
            );

            ps.setDouble(
                    4,
                    job.getSalary()
            );

            ps.setInt(
                    5,
                    job.getExperienceRequired()
            );

            ps.setInt(
                    6,
                    job.getJobId()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }


    // =========================================================
    // DELETE JOB
    // =========================================================

    public boolean deleteJob(int jobId) {

        String sql =
                "DELETE FROM job WHERE job_id = ?";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, jobId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }
    public List<Job> getJobsByRecruiter(int recruiterId) {
        List<Job> list = new ArrayList<Job>();
        String sql = "SELECT * FROM job WHERE recruiter_id=? ORDER BY job_id DESC";
        try (Connection con=DBUtil.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,recruiterId);
            try(ResultSet rs=ps.executeQuery()){
                while(rs.next()){ Job j=new Job(); j.setJobId(rs.getInt("job_id")); j.setRecruiterId(rs.getInt("recruiter_id")); j.setJobTitle(rs.getString("job_title")); j.setDescription(rs.getString("description")); j.setLocation(rs.getString("location")); j.setSalary(rs.getDouble("salary")); j.setExperienceRequired(rs.getInt("experience_required")); list.add(j); }
            }
        } catch(SQLException e){e.printStackTrace();}
        return list;
    }

}