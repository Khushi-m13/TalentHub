# TalentHub – Recruitment Management System

A Java Servlet + JSP + MySQL recruitment platform designed for Tomcat 9.

## Included
- Candidate and recruiter registration/login
- Automatic profile creation and legacy profile repair
- Candidate dashboard and profile
- Job browsing and one-click applications
- Candidate application tracking
- Recruiter dashboard
- Job posting and job management
- Recruiter application review and status updates
- Interview scheduling
- Candidate interview view
- Responsive professional UI

## Database
The application uses `recruitment_db` and the credentials currently configured in `DBUtil.java`:
- host: localhost:3306
- user: root
- password: root

Run `src/main/resources/schema.sql` in MySQL Workbench/CLI. It creates missing tables without deleting existing data.

For an existing database, at minimum make sure these tables exist:
`users`, `candidate`, `recruiter`, `job`, `application`, `interview`.

## Build and deploy
1. Start MySQL.
2. Run the database script.
3. Make sure `DBUtil.java` matches your MySQL password.
4. From the project root run:
   `mvn clean package`
5. Deploy `target/TalentHub.war` to Tomcat 9 `webapps`.
6. Start Tomcat.
7. Open:
   `http://localhost:8080/TalentHub/`

## Important existing-account repair
The login controller now automatically creates a missing candidate/recruiter profile for legacy users. Therefore an old Candidate user that exists in `users` but has no row in `candidate` will be repaired at first login.

## Test flow
1. Register a new Candidate.
2. Confirm the same `user_id` appears in `users` and `candidate`.
3. Login as Candidate.
4. Complete profile.
5. Login as Recruiter.
6. Post a job.
7. Candidate browses jobs and applies.
8. Recruiter reviews the application and schedules an interview.
9. Candidate opens Interviews.
