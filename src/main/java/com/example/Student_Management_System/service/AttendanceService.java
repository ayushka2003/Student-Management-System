package com.example.Student_Management_System.service;

import java.time.LocalDate;
import java.util.List;
import com.example.Student_Management_System.model.Attendence;

public interface AttendanceService {

    // Save attendance record
    void saveAttendance(Attendence attendance);

    // Get all attendance of a student
    List<Attendence> getAttendanceByStudentId(Long studentId);

    // Get attendance for a student on a specific date
    Attendence getAttendanceByStudentAndDate(Long studentId, LocalDate date);

    // Get all attendance records
    List<Attendence> getAllAttendance();

    // Get total classes attended by student
    int getTotalClassesByStudent(Long studentId);

    // Get total classes marked present by student
    int getAttendedClassesByStudent(Long studentId);
}
