package com.example.Student_Management_System.service;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Student_Management_System.dao.AttendanceDao;
import com.example.Student_Management_System.model.Attendence;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceDao attendanceDao; // ✅ Autowired here in the concrete class

    @Override
    public void saveAttendance(Attendence attendance) {
        attendanceDao.save(attendance);
    }

    @Override
    public List<Attendence> getAttendanceByStudentId(Long studentId) {
        return attendanceDao.findByStudentId(studentId);
    }

    @Override
    public Attendence getAttendanceByStudentAndDate(Long studentId, LocalDate date) {
        return attendanceDao.findByStudentIdAndDate(studentId, date);
    }

    @Override
    public List<Attendence> getAllAttendance() {
        return attendanceDao.findAll();
    }

    @Override
    public int getTotalClassesByStudent(Long studentId) {
        List<Attendence> list = attendanceDao.findByStudentId(studentId);
        return list.size();
    }

    @Override
    public int getAttendedClassesByStudent(Long studentId) {
        List<Attendence> list = attendanceDao.findByStudentId(studentId);
        int attended = 0;
        for (Attendence att : list) {
            if ("Present".equalsIgnoreCase(att.getStatus())) {
                attended++;
            }
        }
        return attended;
    }
}
