package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import pojo.Book;
import pojo.BookPara;
import pojo.Cart;
import util.DBUtil;

public class CartDao {
	public void insertOne(Cart cart) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String sql = "insert into cart (uid,bid,intime) values (?,?,now())";
		pstmt = conn.prepareStatement(sql);

		pstmt.setInt(1, cart.getUid());
		pstmt.setString(2, cart.getBid());
		
		pstmt.executeUpdate();
	}
	public List<Cart> getQueryPageList(int pageSize,int pageNo,int uid) throws SQLException {
		if(pageNo==0)pageNo=1;
		int firstIndex = pageSize * (pageNo - 1);

		Connection conn = DBUtil.getConnection();
						
		String	sql = "select a.*,b.tname,c.* from book a,booktype b,cart c where a.bid=c.bid and a.bclass=b.tcode and c.uid=";
				sql=sql+uid+" order by intime desc ";
		sql=sql+" limit "+firstIndex+", "+pageSize;	
		QueryRunner runner= new QueryRunner();
		List<Cart> list=runner.query(conn, sql, new BeanListHandler<Cart>(Cart.class));
		return list;
	}

	public int getQueryRecordCount(int uid)	throws SQLException {
		int recordCount = 0;
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		String sql = "SELECT count(*) FROM cart where uid="+uid;
		
				
		pstmt = conn.prepareStatement(sql);
		rs = pstmt.executeQuery();
		if (rs.next())
			recordCount = rs.getInt(1);
		
		return recordCount;
	}

}
