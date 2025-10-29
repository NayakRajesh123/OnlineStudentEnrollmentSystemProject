package com.enroll.model;
import java.util.Date;
public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private Date enrollDate;
    // getters and setters
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public int getStudentId(){return studentId;}
    public void setStudentId(int studentId){this.studentId=studentId;}
    public int getCourseId(){return courseId;}
    public void setCourseId(int courseId){this.courseId=courseId;}
    public Date getEnrollDate(){return enrollDate;}
    public void setEnrollDate(Date enrollDate){this.enrollDate=enrollDate;}
}
