package com.example.Student_Management_System.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.Student_Management_System.model.Marks;

@Repository
public interface MarkDao extends JpaRepository<Marks, Integer> {

	  List<Marks> findByStudentId(Long studentId);
	    List<Marks> findByTeacherId(Long teacherId);
}
