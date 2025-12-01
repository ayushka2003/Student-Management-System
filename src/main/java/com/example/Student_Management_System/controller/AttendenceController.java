package com.example.Student_Management_System.controller;

import java.time.LocalDate;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Student_Management_System.model.Attendence;
import com.example.Student_Management_System.model.TeacherRegistration;
import com.example.Student_Management_System.service.AttendanceService;

@Controller
public class AttendenceController {

    @Autowired
    private AttendanceService attendanceService;

//    @PostMapping("/teacher/submitAttendance")
//    public String submitAttendance(HttpServletRequest request, HttpSession session) {
//
//        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
//        if (teacher == null) {
//            return "redirect:/login";
//        }
//
//        int teacherId = teacher.getTeacherId();
//
//        String[] studentIds = request.getParameterValues("studentIds");
//        if (studentIds != null) {
//            for (String sid : studentIds) {
//                try {
//                    int studentId = Integer.parseInt(sid);
//
//                    String rollParam = "rollno_" + studentId;
//                    String attendanceParam = "attendance_" + studentId;
//
//                    String rollVal = request.getParameter(rollParam);
//                    String status = request.getParameter(attendanceParam);
//
//                    if (rollVal == null || rollVal.trim().isEmpty() || status == null || status.trim().isEmpty()) {
//                        continue;
//                    }
//
//                    // ✅ Convert roll number to int
//                    int rollNo = Integer.parseInt(rollVal);
//
//                    Attendence attendance = new Attendence();
//                    attendance.setStudentId((long) studentId);  // model uses Long
//                    attendance.setRollNo(rollNo);               // ✅ int
//                    attendance.setTeacherId(teacherId);
//                    attendance.setDate(LocalDate.now());
//                    attendance.setStatus(status);
//
//                    attendanceService.saveAttendance(attendance);
//
//                    System.out.println("✅ Saved Attendance: StudentID=" + studentId + ", RollNo=" + rollNo + ", Status=" + status);
//
//                } catch (NumberFormatException e) {
//                    System.err.println("⚠ Invalid number format: " + e.getMessage());
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//
//        return "redirect:/teacher-dashboard?success=attendance_saved";
//    }
}
