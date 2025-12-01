package com.example.Student_Management_System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Student_Management_System.dao.SubjectDao;
import com.example.Student_Management_System.model.Subject;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectDao subjectRepo;

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepo.findAll();
    }

    @Override
    public List<Subject> getSubjectsByTeacher(long teacherId) {
        return subjectRepo.findByTeacherId(teacherId);
    }

    @Override
    public void assignSubjectToTeacher(int subjectId, long teacherId) {
        Subject subject = subjectRepo.findById(subjectId).orElse(null);
        if (subject != null) {
            subject.setTeacherId(teacherId);
            subjectRepo.save(subject);
        }
    }
}
