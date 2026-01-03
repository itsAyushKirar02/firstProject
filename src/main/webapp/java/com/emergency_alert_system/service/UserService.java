package com.emergency_alert_system.service;

import java.sql.SQLException;
import java.util.List;

import com.emergency_alert_system.dao.UserDAO;
import com.emergency_alert_system.dto.UserDTO;

public class UserService {

	private UserDAO userDAO;

	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}
	
	public int save(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		return userDAO.save(userDTO);
		
	}
	
	public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		return userDAO.update(userDTO);
		
	}
	public UserDTO findById(int id) throws ClassNotFoundException, SQLException {
		return userDAO.findById(id);
		
	}
	public UserDTO findByMobileNo(String mobileNo) throws ClassNotFoundException, SQLException {
		return userDAO.findByMobileNo(mobileNo);
		
	}
	public int deleteById(int id) throws ClassNotFoundException, SQLException {
		return userDAO.deleteById(id);
	}
	public UserDTO findByUsernamePassword(String username, String password, String role) throws SQLException {
		return userDAO.login(username, password, role);
		
	}
	public List<UserDTO> findByAll() throws SQLException {
		return userDAO.findAll();
		
	}
	
	
	
}
