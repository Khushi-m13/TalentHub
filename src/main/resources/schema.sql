CREATE DATABASE IF NOT EXISTS recruitment_db;
USE recruitment_db;

CREATE TABLE IF NOT EXISTS users (
  user_id INT NOT NULL AUTO_INCREMENT,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role ENUM('Candidate','Recruiter') NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(user_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS candidate (
  candidate_id INT NOT NULL AUTO_INCREMENT,
  user_id INT NOT NULL UNIQUE,
  phone VARCHAR(30), address VARCHAR(255), college_name VARCHAR(150),
  degree VARCHAR(100), specialization VARCHAR(150), graduation_year INT DEFAULT 0,
  PRIMARY KEY(candidate_id),
  CONSTRAINT fk_candidate_user FOREIGN KEY(user_id) REFERENCES users(user_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS recruiter (
  recruiter_id INT NOT NULL AUTO_INCREMENT,
  user_id INT NOT NULL UNIQUE,
  company_name VARCHAR(150), designation VARCHAR(100),
  PRIMARY KEY(recruiter_id),
  CONSTRAINT fk_recruiter_user FOREIGN KEY(user_id) REFERENCES users(user_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS job (
  job_id INT NOT NULL AUTO_INCREMENT,
  recruiter_id INT NOT NULL,
  job_title VARCHAR(100) NOT NULL,
  description TEXT NOT NULL,
  location VARCHAR(100) NOT NULL,
  salary DECIMAL(10,2) NOT NULL DEFAULT 0,
  experience_required INT NOT NULL DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(job_id), KEY idx_job_recruiter(recruiter_id),
  CONSTRAINT fk_job_recruiter FOREIGN KEY(recruiter_id) REFERENCES recruiter(recruiter_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS application (
  application_id INT NOT NULL AUTO_INCREMENT,
  candidate_id INT NOT NULL,
  job_id INT NOT NULL,
  application_status VARCHAR(30) NOT NULL DEFAULT 'Applied',
  applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(application_id),
  UNIQUE KEY uq_candidate_job(candidate_id,job_id),
  KEY idx_application_job(job_id),
  CONSTRAINT fk_application_candidate FOREIGN KEY(candidate_id) REFERENCES candidate(candidate_id) ON DELETE CASCADE,
  CONSTRAINT fk_application_job FOREIGN KEY(job_id) REFERENCES job(job_id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS interview (
  interview_id INT NOT NULL AUTO_INCREMENT,
  application_id INT NOT NULL,
  interview_date DATE NOT NULL,
  interview_time TIME NOT NULL,
  interview_status VARCHAR(30) NOT NULL DEFAULT 'Scheduled',
  PRIMARY KEY(interview_id),
  CONSTRAINT fk_interview_application FOREIGN KEY(application_id) REFERENCES application(application_id) ON DELETE CASCADE
) ENGINE=InnoDB;
