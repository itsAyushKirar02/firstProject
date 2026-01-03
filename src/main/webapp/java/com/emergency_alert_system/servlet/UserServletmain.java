package com.emergency_alert_system.servlet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.emergency_alert_system.dao.UserDAO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.service.UserService;
import com.emergency_alert_system.utils.DBUtils;

public class UserServletmain {

	private UserService userService;

	public UserServletmain() {
		DBUtils dbUtils = new DBUtils();
		UserDAO userDAO = new UserDAO(dbUtils);
		this.userService  = new UserService(userDAO);
	}
	
	public void save() {
		UserDTO userDTO = new UserDTO();
		userDTO.setName("Ayush Varshney");
		userDTO.setMobile_no("6263332144");
		userDTO.setEmail_id("ayush12@gmail.com");
		userDTO.setPassword("ayush@v");
		userDTO.setAge(21);
	//	userDTO.setBlood_group("B+");
		userDTO.setEmergency_contact("7725046949");
		
		try {
			int count = userService.save(userDTO);
			if(count > 0) {
				System.out.println("User created successfully");
			}else {
				System.out.println("Failed to create User");
			}
			
			
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void update() {
		UserDTO userDTO = new UserDTO();
		userDTO.setId(4);
		userDTO.setMobile_no("7984567895");
		userDTO.setEmail_id("shadow@gmail.com");
		userDTO.setPassword("baba1234");
		userDTO.setEmergency_contact("9927557896");
		
		try {
			int count = userService.update(userDTO);
			
			if(count > 0) {
				System.out.println("User updated Successfully");
			}else {
				System.out.println("Failed to update User");
			}
			
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		
		
	}
	public void findByID() {
		int id = 4;
	 try {
		  UserDTO userDTO = userService.findById(id);
		if(userDTO!=null) {
			System.out.println("User Fetched Successfully");
			System.out.println("name: "+ userDTO.getName());
			System.out.println("mobile_no: "+ userDTO.getMobile_no());
			System.out.println("email_id: "+ userDTO.getEmail_id());
			System.out.println("age: "+ userDTO.getAge());
		//	System.out.println("blood_group: "+ userDTO.getBlood_group());
			System.out.println("emergency_contact: "+ userDTO.getEmergency_contact());
		}else {
			System.out.println("Unable to fetch user");
		}
		
		
	} catch (ClassNotFoundException e) {
 		e.printStackTrace();
	} catch (SQLException e) {
 		e.printStackTrace();
	}
		
	}
	
	public void findByMobileNo() {
		String mobileNo = "7725046949";
		UserDTO userDTO;
		try {
			userDTO = userService.findByMobileNo(mobileNo);
			if(userDTO!=null) {
				System.out.println("User fetched successsfully");
				System.out.println("name: "+ userDTO.getName());
				System.out.println("mobile_no: "+ userDTO.getMobile_no());
				System.out.println("email_id: "+ userDTO.getEmail_id());
				System.out.println("password: "+ userDTO.getPassword());
				System.out.println("age: "+ userDTO.getAge());
		//		System.out.println("blood_group: "+ userDTO.getBlood_group());
				System.out.println("emergency_contact: "+ userDTO.getEmergency_contact());
			}else {
				System.out.println("Unable to fetch user");
			}
			
			
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		
	
		
		
	}
	
	public void deletById() {
		int id = 10;
	 
		try {
			 int  count = userService.deleteById(id);
			
			 if(count > 0) {
				 System.out.println("User deleted successfully");
			 }else {
				 System.out.println("Failed to delete User");
			 }
			
			
		} catch (ClassNotFoundException e) {
 			e.printStackTrace();
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		
	}
	public void findByUsernamepassword() {
		String username = "shadow@gmail.com";
		String password = "baba1234";
		String role = "user";
		UserDTO userDTO;
		try {
			userDTO = userService.findByUsernamePassword(username, password, role);
			if(userDTO!= null) {
				System.out.println("Login successfull");
				System.out.println("name: "+ userDTO.getName());
				System.out.println("mobile_no: "+ userDTO.getMobile_no());
				System.out.println("email_id: "+ userDTO.getEmail_id());
				System.out.println("password: "+ userDTO.getPassword());
				System.out.println("age: "+ userDTO.getAge());
		//		System.out.println("blood_group: "+ userDTO.getBlood_group());
				System.out.println("emergency_contact: "+ userDTO.getEmergency_contact());
			}else {
				System.out.println("Invalid Username or Password");
			}
 
		} catch (SQLException e) {
 			e.printStackTrace();
		}
		
	
	}
	
	   public void findAllDetails() {
	    	
	    	try {
				List<UserDTO> userDTOList = userService.findByAll();
		//		List<String> mobileNumberList = new ArrayList<>();
				
				if(!userDTOList.isEmpty()) {
					
					for (UserDTO userDTO : userDTOList) {
						System.out.println("User found");
						System.out.println("name: "+ userDTO.getName());
						System.out.println("mobile_no: "+ userDTO.getMobile_no());
						System.out.println("email_id: "+ userDTO.getEmail_id());
						System.out.println("password: "+ userDTO.getPassword());
						System.out.println("age: "+ userDTO.getAge());
			//			System.out.println("blood_group: "+ userDTO.getBlood_group());
						System.out.println("emergency_contact: "+ userDTO.getEmergency_contact());
						 
					}
					
				}else {
					System.out.println("User not found");
				}
				
				
				
				
			} catch (SQLException e) {
	 			e.printStackTrace();
			}
	    }
	
	
	
	public static void main(String[] args) {
		UserServletmain userServletmain = new UserServletmain();
		userServletmain.save();
		userServletmain.update();
		System.out.println("===========================");
		userServletmain.findByID();
		System.out.println("============+==============");
		userServletmain.findByMobileNo();
		
		userServletmain.deletById();
		
		System.out.println("================-===============");
		userServletmain.findByUsernamepassword();
		
		System.out.println("================_+=========================");
	}
	
	
	
}
