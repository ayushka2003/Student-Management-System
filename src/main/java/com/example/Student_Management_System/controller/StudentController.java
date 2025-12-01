package com.example.Student_Management_System.controller;

import java.util.List;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Student_Management_System.model.Marks;
import com.example.Student_Management_System.model.StudentRegistration;
import com.example.Student_Management_System.service.AttendanceService;
import com.example.Student_Management_System.service.MarkService;
import com.example.Student_Management_System.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService studser;

    @Autowired
    private MarkService marksService;

    @Autowired
    private AttendanceService attendanceService;

    String msg = "";

    // ✅ Register Student
    @GetMapping("/register-studentget")
    public String studRegister() {
        return "studRegistration";
    }

    @PostMapping("/register-student")
    public String registerStudent(@ModelAttribute StudentRegistration stud, Model model) {
        System.out.println("Student: " + stud);
        StudentRegistration savestud = studser.save(stud);
        if (savestud != null) {
            model.addAttribute("msg", stud.getFname() + " Student Registration Successful");
            model.addAttribute("student", stud);
        } else {
            model.addAttribute("msg", stud.getFname() + " Student Registration Failed");
        }
        return "registredStudent";
    }

    // ✅ Student Dashboard (Attendance + Marks)
    @GetMapping("/student-dashboard")
    public String showDashboard(HttpSession session, Model model) {
        StudentRegistration student = (StudentRegistration) session.getAttribute("student");

        if (student == null) {
            return "redirect:/index"; // redirect if session expired or not logged in
        }

        model.addAttribute("student", student);

        // ✅ Fetch attendance details
        int totalClasses = attendanceService.getTotalClassesByStudent(student.getStudId());
        int attendedClasses = attendanceService.getAttendedClassesByStudent(student.getStudId());

        model.addAttribute("totalClasses", totalClasses);
        model.addAttribute("attendedClasses", attendedClasses);
        model.addAttribute("attendanceList", attendanceService.getAttendanceByStudentId(student.getStudId()));

        // ✅ Fetch marks details
        List<Marks> studentMarks = marksService.getMarksByStudent(student.getStudId());
        model.addAttribute("studentMarks", studentMarks);

        return "studentDashboard";
    }
}
