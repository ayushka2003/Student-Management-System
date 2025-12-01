package com.example.Student_Management_System.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class TeacherRegistration {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long teacherId;
	private String name;
	private String username;
	private String password;
	private String department;
	private String qualification;
	private String dob;
	private long mobile;
	private String gender;
	
	public TeacherRegistration()
	{
		
	}

	
	public TeacherRegistration(long teacherId, String name, String username, String password, String department,
			String qualification, String dob, long mobile, String gender) {
		super();
		this.teacherId = teacherId;
		this.name = name;
		this.username = username;
		this.password = password;
		this.department = department;
		this.qualification = qualification;
		this.dob = dob;
		this.mobile = mobile;
		this.gender = gender;
	}


	public Long getTeacherId() {
		return teacherId;
	}

	public void setTeacherId(long teacherId) {
		this.teacherId = teacherId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "TeacherRegistration [teacherId=" + teacherId + ", name=" + name + ", username=" + username
				+ ", password=" + password + ", department=" + department + ", qualification=" + qualification
				+ ", dob=" + dob + ", mobile=" + mobile + ", gender=" + gender + "]";
	}	

}
