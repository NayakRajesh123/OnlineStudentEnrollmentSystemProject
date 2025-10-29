package com.enroll.dao;
import java.sql.*;
public class EnrollmentDao {
    private Connection con;
    public EnrollmentDao(Connection con){ this.con = con; }
    public boolean enroll(int studentId,int courseId){
        try{
            PreparedStatement ps = con.prepareStatement("INSERT INTO enrollment(student_id,course_id) VALUES(?,?)");
            ps.setInt(1,studentId); ps.setInt(2,courseId);
            return ps.executeUpdate()>0;
        }catch(Exception e){ e.printStackTrace(); return false;}
    }
}
