package com.emergency_alert_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.catalina.User;

import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.util.DBUtils;
 
public class UserDAO {
//	+-------------------+--------------+------+-----+---------+----------------+
//	| Field             | Type         | Null | Key | Default | Extra          |
//	+-------------------+--------------+------+-----+---------+----------------+
//	| id                | int          | NO   | PRI | NULL    | auto_increment |
//	| name              | varchar(100) | NO   |     | NULL    |                |
//	| mobile_no         | varchar(20)  | NO   |     | NULL    |                |
//	| email             | varchar(100) | YES  | UNI | NULL    |                |
//	| password          | varchar(100) | NO   |     | NULL    |                |
//	| age               | int          | NO   |     | NULL    |                |
//	| blood_group       | varchar(10)  | NO   |     | NULL    |                |
//	| emergency_contact | varchar(15)  | NO   |     | NULL    |                |
//	+-------------------+--------------+------+-----+---------+----------------+
	
	private String Q_INSERT_USER = "insert into user (name,mobile_no,email,password,role) values (?,?,?,?,?)";
	private String Q_UPDATE_USER = "update user set mobile_no=?,email=?,password=?,emergency_contact=? where id=?";
	private String Q_FIND_BY_ID = "select * from user where id=?";
	private String Q_FIND_BY_MOBILE = "select * from user where mobile_no=?";
	private String Q_DELETE_BY_ID = "delete from user where id=?";
	private String Q_FIND_BY_USERNAME_PASSWORD = "select * from user where (mobile_no=? or email=?) and password=? and role=?";
	private String Q_FIND_ALL="select * from user";
	
	private DBUtils dbUtils;

   public UserDAO(DBUtils dbUtils) {
	this.dbUtils = dbUtils;	
}
   
   public int save(UserDTO userDTO) throws ClassNotFoundException, SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   int count = 0;
	   try {
		   connection = dbUtils.getConnection();
		   
		   pstmt = connection.prepareStatement(Q_INSERT_USER);
		   pstmt.setString(1, userDTO.getName());
		   pstmt.setString(2, userDTO.getMobile_no());
		   pstmt.setString(3, userDTO.getEmail_id());
		   pstmt.setString(4, userDTO.getPassword());
		   pstmt.setString(5, userDTO.getRole());
 		   
           count = pstmt.executeUpdate();		   
		   
	} catch (Exception e) {
		throw e;
	}
	   finally {
		dbUtils.close(connection, pstmt);
	}
	return count;
  
   }
   
   public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   
	   
	  connection = dbUtils.getConnection();
	  
	  pstmt = connection.prepareStatement(Q_UPDATE_USER);
	  
	  
//	  pstmt.setString(1, userDTO.getName());
	  pstmt.setString(1, userDTO.getMobile_no());
	  pstmt.setString(2, userDTO.getEmail_id());
	  pstmt.setString(3, userDTO.getPassword());
