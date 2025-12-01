package com.example.Student_Management_System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Student_Management_System.dao.MarkDao;
import com.example.Student_Management_System.model.Marks;

@Service
public class MarkServiceImpl implements MarkService {

    @Autowired
    private MarkDao markDao;

    @Override
    public Marks saveMarks(Marks mark) {
        return markDao.save(mark);
    }

    @Override
    public List<Marks> getMarksByTeacher(Long teacherId) {
        return markDao.findByTeacherId(teacherId);
    }

    @Override
    public List<Marks> getMarksByStudent(Long studentId) {
        return markDao.findByStudentId(studentId);
    }
}
