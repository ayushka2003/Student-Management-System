package com.example.Student_Management_System.service;

import java.util.List;

import com.example.Student_Management_System.model.StudentRegistration;
import com.example.Student_Management_System.model.Subject;
import com.example.Student_Management_System.model.TeacherRegistration;

public interface TeacherService {

	TeacherRegistration getById(int teacherId);
	TeacherRegistration save(TeacherRegistration teacher);
	void delete(int teacherId);
	List<TeacherRegistration> getAllList();
	
	TeacherRegistration findByUsernameAndPassword(String username, String password);
	Object getAllTeachers();
	List<Subject> getSubjectsByTeacher(long teacherId);
}
