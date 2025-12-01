package com.example.Student_Management_System.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_Management_System.model.StudentRegistration;

@Repository
public interface StudentDao extends JpaRepository<StudentRegistration, Long>{

	StudentRegistration findByUsernameAndPassword(String username, String password);

	StudentRegistration findByRollno(Long rollNo);

	void deleteById(long studId);

	Optional<StudentRegistration> findByStudId(Long studId); 
	
	List<StudentRegistration> findBySemester(String semester);


	//Optional findBystudId(long studId);

	



	

}
