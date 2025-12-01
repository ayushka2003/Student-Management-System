package com.example.Student_Management_System.controller;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.Student_Management_System.dao.TeacherDao;
import com.example.Student_Management_System.model.Attendence;
import com.example.Student_Management_System.model.Marks;
import com.example.Student_Management_System.model.StudentRegistration;
import com.example.Student_Management_System.model.Subject;
import com.example.Student_Management_System.model.TeacherRegistration;
import com.example.Student_Management_System.service.AttendanceService;
import com.example.Student_Management_System.service.MarkService;
import com.example.Student_Management_System.service.StudentService;
import com.example.Student_Management_System.service.SubjectService;
import com.example.Student_Management_System.service.TeacherService;

@Controller
public class TeacherController {

    @Autowired
    private TeacherService teacherser;

    @Autowired
    private StudentService studentser;

    @Autowired
    private AttendanceService attendenceser;

    @Autowired
    private MarkService marksService;

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private TeacherDao teacherrepo;

    // ============================
    // 🏠 Teacher Dashboard
    // ============================
    @GetMapping("/teacher-dashboard")
    public String showDashboard(HttpSession session, Model model) {
        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
        if (teacher == null)
            return "redirect:/index";

        List<Subject> teacherSubjects = teacherser.getSubjectsByTeacher(teacher.getTeacherId());
        if (teacherSubjects == null)
            teacherSubjects = new ArrayList<>();

        List<StudentRegistration> students = studentser.getAllStudents();
        List<Attendence> attendanceList = attendenceser.getAllAttendance();

        model.addAttribute("teacher", teacher);
        model.addAttribute("teacherSubjects", teacherSubjects);
        model.addAttribute("studentList", students);
        model.addAttribute("attendanceList", attendanceList);
        model.addAttribute("defaultSemester", "Sem-1");

        return "teacherDashboard";
    }

    // ============================
    // 🧾 Register Teacher
    // ============================
    @GetMapping("/register-teacher-reg")
    public String showTeacherForm() {
        return "teacherRegistration";
    }

    @PostMapping("/register-teacher")
    public String registerTeacher(@ModelAttribute TeacherRegistration teacher, Model model) {
        teacherrepo.save(teacher);
        model.addAttribute("msg", "Teacher registered successfully!");
        model.addAttribute("teacher", teacher);
        return "teacherRegistered";
    }

    // ============================
    // 📅 Save or Update Attendance
    // ============================
    @PostMapping("/teacher/submitAttendance")
    public String submitAttendance(HttpSession session, HttpServletRequest request) {
        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
        if (teacher == null)
            return "redirect:/index";

        String[] studentIds = request.getParameterValues("studentIds");
        if (studentIds != null) {
            for (String studIdStr : studentIds) {
                if (studIdStr == null || studIdStr.trim().isEmpty())
                    continue;

                Long studId = Long.parseLong(studIdStr);
                String status = request.getParameter("attendance_" + studId);
                String rollStr = request.getParameter("rollno_" + studId);

                int rollNo = 0;
                try {
                    if (rollStr != null && !rollStr.trim().isEmpty()) {
                        rollNo = Integer.parseInt(rollStr);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid roll number for student ID: " + studId);
                }

                if (status != null && !status.trim().isEmpty()) {
                    Attendence att = new Attendence();
                    att.setStudentId(studId);
                    att.setRollNo(rollNo);
                    att.setTeacherId(teacher.getTeacherId());
                    att.setStatus(status);
                    att.setDate(java.time.LocalDate.now());
                    attendenceser.saveAttendance(att);
                }
            }
        }

        return "redirect:/teacher-dashboard?success=attendance_saved";
    }

    // ============================
    // 📘 Assign Subject Page
    // ============================
    @GetMapping("/assign-subject")
    public String showAssignSubjectPage(Model model) {
        model.addAttribute("teachers", teacherser.getAllTeachers());
        model.addAttribute("subjects", subjectService.getAllSubjects());
        return "assignSubject";
    }

    @PostMapping("/assign-subject")
    public String assignSubject(@RequestParam("teacherId") int teacherId, @RequestParam("subjectId") int subjectId) {
        subjectService.assignSubjectToTeacher(subjectId, teacherId);
        return "redirect:/assign-subject?success=true";
    }

    // ============================
    // 🧮 Add Marks Form
    // ============================
    @GetMapping("/teacher/addMarks")
    public String showAddMarksForm(HttpSession session, Model model) {
        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
        if (teacher == null)
            return "redirect:/index";

        List<StudentRegistration> allStudents = studentser.getAllStudents();
        model.addAttribute("students", allStudents);

        List<Subject> teacherSubjects = teacherser.getSubjectsByTeacher(teacher.getTeacherId());
        System.out.println("Subjects for teacher: " + teacherSubjects); // Debugging line
        model.addAttribute("teacherSubjects", teacherSubjects);
        model.addAttribute("marks", new Marks());

        return "addMarks";
    }

    // ============================
    // 💾 Save Marks
    // ============================
    @PostMapping("/teacher/saveMarks")
    public String saveMarks(@RequestParam Map<String, String> params, HttpSession session) {
        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
        if (teacher == null)
            return "redirect:/index";

        String subjectName = params.get("subjectName");
        String semester = params.get("semester");
        String examType = params.get("examType");

        Long subjectId = null;
        try {
            subjectId = Long.parseLong(params.get("subjectId"));
        } catch (Exception e) {
            System.out.println("⚠️ Subject ID is missing or invalid.");
        }

        for (String key : params.keySet()) {
            if (key.startsWith("marks_")) {
                Long studentId = Long.parseLong(key.split("_")[1]);
                int marks = Integer.parseInt(params.get(key));

                Marks mark = new Marks();
                mark.setStudentId(studentId);
                mark.setTeacherId(teacher.getTeacherId());
                mark.setSubjectId(subjectId);
                mark.setSubjectName(subjectName);
                mark.setSemester(semester);
                mark.setExamType(examType);
                mark.setMarks(marks);

                marksService.saveMarks(mark);
            }
        }

        return "redirect:/teacher-dashboard?success=marks_saved";
    }

    // ============================
    // 📊 View Marks
    // ============================
    @GetMapping("/teacher/viewMarks")
    public String viewMarks(Model model, HttpSession session) {
        TeacherRegistration teacher = (TeacherRegistration) session.getAttribute("teacher");
        if (teacher == null)
            return "redirect:/index";

        model.addAttribute("marksList", marksService.getMarksByTeacher(teacher.getTeacherId()));
        return "viewMarks";
    }
}
