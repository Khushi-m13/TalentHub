package com.talenthub.service;
import com.talenthub.dao.InterviewDAO;import com.talenthub.entity.Interview;import java.util.List;
public class InterviewService{private final InterviewDAO dao=new InterviewDAO();public boolean saveInterview(Interview i){return dao.saveInterview(i);}public List<Interview> getByCandidate(int id){return dao.byCandidate(id);}public List<Interview> getByRecruiter(int id){return dao.byRecruiter(id);}}
