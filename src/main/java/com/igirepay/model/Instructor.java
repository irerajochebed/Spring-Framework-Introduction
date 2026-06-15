package com.igirepay.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Instructor {
    
    private String instructorId;
    private String name;
    private String email;
    private Department department;
    private Course course;
    
    @Autowired
    public Instructor(Department department) {
        this.department = department;
        this.instructorId = "INS001";
        this.name = "Dr. Smith";
        this.email = "smith@university.edu";
    }
    
    @Autowired
    public void setCourse(Course course) {
        this.course = course;
    }
    
    public String getInstructorId() {
        return instructorId;
    }
    
    public void setInstructorId(String instructorId) {
        this.instructorId = instructorId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public Course getCourse() {
        return course;
    }
    
    public void showInstructorInfo() {
        System.out.println("\nInstructor Information:");
        System.out.println("   ID: " + instructorId);
        System.out.println("   Name: " + name);
        System.out.println("   Email: " + email);
        System.out.println("   Department: " + department.getDepartmentName());
        System.out.println("   Teaching Course: " + course.getCourseName());
    }
    
    @Override
    public String toString() {
        return "Instructor [id=" + instructorId + ", name=" + name + 
               ", department=" + department.getDepartmentName() + 
               ", course=" + course.getCourseName() + "]";
    }
}
