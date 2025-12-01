package com.example.Student_Management_System.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


//@Controller
@Entity
public class StudentRegistration {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long studId;
	private String fname;
	private String username;
	private String password;
	private long rollno;
	private String course;
	private String semester;
	private String birthdate;
	private String gender;
	private long mobile;
	
	public StudentRegistration()
	{
		
	}

	
	public StudentRegistration(Long studId, String fname, String username, String password, long rollno,
			String course, String semester, String birthdate, String gender, long mobile) {
		super();
		this.studId = studId;
		this.fname = fname;
		this.username = username;
		this.password = password;
		this.rollno = rollno;
		this.course = course;
		this.semester = semester;
		this.birthdate = birthdate;
		this.gender = gender;
		this.mobile = mobile;
	}

	public Long getStudId() {
		return studId;
	}


	public void setStudId(Long studId) {
		this.studId = studId;
	}


	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getRollno() {
		return rollno;
	}

	public void setRollno(long rollno) {
		this.rollno = rollno;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getSemester() {
		return semester;
	}

	public void setSemester(String semester) {
		this.semester = semester;
	}

	public String getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(String birthdate) {
		this.birthdate = birthdate;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	@Override
	public String toString() {
		return "StudentRegistration [studId=" + studId + ", fname=" + fname + ", username=" + username + ", password="
				+ password + ", rollno=" + rollno + ", course=" + course + ", semester=" + semester + ", birthdate="
				+ birthdate + ", gender=" + gender + ", mobile=" + mobile + "]";
	}


	public void setExistingMarks(Object obtainedMarks) {
		// TODO Auto-generated method stub
		
	}
	

}
