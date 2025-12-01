package com.example.Student_Management_System.service;

import java.util.List;
import com.example.Student_Management_System.model.Marks;

public interface MarkService {
    Marks saveMarks(Marks mark);
    List<Marks> getMarksByTeacher(Long teacherId);
    List<Marks> getMarksByStudent(Long studentId);
}
