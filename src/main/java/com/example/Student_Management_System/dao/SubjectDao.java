package com.example.Student_Management_System.dao;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Student_Management_System.model.Subject;

public interface SubjectDao extends JpaRepository<Subject, Integer> {
    List<Subject> findByTeacherId(long teacherId);
}

