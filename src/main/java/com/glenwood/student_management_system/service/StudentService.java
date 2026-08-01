package com.glenwood.student_management_system.service;

import com.glenwood.student_management_system.entity.Student;

import java.util.List;

public interface StudentService {

    // Add Student
    Student addStudent(Student student);

    // Get All Students
    List<Student> getAllStudents();

    // Get Student By ID
    Student getStudentById(Long id);

    // Update Student
    Student updateStudent(Long id, Student student);

    // Delete Student
    void deleteStudent(Long id);

    // Search by Department
    List<Student> getStudentsByDepartment(String department);

    // Search Students with CGPA greater than given value
    List<Student> getStudentsByCgpa(Double cgpa);

}