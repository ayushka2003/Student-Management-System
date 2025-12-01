package com.example.Student_Management_System.service;

import java.util.List;
import com.example.Student_Management_System.model.StudentRegistration;

public interface StudentService {

    // Get a student by ID
    StudentRegistration getById(Long studId);

    // Save or update a student
    StudentRegistration save(StudentRegistration student);

    // Delete a student by ID
    void delete(Long studId);

    // Get list of all students
    List<StudentRegistration> getAllList();

    // Find student by username and password
    StudentRegistration findByUsernameAndPassword(String username, String password);

    // Get student by roll number
    StudentRegistration getStudentByRollNo(Long rollNo);

	List<StudentRegistration> getStudentsBySemester(String semester);

	List<StudentRegistration> getAllStudents();
}
