package com.enroll.model;
public class Course {
    private int id;
    private String name;
    private String description;
    private double fee;
    public Course(){}
    public Course(int id,String name,double fee){this.id=id;this.name=name;this.fee=fee;}
    public Course(String name,String description,double fee){this.name=name;this.description=description;this.fee=fee;}
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public double getFee(){return fee;}
    public void setFee(double fee){this.fee=fee;}
}
