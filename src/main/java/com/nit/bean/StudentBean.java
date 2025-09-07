package com.nit.bean;

import java.io.Serializable;

public class StudentBean implements Serializable {
	private int studentId;
	private String firstName;
	private String lastName;
	private String fullName;
	private String email;
	private String phone;
	private String password;

	public StudentBean() {
	}

	public StudentBean(int studentId, String firstName, String lastName, String fullName, String email, String phone,
			String password) {
		this.studentId = studentId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
		this.password = password;
	}

	public int getStudentId() {
		return studentId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	@Override
	public String toString() {
		return "StudentBean [studentId=" + studentId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", fullName=" + fullName + ", email=" + email + ", phone=" + phone + ", password=" + password + "]";
	}

}
