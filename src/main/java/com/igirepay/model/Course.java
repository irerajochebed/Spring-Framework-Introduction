package com.igirepay.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Course {
    
    private String courseId;
    private String courseName;
    private int credits;
    private Department department;
    
    @Autowired
    public Course(Department department) {
        this.department = department;
        this.courseId = "CS201";
        this.courseName = "Data Structures";
        this.credits = 3;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public void setCredits(int credits) {
        this.credits = credits;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public void setDepartment(Department department) {
        this.department = department;
    }
    
    public void showCourseInfo() {
        System.out.println("\nCourse Information:");
        System.out.println("   Course ID: " + courseId);
        System.out.println("   Course Name: " + courseName);
        System.out.println("   Credits: " + credits);
        System.out.println("   Department: " + department.getDepartmentName());
    }
    
    @Override
    public String toString() {
        return "Course [id=" + courseId + ", name=" + courseName + 
               ", credits=" + credits + ", department=" + department.getDepartmentName() + "]";
    }
}
