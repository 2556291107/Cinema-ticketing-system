package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;


import pojo.User;
import pojo.UserPara;
import util.DBUtil;

public class UserDao {
	public User authlogin (String phone, String password) throws SQLException {
		Connection conn = DBUtil.getConnection();
		String sql = "select * from users where phone=? and upass=?";
		QueryRunner runner= new QueryRunner();
		Object[] para= {phone,password};
		User user=runner.query(conn, sql, new BeanHandler<User>(User.class),para);
		return user;

	}
	
	public void insertOne(User user) throws SQLException  {
		Connection conn= DBUtil.getConnection();
		String sql=" insert into users (uname,upass,uaddress,phone,gender,did,tconame,hobby) values(?,?,?,?,?,?,?,?)";
		PreparedStatement pst=conn.prepareStatement(sql);
		
		pst.setString(1,user.getUname());
		pst.setString(2,user.getUpass());
		pst.setString(3,user.getUaddress());
		pst.setString(4,user.getPhone());
		pst.setString(5,user.getGender());
		pst.setString(6, user.getDid());
		pst.setString(7, user.getTconame());
		pst.setString(8, user.getHobby());
			
		pst.executeUpdate();
		conn.close();
		
	}
	public List<User> getAll2() throws SQLException {
		Connection conn = DBUtil.getConnection();
		QueryRunner runner= new QueryRunner();
		List<User> list=null;
		String sql="select a.*,b.dname from users a,dept b where a.did=b.did ";
		try {
			list=runner.query(conn, sql, new BeanListHandler<User>(User.class));
			
			conn.close();	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		return list;
	}
	public List<User> getAll() throws SQLException {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		List<User> list = new ArrayList<User>();
		String sql = "SELECT * FROM users";
		pstmt = conn.prepareStatement(sql);
		rs = pstmt.executeQuery();
		while(rs.next()) {
			User user = new User();
			
			user.setUid(rs.getInt("uid"));
			user.setUname(rs.getString("uname"));
			user.setUpass(rs.getString("upass"));
			user.setUaddress(rs.getString("uaddress"));
			user.setPhone(rs.getString("phone"));
			user.setGender(rs.getString("gender"));
			user.setDid(rs.getString("did"));
			user.setTconame(rs.getString("tconame"));
			user.setHobby(rs.getString("hobby"));
	
			list.add(user);
		}
	
		rs.close();
		conn.close();
		return list;
	}
	
	public User getOne(int uid) throws SQLException   {
		Connection conn = DBUtil.getConnection();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		User user = new User();
		try {
			String sql = "SELECT * FROM users WHERE uid=?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, uid);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				user.setUid(uid);
				user.setUname(rs.getString("uname"));
				user.setUpass(rs.getString("upass"));
				user.setUaddress(rs.getString("uaddress"));
				user.setPhone(rs.getString("phone"));
				user.setGender(rs.getString("gender"));
				user.setDid(rs.getString("did"));
				user.setTconame(rs.getString("tconame"));
				user.setHobby(rs.getString("hobby"));
			}
		} catch (SQLException e) {
			//e.printStackTrace();
			throw e;
		} finally {
			DBUtil.closeJDBC(rs, pstmt, conn);
		}
		return user;
	}
	
	public void updateOne(User u,int uid) throws SQLException  {       //根据学号修改
		Connection conn= DBUtil.getConnection();
		String sql="update users set uname=?, uaddress=?,phone=?, gender=?, did=?, tconame=?,hobby=? where uid=?";
		PreparedStatement pst=conn.prepareStatement(sql);
		
		pst.setString(1, u.getUname());
		pst.setString(2, u.getUaddress());
		pst.setString(3, u.getPhone());
		pst.setString(4, u.getGender());
		pst.setString(5, u.getDid());
		pst.setString(6, u.getTconame());
		pst.setString(7, u.getHobby());
			
		pst.setInt(8, uid);
		
				
		pst.executeUpdate();  //执行修改
		conn.close();
	}
	public void deleteOne( int  uid) throws SQLException  {
		Connection conn= DBUtil.getConnection();
		String sql=" delete from users where uid=?";
		PreparedStatement pst=conn.prepareStatement(sql);
		pst.setInt(1, uid);
		
		pst.executeUpdate();
		conn.close();
		
	}
	
	public List<User> getQueryPageList(int pageSize,UserPara para) throws SQLException {
		int pageNo=para.getPageno();
		int firstIndex = pageSize * (pageNo - 1);
	
		Connection conn = DBUtil.getConnection();
		
		String sqlwhere="";
		if(para.getUname()!=null && !para.getUname().trim().equals("")) {
			sqlwhere=sqlwhere+ "and uname like '%"+para.getUname().trim()+"%'" ;
		}
		
		if(para.getUaddress()!=null && !para.getUaddress().trim().equals("")) {
			sqlwhere=sqlwhere+ "and uaddress like '%"+para.getUaddress().trim()+"%'" ;
		}
		
		
		if(para.getGender()!=null&&!para.getGender().trim().equals("")) {
			sqlwhere=sqlwhere+ " and gender like '%"+para.getGender().trim()+"%'" ;
		}
		
		if(para.getDid()!=null&&!para.getDid().trim().equals("0")) {
			sqlwhere=sqlwhere+ " and a.did = '"+para.getDid().trim()+"'" ;
		}
		if(para.getTconame()!=null&&!para.getTconame().trim().equals("")) {
			sqlwhere=sqlwhere+ " and tconame = '"+para.getTconame().trim()+"'" ;
		}
	
		String	sql = "select a.*,b.dname from users a,dept b where a.did=b.did " +sqlwhere +" order by uid  ";
		sql=sql+" limit "+firstIndex+", "+pageSize;	
		QueryRunner runner= new QueryRunner();
		List<User> list=runner.query(conn, sql, new BeanListHandler<User>(User.class));
		return list;
	}
	
	public int getQueryRecordCount(UserPara para) throws SQLException {
		Connection conn = DBUtil.getConnection();
		
		String sqlwhere="";
		if(para.getUname()!=null && !para.getUname().trim().equals("")) {
			sqlwhere=sqlwhere+ "and uname like '%"+para.getUname().trim()+"%'" ;
		}
		
		if(para.getUaddress()!=null && !para.getUaddress().trim().equals("")) {
			sqlwhere=sqlwhere+ "and uaddress like '%"+para.getUaddress().trim()+"%'" ;
		}
		
		
		if(para.getGender()!=null&&!para.getGender().trim().equals("")) {
			sqlwhere=sqlwhere+ " and gender like '%"+para.getGender().trim()+"%'" ;
		}
		
		if(para.getDid()!=null&&!para.getDid().trim().equals("0")) {
			sqlwhere=sqlwhere+ " and a.did = '"+para.getDid().trim()+"'" ;
		}
		if(para.getTconame()!=null&&!para.getTconame().trim().equals("")) {
			sqlwhere=sqlwhere+ " and tconame = '"+para.getTconame().trim()+"'" ;
		}
	
		String	sql = "select count(*) from users a,dept b where a.did=b.did " +sqlwhere +" order by uid  ";
		PreparedStatement pstmt =  conn.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();
		int recordCount=0;
		if (rs.next())
			recordCount = rs.getInt(1);
		
		return recordCount;
	}

	
}
