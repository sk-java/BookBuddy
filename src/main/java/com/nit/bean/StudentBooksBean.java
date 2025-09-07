package com.nit.bean;

import java.util.Date;

public class StudentBooksBean {
	private int studentid;
	private int bookid;
	private Date borrowdate;
	private Date returndate;
	private String status;
	private String bookName; // for JOIN in JSP

	// Getters and setters
	public int getStudentid() {
		return studentid;
	}

	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}

	public int getBookid() {
		return bookid;
	}

	public void setBookid(int bookid) {
		this.bookid = bookid;
	}

	public Date getBorrowdate() {
		return borrowdate;
	}

	public void setBorrowdate(Date borrowdate) {
		this.borrowdate = borrowdate;
	}

	public Date getReturndate() {
		return returndate;
	}

	public void setReturndate(Date returndate) {
		this.returndate = returndate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	@Override
	public String toString() {
		return "StudentBooksBean [studentid=" + studentid + ", bookid=" + bookid + ", borrowdate=" + borrowdate
				+ ", returndate=" + returndate + ", status=" + status + ", bookName=" + bookName + "]";
	}

}