//	  pstmt.setInt(5, userDTO.getAge());
	//  pstmt.setString(6, userDTO.getBlood_group());
	  pstmt.setString(4, userDTO.getEmergency_contact());
	  pstmt.setInt(5, userDTO.getId());
	    int count = pstmt.executeUpdate();
	    
	    dbUtils.close(connection, pstmt);
		return count;
	  
   }
   
   public UserDTO findById(int id) throws ClassNotFoundException, SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   ResultSet rs = null;
	   UserDTO userDTO = null;
	   try {
		
		   connection = dbUtils.getConnection(); 
		   
		   pstmt = connection.prepareStatement(Q_FIND_BY_ID);
		   pstmt.setInt(1, id);
		   
		   rs = pstmt.executeQuery();
		   
		   
		   if(rs.next()) {
			userDTO = new UserDTO();
			userDTO.setId(rs.getInt("id"));
			userDTO.setName(rs.getString("name"));
			userDTO.setMobile_no(rs.getString("mobile_no"));
			userDTO.setEmail_id(rs.getString("email"));
			userDTO.setPassword(rs.getString("password"));
			userDTO.setAge(rs.getInt("age"));
	//		userDTO.setBlood_group(rs.getString("blood_group"));
			userDTO.setEmergency_contact(rs.getString("emergency_contact"));
		   }
	 
	} catch (Exception e) {
		throw e;
	}
	   finally {
		dbUtils.close(connection, pstmt);
	}
	return userDTO;
	 
   }
   
   public UserDTO findByMobileNo(String mobileNo) throws ClassNotFoundException, SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   ResultSet rs = null;
	   UserDTO userDTO = null;
	   
	   try {
		   connection = dbUtils.getConnection();
		   
		   pstmt = connection.prepareStatement(Q_FIND_BY_MOBILE);
		   
		   pstmt.setString(1, mobileNo);
		   rs = pstmt.executeQuery();
		   
		   while(rs.next()) {
			   userDTO = new UserDTO();
			   userDTO.setId(rs.getInt("id"));
			   userDTO.setName(rs.getString("name"));
			   userDTO.setMobile_no(rs.getString("mobile_no"));
			   userDTO.setEmail_id(rs.getString("email"));
			   userDTO.setPassword(rs.getString("password"));
			   userDTO.setAge(rs.getInt("age"));
			//   userDTO.setBlood_group(rs.getString("blood_group"));
			   userDTO.setEmergency_contact(rs.getString("emergency_contact"));
		   }
		 
		   
	} catch (Exception e) {
		throw e;
	}finally {
		dbUtils.close(connection, pstmt);
	}
	return userDTO;
 
   }
   
   public int deleteById(int id) throws ClassNotFoundException, SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   int count = 0;
	  	   
	   try {
		   connection = dbUtils.getConnection();
		   
		   pstmt = connection.prepareStatement(Q_DELETE_BY_ID);
		   pstmt.setInt(1, id);
		   
		 count = pstmt.executeUpdate();
		   
		   
	} catch (Exception e) {
		throw e;
	}finally {
		dbUtils.close(connection, pstmt);
	}
	return count;
 
   }
   
   public UserDTO login(String username, String password, String role) throws SQLException {
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   ResultSet rs = null;
	   UserDTO userDTO = null;
	   
	   try {
		connection = dbUtils.getConnection();
		
		pstmt = connection.prepareStatement(Q_FIND_BY_USERNAME_PASSWORD);
		pstmt.setString(1, username);
		pstmt.setString(2, username);
		pstmt.setString(3, password);
		pstmt.setString(4, role);
		
		rs = pstmt.executeQuery();
		
		if(rs.next()) {
			userDTO = new UserDTO();
			 userDTO.setId(rs.getInt("id"));
			userDTO.setName(rs.getString("name"));
			userDTO.setMobile_no(rs.getString("mobile_no"));
			userDTO.setEmail_id(rs.getString("email"));
			userDTO.setPassword(rs.getString("password"));
			userDTO.setRole("role");
		
		}
		 
	} catch (ClassNotFoundException e) {
 		e.printStackTrace();
	} catch (SQLException e) {
 		e.printStackTrace();
	}finally {
		dbUtils.close(connection, pstmt);
	}
	return userDTO;
	   
	   
   }
   public List<UserDTO> findAll() {
	   List<UserDTO> findAllList  = new ArrayList<UserDTO>();
	   Connection connection = null;
	   PreparedStatement pstmt = null;
	   ResultSet rs = null;
	   
	   try {
		connection = dbUtils.getConnection();
		
		pstmt = connection.prepareStatement(Q_FIND_ALL);
		
		rs = pstmt.executeQuery();
		
		while(rs.next()) {
			UserDTO userDTO = new UserDTO();
			 userDTO.setId(rs.getInt("id"));
			userDTO.setName(rs.getString("name"));
			userDTO.setMobile_no(rs.getString("mobile_no"));
			userDTO.setEmail_id(rs.getString("email"));
			userDTO.setPassword(rs.getString("password"));
			userDTO.setAge(rs.getInt("age"));
// 			userDTO.setEmergency_contact(rs.getString("emergency_contact"));
 			findAllList.add(userDTO);
		}
		
		
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return findAllList;
	   
	   
	   
	   
   }
   
   
   
   
   
   
   
   
   
   
   
   
   
 
}
