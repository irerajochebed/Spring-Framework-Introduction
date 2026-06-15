package com.igirepay;

import com.igirepay.model.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.igirepay")
public class StudentManagementApplication {
    
    public static void main(String[] args) {
        System.out.println("\nSTUDENT MANAGEMENT SYSTEM - Spring Framework\n");
        
        ApplicationContext context = new AnnotationConfigApplicationContext(StudentManagementApplication.class);
        
        Department department = context.getBean(Department.class);
        Student student = context.getBean(Student.class);
        Course course = context.getBean(Course.class);
        Instructor instructor = context.getBean(Instructor.class);
        Enrollment enrollment = context.getBean(Enrollment.class);
        
        student.setId(101);
        student.setName("Alice Johnson");
        
        System.out.println("\nSYSTEM OVERVIEW");
        
        student.showStudentInfo();
        course.showCourseInfo();
        instructor.showInstructorInfo();
        enrollment.showEnrollmentInfo();
        
        System.out.println("\nENROLLMENT WORKFLOW");
        
        System.out.println("\n1. Student enrolls in course...");
        System.out.println("   " + student.getName() + " enrolled in " + course.getCourseName());
        
        System.out.println("\n2. Semester in progress...");
        System.out.println("   Student attending classes");
        System.out.println("   Instructor: " + instructor.getName() + " teaching");
        
        System.out.println("\n3. Semester ends, assigning grade...");
        enrollment.completeCourse("A");
        
        System.out.println("\n4. Final enrollment status:");
        enrollment.showEnrollmentInfo();
        
        System.out.println("\nDEPENDENCY GRAPH");
        
        System.out.println("\n   Department (no dependencies)");
        System.out.println("        |");
        System.out.println("   +--- Student (needs Department)");
        System.out.println("   +--- Course (needs Department)");
        System.out.println("   |");
        System.out.println("   +--- Instructor (needs Department + Course)");
        System.out.println("        |");
        System.out.println("        +--- Enrollment (needs Student + Course)");
        
        System.out.println("\nSINGLETON VERIFICATION");
        
        Department d1 = student.getDepartment();
        Department d2 = course.getDepartment();
        Department d3 = instructor.getDepartment();
        Department d4 = enrollment.getCourse().getDepartment();
        
        System.out.println("\nDepartment instances:");
        System.out.println("   From Student:     " + System.identityHashCode(d1));
        System.out.println("   From Course:      " + System.identityHashCode(d2));
        System.out.println("   From Instructor:  " + System.identityHashCode(d3));
        System.out.println("   From Enrollment:  " + System.identityHashCode(d4));
        
        boolean allSame = (d1 == d2 && d2 == d3 && d3 == d4);
        System.out.println("\nAll same instance? " + allSame);
        System.out.println("Spring Singleton: ONE Department shared everywhere!\n");
    }
}
