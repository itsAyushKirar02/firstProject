package com.emergency_alert_system.service;

import java.sql.SQLException;

import com.emergency_alert_system.dao.HospitalDAO;
import com.emergency_alert_system.dto.HospitalDTO;

public class HospitalService {

	private HospitalDAO hospitalDAO;
	
	public HospitalService(HospitalDAO hospitalDAO) {
	 this.hospitalDAO = hospitalDAO;
	}
	
	public int save(HospitalDTO hospitalDTO) throws SQLException {
		return hospitalDAO.save(hospitalDTO);
		
	}
	
	public HospitalDTO findByUsernamePassword(String username, String password, String role) throws SQLException {
		return hospitalDAO.login(username, password,role);
		
	}
	
	
}
