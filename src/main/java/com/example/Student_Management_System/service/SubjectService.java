package com.example.Student_Management_System.service;

import java.util.List;
import com.example.Student_Management_System.model.Subject;

public interface SubjectService {
    List<Subject> getAllSubjects();
    List<Subject> getSubjectsByTeacher(long teacherId);
    void assignSubjectToTeacher(int subjectId, long teacherId);
}
