package com.example.Student_Management_System.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Student_Management_System.model.Attendence;

public interface AttendanceDao extends JpaRepository<Attendence,Integer>{

//	List<Attendence> findByStudentId(int studentId);
//
//	Attendence findByStudentIdAndDate(int studentId, LocalDate date);
	
	// Get all attendance records of a student
    List<Attendence> findByStudentId(Long studentId);

    // Get attendance of a student on a specific date
    Attendence findByStudentIdAndDate(Long studentId, LocalDate date);
	
}
