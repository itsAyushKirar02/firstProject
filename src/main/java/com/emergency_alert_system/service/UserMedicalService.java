package com.emergency_alert_system.service;

import java.sql.SQLException;

import com.emergency_alert_system.dao.UserDAO;
import com.emergency_alert_system.dao.UserMedicalDAO;
import com.emergency_alert_system.dto.UserDTO;

public class UserMedicalService {

	private UserMedicalDAO userMedicalDAO;

	public   UserMedicalService(UserMedicalDAO userMedicalDAO) {
		 this.userMedicalDAO = userMedicalDAO;
	 
	}
	
	
	public int saveMedicalInfo(UserDTO  userDTO) throws SQLException {
		return userMedicalDAO.saveMedicalDetails(userDTO);
		
	}
	public UserDTO getMedicalInfoById(int userId) throws SQLException {
		return userMedicalDAO.findMedicalDetailsById(userId);
		
	}
	public int updateMedicalInfo(UserDTO userDTO) throws SQLException, ClassNotFoundException {
		return userMedicalDAO.update(userDTO);
	}
	public int deleteMedicalDetailsById(int id) throws Exception {
		return userMedicalDAO.deleteById(id);
	}
	
}
