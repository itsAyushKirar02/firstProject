package com.emergency_alert_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.emergency_alert_system.dto.AdminDTO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.util.DBUtils;

public class AdminDAO {

//	+----+------------+----------+
//	| id | username   | password |
//	+----+------------+----------+
//	|  1 | admin      | admin123 |
//	|  2 | superadmin | super123 |
//	+----+------------+----------+
	
	private String Q_UPDATE_USER = "update user set mobile_no=?,email=?,password=? where id=?";
	private String Q_FIND_USER_BY_ID = "select * from user where id=?";
	private String Q_FIND_BY_MOBILE = "select * from user where mobile_no=?";
	private String Q_DELETE_USER_BY_ID = "delete from user where id=?";
	private String Q_ADMIN_LOGIN = "select * from admin where username=? and password=? and role=?";
	private String Q_FIND_ALL_USER ="select * from user";
	
	
	private DBUtils dbUtils;

	   public AdminDAO(DBUtils dbUtils) {
		this.dbUtils = dbUtils;	
	}
	   
	   public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		   Connection connection = null;
		   PreparedStatement pstmt = null;
		   
		   
		  connection = dbUtils.getConnection();
		  
		  pstmt = connection.prepareStatement(Q_UPDATE_USER);
		  
		  
//		  pstmt.setString(1, userDTO.getName());
		  pstmt.setString(1, userDTO.getMobile_no());
		  pstmt.setString(2, userDTO.getEmail_id());
		  pstmt.setString(3, userDTO.getPassword());
		  pstmt.setInt(5, userDTO.getId());
		  
		    int count = pstmt.executeUpdate();
		    
		    dbUtils.close(connection, pstmt);
			return count;
		  
	   }
	   
	   public UserDTO findUserById(int id) throws ClassNotFoundException, SQLException {
			Connection connection = null;
			PreparedStatement pstmt = null;
			UserDTO userDTO = null;
			ResultSet rs = null;

			try {

				connection = dbUtils.getConnection();
				pstmt = connection.prepareStatement(Q_FIND_USER_BY_ID);
				pstmt.setInt(1, id);

				rs = pstmt.executeQuery();
				if (rs.next()) {
					userDTO = new UserDTO();
					userDTO.setId(rs.getInt("id"));
					userDTO.setName(rs.getString("name"));
					userDTO.setMobile_no(rs.getString("mobile_no"));
					userDTO.setEmail_id(rs.getString("email_id"));
					userDTO.setPassword(rs.getString("password"));
					userDTO.setRole(rs.getString("role"));

				}

			} catch (Exception e) {
				throw e;
			} finally {
				dbUtils.close(connection, pstmt);
			}
			return userDTO;

		}
	   public int DeleteById(int id) throws ClassNotFoundException, SQLException {
			Connection connection = null;
			PreparedStatement pstmt = null;
			int count = 0;

			try {
				connection = dbUtils.getConnection();
				pstmt = connection.prepareStatement(Q_DELETE_USER_BY_ID);
				pstmt.setInt(1, id);

				count = pstmt.executeUpdate();

			} catch (Exception e) {
				throw e;
			} finally {
				dbUtils.close(connection, pstmt);
			}

			return count;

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
				   userDTO.setRole(rs.getString("role"));
			 
			   }
			 
			   
		} catch (Exception e) {
			throw e;
		}finally {
			dbUtils.close(connection, pstmt);
		}
		return userDTO;
	 
	   }
	   
	   public AdminDTO login(String username, String password, String role) throws SQLException {
		   Connection connection = null;
		   PreparedStatement pstmt = null;
		   ResultSet rs = null;
		   AdminDTO adminDTO = null;
		   
		   try {
			connection = dbUtils.getConnection();
			
			pstmt = connection.prepareStatement(Q_ADMIN_LOGIN);
			pstmt.setString(1, username);
			pstmt.setString(2, password);
			pstmt.setString(3, role);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				adminDTO = new AdminDTO();
				adminDTO.setId(rs.getInt("id"));
				adminDTO.setUsername(rs.getString("username"));
				adminDTO.setPassword(rs.getString("password"));
				adminDTO.setRole("role");
			
			}
			 
		} catch (ClassNotFoundException e) {
	 		e.printStackTrace();
		} catch (SQLException e) {
	 		e.printStackTrace();
		}finally {
			dbUtils.close(connection, pstmt);
		}
		return adminDTO;
		   
		   
	   }
	   
	   public List<UserDTO> findAllUser() {
		   List<UserDTO> findAllUserList  = new ArrayList<UserDTO>();
		   Connection connection = null;
		   PreparedStatement pstmt = null;
		   ResultSet rs = null;
		   
		   try {
			connection = dbUtils.getConnection();
			
			pstmt = connection.prepareStatement(Q_FIND_ALL_USER);
			
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				UserDTO userDTO = new UserDTO();
				 userDTO.setId(rs.getInt("id"));
				userDTO.setName(rs.getString("name"));
				userDTO.setMobile_no(rs.getString("mobile_no"));
				userDTO.setEmail_id(rs.getString("email"));
				userDTO.setPassword(rs.getString("password"));
				userDTO.setAge(rs.getInt("age"));
//	 			userDTO.setEmergency_contact(rs.getString("emergency_contact"));
				findAllUserList.add(userDTO);
			}
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return findAllUserList;
	 
		   
		   
		   
		   
	   }
	
	
	
}
