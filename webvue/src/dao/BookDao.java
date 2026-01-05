package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import pojo.Book;
import pojo.BookPara;
import pojo.BookType;
import pojo.User;
import pojo.UserPara;
import util.DBUtil;

public class BookDao {
	
	public boolean isBookExists(int bid) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String sql = " select count(*) from book where bid=?";
		pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, bid);
		rs = pstmt.executeQuery();
		rs.next();
		
		int count=rs.getInt(1);
		return count>=1?true:false;
		
	}
	
	public List<Book> getAll() throws SQLException {
		Connection conn = DBUtil.getConnection();
		QueryRunner runner= new QueryRunner();
		List<Book> list=null;
		String sql="select a.*,b.tname from book a,booktype b where a.bclass=b.tcode ";
		try {
			list=runner.query(conn, sql, new BeanListHandler<Book>(Book.class));
			
			conn.close();	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		return list;
	}
		public void insertOne(Book book) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "insert into  book (bid,isbn,bname,bclass,author,price,remainder,room) values (?,?,?,?,?,?,?,?)";
		pstmt = conn.prepareStatement(sql);

		pstmt.setString(1, book.getBid());
		pstmt.setString(2, book.getIsbn());
		pstmt.setString(3, book.getBname());
		pstmt.setString(4, book.getBclass());
		pstmt.setString(5,book.getAuthor());
		pstmt.setDouble(6, book.getPrice());
		pstmt.setInt(7, book.getRemainder());
		pstmt.setString(8, book.getRoom());
		
		pstmt.executeUpdate();
	}
	
	public void deleteOne(String  bid) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "delete from book where bid=?";
		pstmt = conn.prepareStatement(sql);

		pstmt.setString(1, bid);
		pstmt.executeUpdate();
	}
	
	public void updateOne(Book book,String bid) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "update book set bname=?,bclass=?,author=?,price=?,remainder=?,room=?,isbn=? where bid=?";

		pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, book.getBname());
		pstmt.setString(2, book.getBclass());
		pstmt.setString(3, book.getAuthor());
		pstmt.setDouble(4, book.getPrice());
		pstmt.setInt(5, book.getRemainder());
		pstmt.setString(6, book.getRoom());
		pstmt.setString(7, book.getIsbn());
		pstmt.setString(8, bid);
		
		pstmt.executeUpdate();

	}
	public List<Book> getQueryPageList(int pageSize, BookPara para) throws SQLException {
		int pageNo=para.getPageno();
		if(pageNo==0)pageNo=1;
		int firstIndex = pageSize * (pageNo - 1);

		Connection conn = DBUtil.getConnection();
						
		String sqlwhere="";
		
		if(para.getBname()!=null && !para.getBname().trim().equals("")) {
			sqlwhere=sqlwhere+ " and bname like '%"+para.getBname().trim()+"%'" ;
		}
		
		if(para.getAuthor()!=null && !para.getAuthor().trim().equals("")) {
			sqlwhere=sqlwhere+ " and author like '%"+para.getAuthor().trim()+"%'" ;
		}
		
		if(para.getBclass()!=null&&!para.getBclass().trim().equals("0")) {
			sqlwhere=sqlwhere+ " and bclass = '"+para.getBclass().trim()+"'" ;

		}
		String	sql = "select a.*,b.tname from book a,booktype b where a.bclass=b.tcode " +sqlwhere +" order by bid  ";
		sql=sql+" limit "+firstIndex+", "+pageSize;	
		QueryRunner runner= new QueryRunner();
		List<Book> list=runner.query(conn, sql, new BeanListHandler<Book>(Book.class));
		return list;
	}

	public int getQueryRecordCount(BookPara para)	throws SQLException {
		int recordCount = 0;
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		String sqlwhere="";
		
		if(para.getBname()!=null && !para.getBname().trim().equals("")) {
			sqlwhere=sqlwhere+ " and bname like '%"+para.getBname().trim()+"%'" ;
		}
		
		if(para.getAuthor()!=null && !para.getAuthor().trim().equals("")) {
			sqlwhere=sqlwhere+ " and author like '%"+para.getAuthor().trim()+"%'" ;
		}
		
		if(para.getBclass()!=null&&!para.getBclass().trim().equals("0")) {
			sqlwhere=sqlwhere+ " and bclass = '"+para.getBclass().trim()+"'" ;

		}
		
		String sql="";
		if(sqlwhere.equals(""))
			sql = "SELECT count(*) FROM book ";
		else
			sql = "SELECT count(*) FROM book where "+sqlwhere;
		
				
		pstmt = conn.prepareStatement(sql);
		rs = pstmt.executeQuery();
		if (rs.next())
			recordCount = rs.getInt(1);
		
		return recordCount;
	}
}
