package com.example.Student_Management_System.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Student_Management_System.dao.StudentDao;
import com.example.Student_Management_System.dao.TeacherDao;
import com.example.Student_Management_System.model.LoginRequest;
import com.example.Student_Management_System.model.StudentRegistration;
import com.example.Student_Management_System.model.TeacherRegistration;
import com.example.Student_Management_System.service.StudentService;

@Controller
public class LoginController {

	@Autowired
	private TeacherDao teacherRepo;

	@Autowired
	private StudentDao studentRepo;

	@GetMapping("/login")
	public String showLoginPage() {
		return "index"; // login.jsp
	}

	@PostMapping("/login")
	public String login(@ModelAttribute LoginRequest loginRequest, Model model, HttpSession session) {
		String role = loginRequest.getRole();
		String username = loginRequest.getUsername();
		String password = loginRequest.getPassword();

		if ("teacher".equalsIgnoreCase(role)) {
			TeacherRegistration teacher = teacherRepo.findByUsernameAndPassword(username, password);
			if (teacher != null) {
				session.setAttribute("teacher", teacher);
				return "redirect:/teacher-dashboard";
			} else
				model.addAttribute("error", "Invalid Teacher Credentials");
		} else if ("student".equalsIgnoreCase(role)) {
			StudentRegistration student = studentRepo.findByUsernameAndPassword(username, password);
			if (student != null) {
//	                HttpSession session = null;
				session.setAttribute("student", student);
				return "redirect:/student-dashboard";
			} else {
				model.addAttribute("error", "Invalid Student Credentials");
			}
		}

		return "index";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate(); // Clear all session data
		return "index"; // Redirect to login page
	}

}
