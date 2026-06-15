package com.igirepay.model;

import org.springframework.stereotype.Component;

@Component
public class Department {
    
    private String departmentId;
    private String departmentName;
    
    public Department() {
        this.departmentId = "CS101";
        this.departmentName = "Computer Science";
    }
    
    public String getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    @Override
    public String toString() {
        return "Department [id=" + departmentId + ", name=" + departmentName + "]";
    }
}
