Online Student Enrollment System
--------------------------------
Stack: Java Servlets (Jakarta), JSP, JDBC, Oracle
Server: Tomcat 11 (Jakarta Servlet API)
DB: Oracle (username=system, password=oracle) - adjust connection URL if needed.

How to run:
1. Import the project 'OnlineStudentEnrollmentSystem' into Eclipse as a Dynamic Web Project or copy files into Tomcat webapps.
2. Ensure Oracle JDBC driver (ojdbc11.jar) is added to Tomcat's lib folder or project's WEB-INF/lib.
3. Create the Oracle schema using the SQL script provided: enrollmentdb_oracle.sql (run as SYSTEM or appropriate user).
4. Start Tomcat 11 and open: http://localhost:8080/OnlineStudentEnrollmentSystem/
Default admin credentials: admin / admin123
