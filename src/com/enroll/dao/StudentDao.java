package com.enroll.dao;
import com.enroll.model.Student;
import java.sql.*;
public class StudentDao {
    private Connection con;
    public StudentDao(Connection con){ this.con = con; }
    public boolean registerStudent(Student s){
        try{
            PreparedStatement ps = con.prepareStatement("INSERT INTO student(name,email,password) VALUES(?,?,?)");
            ps.setString(1,s.getName());
            ps.setString(2,s.getEmail());
            ps.setString(3,s.getPassword());
            int i = ps.executeUpdate();
            return i>0;
        }catch(Exception e){ e.printStackTrace(); return false;}
    }
    public Student login(String email,String pass){
        Student s = null;
        try{
            PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE email=? AND password=?");
            ps.setString(1,email); ps.setString(2,pass);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                s = new Student(rs.getInt("id"), rs.getString("name"), email, pass);
            }
        }catch(Exception e){ e.printStackTrace(); }
        return s;
    }
}
