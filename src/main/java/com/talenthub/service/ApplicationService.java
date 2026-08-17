package com.talenthub.service;
import com.talenthub.dao.ApplicationDAO;import com.talenthub.entity.Application;import java.util.List;
public class ApplicationService{private final ApplicationDAO dao=new ApplicationDAO();public boolean apply(int c,int j){return dao.apply(c,j);}public List<Application> getApplicationsByCandidate(int c){return dao.byCandidate(c);}public List<Application> getApplicationsByRecruiter(int r){return dao.byRecruiter(r);}public boolean updateStatus(int id,String s){return dao.updateStatus(id,s);}}
