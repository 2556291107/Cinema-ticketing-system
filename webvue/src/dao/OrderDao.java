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
import pojo.Order;
import pojo.OrderPara;
import util.DBUtil;

public class OrderDao {
	public void insertOne(Order o) throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		String sql = "insert into  orders (uid,bid,quantity,price,amount,receiver,address,phone,otime,ptime) values (?,?,?,?,?,?,?,?,now(),now())";

		pstmt = conn.prepareStatement(sql);

		pstmt.setInt(1, o.getUid());
		pstmt.setInt(2, o.getBid());
		pstmt.setInt(3, o.getQuantity());
		pstmt.setDouble(4, o.getPrice());
		pstmt.setDouble(5, o.getAmount());
		pstmt.setString(6, o.getReceiver());
		pstmt.setString(7, o.getAddress());
		pstmt.setString(8, o.getPhone());

		pstmt.executeUpdate();
		conn.close();
	}

	public List<Order> getQueryPageList(int pageSize, OrderPara para) throws SQLException {
		int pageNo = para.getPageno();
		if (pageNo == 0)
			pageNo = 1;
		int firstIndex = pageSize * (pageNo - 1);

		Connection conn = DBUtil.getConnection();

		String sqlwhere = "";

		if (para.getBname() != null && !para.getBname().trim().equals("")) {
			sqlwhere = sqlwhere + " and bname like '%" + para.getBname().trim() + "%'";
		}

		if (para.getAuthor() != null && !para.getAuthor().trim().equals("")) {
			sqlwhere = sqlwhere + " and author like '%" + para.getAuthor().trim() + "%'";
		}

		if (para.getBclass() != null && !para.getBclass().trim().equals("0")) {
			sqlwhere = sqlwhere + " and bclass = '" + para.getBclass().trim() + "'";

		}
		if (para.getPhone() != null && !para.getPhone().trim().equals("")) {
			sqlwhere = sqlwhere + " and phone like '%" + para.getPhone().trim() + "%'";
		}
		if (para.getReceiver() != null && !para.getReceiver().trim().equals("")) {
			sqlwhere = sqlwhere + " and receiver like '%" + para.getReceiver().trim() + "%'";
		}
	
		//以后修改
		if (para.getUid()!= 0 ) {
			sqlwhere = sqlwhere + " and uid =" + para.getUid();
		}
				
		String sql = "select a.author,a.bname,b.tname,c.oid,c.price,c.amount,c.quantity,c.phone,c.receiver,c.address,"
				+ "c.otime,d.uname from book a,booktype b,orders c,users d where a.bid=c.bid and a.bclass=b.tcode and c.uid=d.uid ";
		
		sql=sql + sqlwhere + " order by c.uid,otime desc ";
		sql = sql + " limit " + firstIndex + ", " + pageSize;
		QueryRunner runner = new QueryRunner();
		List<Order> list = runner.query(conn, sql, new BeanListHandler<Order>(Order.class));
		return list;
	}
	public int getQueryRecordCount(OrderPara para) throws SQLException {
		Connection conn = DBUtil.getConnection();

		String sqlwhere = "";

		if (para.getBname() != null && !para.getBname().trim().equals("")) {
			sqlwhere = sqlwhere + " and bname like '%" + para.getBname().trim() + "%'";
		}

		if (para.getAuthor() != null && !para.getAuthor().trim().equals("")) {
			sqlwhere = sqlwhere + " and author like '%" + para.getAuthor().trim() + "%'";
		}

		if (para.getBclass() != null && !para.getBclass().trim().equals("0")) {
			sqlwhere = sqlwhere + " and bclass = '" + para.getBclass().trim() + "'";

		}
		if (para.getPhone() != null && !para.getPhone().trim().equals("")) {
			sqlwhere = sqlwhere + " and phone like '%" + para.getPhone().trim() + "%'";
		}
		if (para.getReceiver() != null && !para.getReceiver().trim().equals("")) {
			sqlwhere = sqlwhere + " and receiver like '%" + para.getReceiver().trim() + "%'";
		}
	
		//以后修改
		if (para.getUid()!= 0 ) {
			sqlwhere = sqlwhere + " and uid =" + para.getUid();
		}
				
		String sql = "select count(*) from book a,booktype b,orders c,users d where a.bid=c.bid and a.bclass=b.tcode and c.uid=d.uid ";
		sql=sql + sqlwhere ;
		
		PreparedStatement pstmt =  conn.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		int recordCount=0;
		if (rs.next())
			recordCount = rs.getInt(1);
		
		return recordCount;
	}
	
}
