package com.emergency_alert_system.service;

import java.sql.SQLException;

import org.apache.catalina.User;

import com.emergency_alert_system.dao.AdminDAO;
import com.emergency_alert_system.dto.UserDTO;
  
public class AdminService {
	
	
	private AdminDAO adminDAO;
	
	public AdminService(AdminDAO adminDAO) {
		this.adminDAO = adminDAO;
	}
	
	
	  public int update(UserDTO userDTO) throws ClassNotFoundException, SQLException {
		return adminDAO.update(userDTO);
		
	}
	  
	  public UserDTO findUserById(int id) throws ClassNotFoundException, SQLException {
			return adminDAO.findUserById(id);
			
		}
	  
	  public int deleteUserById(int id) throws ClassNotFoundException, SQLException {
			return adminDAO.DeleteById(id);
			
		}
	  
	  public UserDTO findUserByMobileNo(String mobileNo) throws ClassNotFoundException, SQLException {
			return adminDAO.findByMobileNo(mobileNo);
			
		}
}
