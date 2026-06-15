package com.igirepay.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    
    private int id;
    private String name;
    private Department department;
    
    @Autowired
    public Student(Department department) {
        this.department = department;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Department getDepartment() {
        return department;
    }
    
    public void setDepartment(Department department) {
        this.department = department;
    }
    
    public void showStudentInfo() {
        System.out.println("\nStudent Information:");
        System.out.println("   ID: " + id);
        System.out.println("   Name: " + name);
        System.out.println("   Department: " + department.getDepartmentName());
        System.out.println("   Department ID: " + department.getDepartmentId());
    }
    
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", department=" + department.getDepartmentName() + "]";
    }
}
