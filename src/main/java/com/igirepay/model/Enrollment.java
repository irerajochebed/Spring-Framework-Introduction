package com.igirepay.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class Enrollment {
    
    private String enrollmentId;
    private LocalDate enrollmentDate;
    private String status;
    private String grade;
    private Student student;
    private Course course;
    
    @Autowired
    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentId = "ENR001";
        this.enrollmentDate = LocalDate.now();
        this.status = "ACTIVE";
        this.grade = null;
    }
    
    public String getEnrollmentId() {
        return enrollmentId;
    }
    
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    
    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public void setStudent(Student student) {
        this.student = student;
    }
    
    public Course getCourse() {
        return course;
    }
    
    public void setCourse(Course course) {
        this.course = course;
    }
    
    public void showEnrollmentInfo() {
        System.out.println("\nEnrollment Information:");
        System.out.println("   Enrollment ID: " + enrollmentId);
        System.out.println("   Student: " + student.getName() + " (ID: " + student.getId() + ")");
        System.out.println("   Course: " + course.getCourseName() + " (ID: " + course.getCourseId() + ")");
        System.out.println("   Department: " + course.getDepartment().getDepartmentName());
        System.out.println("   Credits: " + course.getCredits());
        System.out.println("   Enrollment Date: " + enrollmentDate);
        System.out.println("   Status: " + status);
        System.out.println("   Grade: " + (grade != null ? grade : "Not graded yet"));
    }
    
    public void completeCourse(String finalGrade) {
        this.grade = finalGrade;
        this.status = "COMPLETED";
        System.out.println("   Course completed with grade: " + finalGrade);
    }
    
    @Override
    public String toString() {
        return "Enrollment [id=" + enrollmentId + 
               ", student=" + student.getName() + 
               ", course=" + course.getCourseName() + 
               ", status=" + status + 
               ", grade=" + (grade != null ? grade : "N/A") + "]";
    }
}
