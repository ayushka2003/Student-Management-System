package com.example.Student_Management_System.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_Management_System.model.TeacherRegistration;

@Repository
public interface TeacherDao extends JpaRepository<TeacherRegistration, Integer> {
	TeacherRegistration findByUsernameAndPassword(String username, String password);

}
