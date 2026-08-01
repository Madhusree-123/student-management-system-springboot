package com.glenwood.student_management_system.service.impl;

import com.glenwood.student_management_system.entity.Student;
import com.glenwood.student_management_system.repository.StudentRepository;
import com.glenwood.student_management_system.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {

        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID : " + id));

    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID : " + id));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setPhone(student.getPhone());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setYearOfStudy(student.getYearOfStudy());
        existingStudent.setCgpa(student.getCgpa());

        return studentRepository.save(existingStudent);

    }

    @Override
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID : " + id));

        studentRepository.delete(student);

    }

    @Override
    public List<Student> getStudentsByDepartment(String department) {

        return studentRepository.findByDepartment(department);

    }

    @Override
    public List<Student> getStudentsByCgpa(Double cgpa) {

        return studentRepository.findByCgpaGreaterThan(cgpa);

    }
}