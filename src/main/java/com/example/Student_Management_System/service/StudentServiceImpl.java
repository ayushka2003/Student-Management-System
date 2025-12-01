package com.example.Student_Management_System.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_Management_System.dao.StudentDao;
import com.example.Student_Management_System.model.StudentRegistration;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentDao studDao;

    @Override
    public List<StudentRegistration> getAllList() {
        return studDao.findAll();
    }

    @Override
    public StudentRegistration save(StudentRegistration student) {
        return studDao.save(student);
    }

    @Override
    public void delete(Long studId) {
        studDao.deleteById(studId);
    }

    @Override
    public StudentRegistration findByUsernameAndPassword(String username, String password) {
        return studDao.findByUsernameAndPassword(username, password);
    }

    @Override
    public StudentRegistration getStudentByRollNo(Long rollNo) {
        return studDao.findByRollno(rollNo);
    }

    @Override
    public StudentRegistration getById(Long studId) {
        return studDao.findByStudId(studId).orElse(null);
    }

	@Override
	public List<StudentRegistration> getStudentsBySemester(String semester) {
		// TODO Auto-generated method stub
		return studDao.findBySemester(semester);
	}

	@Override
	public List<StudentRegistration> getAllStudents() {
		// TODO Auto-generated method stub
		return studDao.findAll();
	}
}
