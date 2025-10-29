package com.enroll.dao;
import com.enroll.model.Course;
import java.sql.*;
import java.util.*;
public class CourseDao {
    private Connection con;
    public CourseDao(Connection con){ this.con = con; }
    public boolean addCourse(Course c){
        try{
            PreparedStatement ps = con.prepareStatement("INSERT INTO course(name,description,fee) VALUES(?,?,?)");
            ps.setString(1,c.getName()); ps.setString(2,c.getDescription()); ps.setDouble(3,c.getFee());
            return ps.executeUpdate()>0;
        }catch(Exception e){ e.printStackTrace(); return false;}
    }
    public List<Course> getAllCourses(){
        List<Course> list = new ArrayList<>();
        try{
            PreparedStatement ps = con.prepareStatement("SELECT * FROM course");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Course c = new Course(rs.getInt("id"), rs.getString("name"), rs.getDouble("fee"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
        }catch(Exception e){ e.printStackTrace(); }
        return list;
    }
    public Course getCourseById(int id){
        try{
            PreparedStatement ps = con.prepareStatement("SELECT * FROM course WHERE id=?");
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                Course c = new Course(rs.getInt("id"), rs.getString("name"), rs.getDouble("fee"));
                c.setDescription(rs.getString("description"));
                return c;
            }
        }catch(Exception e){ e.printStackTrace(); }
        return null;
    }
}
