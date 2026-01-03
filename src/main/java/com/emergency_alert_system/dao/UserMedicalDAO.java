package com.emergency_alert_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.util.DBUtils;
 
public class UserMedicalDAO {

//	+--------------------------+--------------+------+-----+---------+----------------+
//	| Field                    | Type         | Null | Key | Default | Extra          |
//	+--------------------------+--------------+------+-----+---------+----------------+
//	| id                       | int          | NO   | PRI | NULL    | auto_increment |
//	| user_id                  | int          | NO   | MUL | NULL    |                |
//	| height                   | float        | YES  |     | NULL    |                |
//	| weight                   | float        | YES  |     | NULL    |                |
//	| age                      | int          | YES  |     | NULL    |                |
//	| blood_group              | varchar(5)   | YES  |     | NULL    |                |
//	| allergies                | varchar(255) | YES  |     | NULL    |                |
//	| emergency_contact_number | varchar(15)  | YES  |     | NULL    |                |
//	| medical_condition        | varchar(255) | YES  |     | NULL    |                |
//	| report_file              | varchar(255) | YES  |     | NULL    |                |
//	+--------------------------+--------------+------+-----+---------+----------------+
	
	
	
	
	private String Q_INSERT_USER_MEDICAL_DETAILS = "insert into user_medical_details (user_id,height,weight,age,blood_group,allergies,emergency_contact_number,medical_condition,report_file) values(?,?,?,?,?,?,?,?,?)";
	private String Q_FIND_MEDICAL_DETAILS_BY_ID = "select  * from user_medical_details where user_id=?";
	private String Q_UPDATE_MEDICAL_DETAILS = "update user_medical_details set height=?,weight=?,age=?,emergency_contact_number=?,medical_condition=?,report_file=? where user_id=?";
 	private String Q_DELETE_DETAILS_BY_ID = "delete from user_medical_details where user_id=?";
	
	private DBUtils dbUtils;
	
	public UserMedicalDAO(DBUtils dbUtils) {
		 this.dbUtils = dbUtils;
	}
	
	public int saveMedicalDetails(UserDTO userDTO) throws SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		int count = 0;
		
		try {
			connection = dbUtils.getConnection();
			
			pstmt = connection.prepareStatement(Q_INSERT_USER_MEDICAL_DETAILS);
			
			pstmt.setInt(1, userDTO.getUserId());
			pstmt.setFloat(2, userDTO.getHeight());
			pstmt.setFloat(3, userDTO.getWeight());
			pstmt.setInt(4, userDTO.getAge());
			pstmt.setString(5, userDTO.getBlood_Group());
			pstmt.setString(6, userDTO.getAllergies());
			pstmt.setString(7, userDTO.getEmergency_contact());
			pstmt.setString(8, userDTO.getMedical_condition());
			pstmt.setString(9, userDTO.getReport_file());
			
			count = pstmt.executeUpdate();
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		finally {
			dbUtils.close(connection, pstmt);
		}
		return count;
		
	}
	
	public UserDTO findMedicalDetailsById(int userId) throws SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		
		ResultSet rs = null;
		UserDTO userDTO = null;
		try {
			connection = dbUtils.getConnection();
			
			pstmt = connection.prepareStatement(Q_FIND_MEDICAL_DETAILS_BY_ID);
			
			pstmt.setInt(1,  userId);
			rs = pstmt.executeQuery();
	 
			if(rs.next()) {
				userDTO = new UserDTO();
				userDTO.setId(rs.getInt("id"));
				userDTO.setUserId(Integer.parseInt(rs.getString("user_id")));
				userDTO.setHeight(Float.parseFloat(rs.getString("height")));
				userDTO.setWeight(Float.parseFloat(rs.getString("weight")));
				userDTO.setAge(Integer.parseInt(rs.getString("age")));
	 		    userDTO.setBlood_Group(rs.getString("blood_group"));
			    userDTO.setAllergies(rs.getString("allergies"));
				userDTO.setEmergency_contact(rs.getString("emergency_contact_number"));
				userDTO.setMedical_condition(rs.getString("medical_condition"));
				userDTO.setReport_file(rs.getString("report_file"));
			}
			
			
		 
			
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		finally {
			dbUtils.close(connection, pstmt);
		}
		return userDTO;
	 
		
	}
	
	public int update(UserDTO userDTO) throws SQLException, ClassNotFoundException {
		Connection connection = dbUtils.getConnection();
		PreparedStatement pstmt = connection.prepareStatement(Q_UPDATE_MEDICAL_DETAILS);
		pstmt.setFloat(1, userDTO.getHeight());
		pstmt.setFloat(2, userDTO.getWeight());
		pstmt.setInt(3, userDTO.getAge());
		pstmt.setString(4, userDTO.getEmergency_contact());
		pstmt.setString(5, userDTO.getMedical_condition());
		pstmt.setString(6, userDTO.getReport_file());
		pstmt.setInt(7, userDTO.getUserId());

		int count = pstmt.executeUpdate();

		dbUtils.close(connection, pstmt);
		return count;
	}
	
	public int deleteById(int id) throws ClassNotFoundException, SQLException {
		Connection connection = null;
		PreparedStatement pstmt = null;
		int count = 0;

		try {
			connection = dbUtils.getConnection();
			pstmt = connection.prepareStatement(Q_DELETE_DETAILS_BY_ID);
			pstmt.setInt(1, id);

			count = pstmt.executeUpdate();

		} catch (Exception e) {
			throw e;
		} finally {
			dbUtils.close(connection, pstmt);
		}

		return count;

	}
	 

	
	
	
}
