package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import pojo.Book;
import pojo.BookType;
import util.DBUtil;

public class BookTypeDao {
	public List<BookType> getAll() throws SQLException {
		List<BookType> list = new ArrayList<BookType>();
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String sql = " select * from booktype ";
		pstmt = conn.prepareStatement(sql);
		rs = pstmt.executeQuery();
		while (rs.next()) {
			BookType booktype = new BookType();
			booktype.setTcode(rs.getString("tcode"));
			booktype.setTname(rs.getString("tname"));
			list.add(booktype);
		}
		return list;
	}

	public void insertOne(BookType bookType) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "insert into  booktype (tcode,tname) values (?,?)";

		pstmt = conn.prepareStatement(sql);

		pstmt.setString(1, bookType.getTcode());
		pstmt.setString(2, bookType.getTname());
		
		pstmt.executeUpdate();
	}
	
	public void deleteOne(String tcode) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;

		String sql = "delete from booktype where tcode=?";
		pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, tcode);
		pstmt.executeUpdate();
	
	}
	public void updateOne(String tname, String  tcode) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "update booktype set tname=? where tcode=?";

		pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, tname);
		pstmt.setString(2, tcode);
		pstmt.executeUpdate();

	}
}

