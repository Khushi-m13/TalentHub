package com.talenthub.dao;
import com.talenthub.entity.Interview;
import com.talenthub.util.DBUtil;
import java.sql.*;import java.util.*;
public class InterviewDAO {
    public boolean saveInterview(Interview i){String sql="INSERT INTO interview(application_id,interview_date,interview_time,interview_status) VALUES(?,?,?,'Scheduled')";try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,i.getApplicationId());p.setString(2,i.getInterviewDate());p.setString(3,i.getInterviewTime());return p.executeUpdate()>0;}catch(SQLException e){e.printStackTrace();return false;}}
    public List<Interview> byCandidate(int candidateId){String sql="SELECT i.* FROM interview i JOIN application a ON i.application_id=a.application_id WHERE a.candidate_id=? ORDER BY i.interview_date,i.interview_time";return query(sql,candidateId);}
    public List<Interview> byRecruiter(int recruiterId){String sql="SELECT i.* FROM interview i JOIN application a ON i.application_id=a.application_id JOIN job j ON a.job_id=j.job_id WHERE j.recruiter_id=? ORDER BY i.interview_date,i.interview_time";return query(sql,recruiterId);}
    private List<Interview> query(String sql,int id){List<Interview> l=new ArrayList<Interview>();try(Connection c=DBUtil.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setInt(1,id);try(ResultSet r=p.executeQuery()){while(r.next()){Interview i=new Interview();i.setInterviewId(r.getInt("interview_id"));i.setApplicationId(r.getInt("application_id"));i.setInterviewDate(r.getString("interview_date"));i.setInterviewTime(r.getString("interview_time"));i.setInterviewStatus(r.getString("interview_status"));l.add(i);}}}catch(SQLException e){e.printStackTrace();}return l;}
}
