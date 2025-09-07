package com.nit.bean;

import java.io.Serializable;

@SuppressWarnings("serial")
public class AdminBean implements Serializable {
	private String name;
	private String password;
	private String fName;
	private String lName;
	private String email;
	private String phNo;

	public AdminBean() {
		super();
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPhNo(String phNo) {
		this.phNo = phNo;
	}

	public String getName() {
		return name;
	}

	public String getPassword() {
		return password;
	}

	public String getfName() {
		return fName;
	}

	public String getlName() {
		return lName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhNo() {
		return phNo;
	}

	@Override
	public String toString() {
		return "AdminBean [name=" + name + ", password=" + password + ", fName=" + fName + ", lName=" + lName
				+ ", email=" + email + ", phNo=" + phNo + "]";
	}

}
