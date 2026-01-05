package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import pojo.Dept;
import util.DBUtil;

public class DeptDao {
	public void insertOne(Dept d) throws SQLException {
		Connection conn = DBUtil.getConnection();
		String sql = " insert into dept (did,dname) values(?,?)";
		PreparedStatement pst = conn.prepareStatement(sql);
		pst.setString(1, d.getDid());
		pst.setString(2, d.getDname());

		pst.executeUpdate();
		conn.close();

	}

	public void updateOne(Dept d, String did) throws SQLException { // 根据学号修改
		Connection conn = DBUtil.getConnection();
		String sql = "update dept set dname=?  where did=?";
		PreparedStatement pst = conn.prepareStatement(sql);
		pst.setString(1, d.getDname());
		pst.setString(2, did);

		pst.executeUpdate(); // 执行修改
		conn.close();
	}

	public void deleteOne(String did) throws SQLException {
		Connection conn = DBUtil.getConnection();
		String sql = " delete from dept where did=?";
		PreparedStatement pst = conn.prepareStatement(sql);
		pst.setString(1, did);

		pst.executeUpdate();
		conn.close();

	}

	public HashMap<String, String> getmap() throws SQLException {
		HashMap<String, String> map = new HashMap<String, String>();

		Connection conn = DBUtil.getConnection();
		String sql = "select * from dept";

		PreparedStatement pst = conn.prepareStatement(sql);
		ResultSet rs = pst.executeQuery();
		while (rs.next()) {
			String did = rs.getString("did");
			String dname = rs.getString("dname");
			map.put(did, dname);
		}
		rs.close();
		conn.close();
		return map;
	}

	public ArrayList<Dept> getAll() throws SQLException {
		ArrayList<Dept> v = new ArrayList<Dept>();
		Connection conn = DBUtil.getConnection();
		String sql = "select * from dept order by did";

		PreparedStatement pst = conn.prepareStatement(sql);
		ResultSet rs = pst.executeQuery();
		while (rs.next()) {
			String did = rs.getString("did");
			String dname = rs.getString("dname");
			v.add(new Dept(did, dname));
		}
		rs.close();
		return v;
	}
}
