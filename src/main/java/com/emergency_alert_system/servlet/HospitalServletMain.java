package com.emergency_alert_system.servlet;

import com.emergency_alert_system.dao.HospitalDAO;
import com.emergency_alert_system.dto.HospitalDTO;
import com.emergency_alert_system.service.HospitalService;
import com.emergency_alert_system.util.DBUtils;
 
public class HospitalServletMain {

	private HospitalService hospitalService;
	
	public HospitalServletMain() {
		DBUtils dbUtils = new DBUtils();
		HospitalDAO hospitalDAO = new HospitalDAO(dbUtils);
		this.hospitalService = new HospitalService(hospitalDAO);
	}
	
	public void save() {
		HospitalDTO hospitalDTO = new HospitalDTO();
		
		//hospitalDTO.setName();
				
		
		
	}
	
	
}
