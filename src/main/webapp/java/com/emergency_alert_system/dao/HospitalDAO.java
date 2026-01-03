package com.emergency_alert_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.emergency_alert_system.dto.HospitalDTO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.utils.DBUtils;
 
public class HospitalDAO {
//	+----------+--------------+------+-----+---------+----------------+
//	| Field    | Type         | Null | Key | Default | Extra          |
//	+----------+--------------+------+-----+---------+----------------+
//	| id       | int          | NO   | PRI | NULL    | auto_increment |
//	| name     | varchar(100) | NO   |     | NULL    |                |
//	| email    | varchar(100) | YES  | UNI | NULL    |                |
//	| contact  | varchar(15)  | NO   | UNI | NULL    |                |
//	| location | varchar(255) | NO   |     | NULL    |                |
//	   role
	//password
	
	private  DBUtils dbUtils;
 	
	public HospitalDAO(DBUtils dbUtils) {
		 this.dbUtils = dbUtils;
	}

	private String Q_INSERT_HOSPITAL = "insert into hospital (name,contact,email,password,role) values (?,?,?,?,?)";
	private String Q_FIND_BY_USERNAME_PASSWORD = "select * from hospital where (contact=? or email=?) and password=? and role=?";
	
	public int save(HospitalDTO hospitalDTO) throws SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		int count = 0;
		
		try {
			connection = dbUtils.getConnection();
			pstmt = connection.prepareStatement(Q_INSERT_HOSPITAL);
			
			pstmt.setString(1, hospitalDTO.getName());
			pstmt.setString(2, hospitalDTO.getContact());
			pstmt.setString(3, hospitalDTO.getEmail());
			pstmt.setString(4, hospitalDTO.getPassword());
			pstmt.setString(5, hospitalDTO.getRole());
			
			count = pstmt.executeUpdate();
			
		} catch (Exception e) {
 			e.printStackTrace();
		}
		
		finally {
			dbUtils.close(connection, pstmt);;
		}
		return count;  
		
		
		
	}
	
	
	public HospitalDTO login(String username, String password, String role) throws SQLException {
		   Connection connection = null;
		   PreparedStatement pstmt = null;
		   ResultSet rs = null;
		   HospitalDTO hospitalDTO = null;
		   
		   try {
			connection = dbUtils.getConnection();
			
			pstmt = connection.prepareStatement(Q_FIND_BY_USERNAME_PASSWORD);
			pstmt.setString(1, username);
			pstmt.setString(2, username);
			pstmt.setString(3, password);
			pstmt.setString(4, role);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				hospitalDTO = new HospitalDTO();
				hospitalDTO.setId(rs.getInt("id"));
				hospitalDTO.setName(rs.getString("name"));
				hospitalDTO.setContact(rs.getString("mobileNumber"));
				hospitalDTO.setEmail(rs.getString("email"));
				hospitalDTO.setPassword(rs.getString("password"));
				hospitalDTO.setRole("role");
			
			}
			 
		} catch (ClassNotFoundException e) {
	 		e.printStackTrace();
		} catch (SQLException e) {
	 		e.printStackTrace();
		}finally {
			dbUtils.close(connection, pstmt);
		}
		return hospitalDTO;
		   
		   
	   }
	
	
	
	
}
