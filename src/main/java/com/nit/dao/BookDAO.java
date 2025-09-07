package com.nit.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.nit.bean.BookBean;
import com.nit.bean.StudentBooksBean;
import com.nit.utility.DBUtil;

import jakarta.servlet.ServletContext;

public class BookDAO {

	private Connection getConnection() throws Exception {
		InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties");

		Properties props = new Properties();
		props.load(input);

		String dbDriver = props.getProperty("DB_DRIVER");
		String dbURL = props.getProperty("DB_URL");
		String dbUSN = props.getProperty("DB_USN");
		String dbPWD = props.getProperty("DB_PWD");

		Class.forName(dbDriver);
		return DriverManager.getConnection(dbURL, dbUSN, dbPWD);
	}

	public boolean insert(BookBean book) {
		String sql = "INSERT INTO bookDetails(bookid, bookname, authorname, bookprice, bookqty) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, book.getBookId());
			ps.setString(2, book.getBookName());
			ps.setString(3, book.getAuthorName());
			ps.setDouble(4, book.getBookPrice());
			ps.setInt(5, book.getBookQuantity());
			return ps.executeUpdate() == 1;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public BookBean getBookById(long bookId) {
		String sql = "SELECT bookid, bookname, authorname, bookprice, bookqty FROM bookDetails WHERE bookid=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, (int) bookId);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					BookBean book = new BookBean();
					book.setBookId(rs.getInt(1));
					book.setBookName(rs.getString(2));
					book.setAuthorName(rs.getString(3));
					book.setBookPrice(rs.getDouble(4));
					book.setBookQuantity(rs.getInt(5));
					return book;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public ArrayList<BookBean> getBooks() {
		ArrayList<BookBean> bookList = new ArrayList<>();
		String sql = "SELECT * FROM bookDetails ORDER BY bookid";

		try (Connection con = getConnection();
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				BookBean book = new BookBean();
				book.setBookId(rs.getInt("bookid"));
				book.setBookName(rs.getString("bookname"));
				book.setAuthorName(rs.getString("authorname"));
				book.setBookPrice(rs.getDouble("bookprice"));
				book.setBookQuantity(rs.getInt("bookqty"));
				bookList.add(book);
			}
			System.out.println("Books fetched: " + bookList.size()); // ✅ Log count

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bookList;
	}

	public boolean update(BookBean book) {
		String sql = "UPDATE bookDetails SET bookname=?, authorname=?, bookprice=?, bookqty=? WHERE bookId=?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, book.getBookName());
			ps.setString(2, book.getAuthorName());
			ps.setDouble(3, book.getBookPrice());
			ps.setInt(4, book.getBookQuantity());
			ps.setInt(5, book.getBookId());
			return ps.executeUpdate() == 1;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean delete(int bookId) {
		String deleteFromStudentBooks = "DELETE FROM studentbooks WHERE bookid = ?";
		String deleteFromBooks = "DELETE FROM bookdetails WHERE bookid = ?";
		try (Connection con = getConnection()) {
			con.setAutoCommit(false); // Begin transaction

			try (PreparedStatement ps1 = con.prepareStatement(deleteFromStudentBooks);
					PreparedStatement ps2 = con.prepareStatement(deleteFromBooks)) {

				ps1.setInt(1, bookId);
				ps1.executeUpdate(); // Delete child records first

				ps2.setInt(1, bookId);
				int rows = ps2.executeUpdate(); // Then delete from books

				con.commit(); // All good, commit changes
				return rows == 1;
			} catch (Exception e) {
				con.rollback(); // On error, rollback transaction
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	// Get total count of books
	public int getTotalBooksCount() {
		int count = 0;
		String sql = "SELECT COUNT(*) FROM books";

		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	// get available book
	public List<BookBean> getAvailableBooks() {
		List<BookBean> list = new ArrayList<>();

		try (Connection con = getConnection();
				PreparedStatement ps = con.prepareStatement("SELECT * FROM bookdetails WHERE bookQty > 0");
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				BookBean book = new BookBean();
				book.setBookId(rs.getInt("bookid"));
				book.setBookName(rs.getString("bookname"));
				book.setAuthorName(rs.getString("authorname"));
				book.setBookPrice(rs.getDouble("bookprice"));
				book.setBookQuantity(rs.getInt("bookqty"));

				list.add(book);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	/*
	 * // Borrow book public boolean borrowBook(int bookId, int studentId) { boolean
	 * success = false; try (Connection con = getConnection()) {
	 * con.setAutoCommit(false);
	 * 
	 * PreparedStatement ps1 =
	 * con.prepareStatement("SELECT bookqty FROM bookdetails WHERE bookid = ?");
	 * ps1.setInt(1, bookId); ResultSet rs = ps1.executeQuery();
	 * 
	 * if (rs.next() && rs.getInt("bookqty") > 0) { // 1. Reduce quantity
	 * PreparedStatement ps2 = con.
	 * prepareStatement("UPDATE bookdetails SET bookqty = bookqty - 1 WHERE bookid = ?"
	 * ); ps2.setInt(1, bookId); ps2.executeUpdate();
	 * 
	 * // 2. Insert borrow record with returndate = SYSDATE + 7 PreparedStatement
	 * ps3 = con.prepareStatement(
	 * "INSERT INTO studentbooks(studentid, bookid, borrowdate, returndate) " +
	 * "VALUES (?, ?, SYSDATE, SYSDATE + 7)"); ps3.setInt(1, studentId);
	 * ps3.setInt(2, bookId); ps3.executeUpdate();
	 * 
	 * con.commit(); success = true; }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return success; }
	 */

	/*
	 * public List<StudentBooksBean> getBorrowedBooks(int studentId) {
	 * List<StudentBooksBean> list = new ArrayList<>(); try (Connection con =
	 * getConnection()) { PreparedStatement ps = con.prepareStatement(
	 * "SELECT sb.*, bd.bookname FROM studentbooks sb " +
	 * "JOIN bookdetails bd ON sb.bookid = bd.bookid " + "WHERE sb.studentid = ?");
	 * ps.setInt(1, studentId);
	 * 
	 * ResultSet rs = ps.executeQuery(); while (rs.next()) { StudentBooksBean bean =
	 * new StudentBooksBean(); bean.setStudentid(rs.getInt("studentid"));
	 * bean.setBookid(rs.getInt("bookid"));
	 * bean.setBorrowdate(rs.getDate("borrowdate"));
	 * bean.setReturndate(rs.getDate("returndate"));
	 * bean.setStatus(rs.getString("status"));
	 * bean.setBookName(rs.getString("bookname")); list.add(bean); } } catch
	 * (Exception e) { e.printStackTrace(); } return list; }
	 */

	public List<StudentBooksBean> getBorrowedBooksByStudentId(int studentId) {
		List<StudentBooksBean> list = new ArrayList<>();
		String sql = """
				    SELECT sb.bookid, bd.bookname, sb.borrowdate, sb.returndate, sb.status
				    FROM studentbooks sb
				    JOIN bookdetails bd ON sb.bookid = bd.bookid
				    WHERE sb.studentid = ?
				    ORDER BY sb.borrowdate DESC
				""";

		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, studentId);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				StudentBooksBean sbb = new StudentBooksBean();
				sbb.setBookid(rs.getInt("bookid"));
				sbb.setBookName(rs.getString("bookname"));
				sbb.setBorrowdate(rs.getDate("borrowdate"));
				sbb.setReturndate(rs.getDate("returndate"));
				sbb.setStatus(rs.getString("status"));
				list.add(sbb);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	// Check if already borrowed by student
	public boolean isAlreadyBorrowed(int bookId, int studentId) {
		String sql = "SELECT COUNT(*) FROM studentbooks WHERE studentid = ? AND bookid = ? AND status = 'BORROWED'";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, studentId);
			ps.setInt(2, bookId);
			ResultSet rs = ps.executeQuery();
			if (rs.next() && rs.getInt(1) > 0) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	// Actual Borrow Logic
	public boolean borrowBook(int bookId, int studentId) {
		boolean status = false;
		try (Connection con = getConnection()) {
			con.setAutoCommit(false);

			// 1. Insert record into studentbooks
			String insertSQL = "INSERT INTO studentbooks (studentid, bookid, borrowdate, returndate, status) "
					+ "VALUES (?, ?, SYSDATE, SYSDATE + 7, 'BORROWED')";
			try (PreparedStatement ps1 = con.prepareStatement(insertSQL)) {
				ps1.setInt(1, studentId);
				ps1.setInt(2, bookId);
				ps1.executeUpdate();
			}

			// 2. Update book quantity
			try (PreparedStatement ps2 = con
					.prepareStatement("UPDATE bookdetails SET bookqty = bookqty - 1 WHERE bookid = ?")) {
				ps2.setInt(1, bookId);
				ps2.executeUpdate();
			}

			con.commit();
			status = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	public List<Integer> getCurrentlyBorrowedBookIds(int studentId) {
		List<Integer> list = new ArrayList<>();
		String sql = "SELECT bookid FROM studentbooks WHERE studentid = ? AND status = 'BORROWED'";

		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, studentId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(rs.getInt("bookid"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public static int getBorrowedBookCount(ServletContext context, int studentId) {
		int count = 0;
		try (Connection con = DBUtil.getConnection(context);
				PreparedStatement ps = con.prepareStatement(
						"SELECT COUNT(*) FROM studentbooks WHERE studentid = ? AND status = 'BORROWED'")) {

			ps.setInt(1, studentId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return count;
	}

	public boolean updateBookQuantity(int bookId, int newQuantity) {
		String query = "UPDATE bookdetails SET bookqty = ? WHERE bookid = ?";
		try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setInt(1, newQuantity);
			ps.setInt(2, bookId);

			return ps.executeUpdate() == 1;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
