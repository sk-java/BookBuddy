package com.nit.bean;

public class BookBean {

	private int bookId;
	private String bookName;
	private String authorName;
	private double bookPrice;
	private int bookQuantity;

	public BookBean() {

	}

	public BookBean(int bookId, String bookName, String authorName, double bookPrice, int bookQuantity) {
		super();
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.bookPrice = bookPrice;
		this.bookQuantity = bookQuantity;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	public void setBookPrice(double bookPrice) {
		this.bookPrice = bookPrice;
	}

	public void setBookQuantity(int bookQuantity) {
		this.bookQuantity = bookQuantity;
	}

	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public String getAuthorName() {
		return authorName;
	}

	public double getBookPrice() {
		return bookPrice;
	}

	public int getBookQuantity() {
		return bookQuantity;
	}

	@Override
	public String toString() {
		return "BookBean [bookId=" + bookId + ", bookName=" + bookName + ", authorName=" + authorName + ", bookPrice="
				+ bookPrice + ", bookQuantity=" + bookQuantity + "]";
	}

}
