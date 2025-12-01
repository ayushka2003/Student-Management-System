package com.example.Student_Management_System.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_Management_System.dao.TeacherDao;
import com.example.Student_Management_System.dao.SubjectDao;
import com.example.Student_Management_System.model.Subject;
import com.example.Student_Management_System.model.TeacherRegistration;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherDao teacDao;

    @Autowired
    private SubjectDao subjectDao;

    @Override
    public TeacherRegistration getById(int teacherId) {
        return teacDao.findById(teacherId).orElse(null);
    }

    @Override
    public TeacherRegistration save(TeacherRegistration teacher) {
        return teacDao.save(teacher);
    }

    @Override
    public void delete(int teacherId) {
        teacDao.deleteById(teacherId);
    }

    @Override
    public List<TeacherRegistration> getAllList() {
        return teacDao.findAll();
    }

    @Override
    public TeacherRegistration findByUsernameAndPassword(String username, String password) {
        return teacDao.findByUsernameAndPassword(username, password);
    }

    // ✅ Get all subjects assigned to a specific teacher
    @Override
    public List<Subject> getSubjectsByTeacher(long teacherId) {
        return subjectDao.findByTeacherId(teacherId);
    }

    @Override
    public List<TeacherRegistration> getAllTeachers() {
        return teacDao.findAll();
    }

	
}
