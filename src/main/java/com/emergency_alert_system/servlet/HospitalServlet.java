package com.emergency_alert_system.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import com.emergency_alert_system.dao.HospitalDAO;
import com.emergency_alert_system.dto.HospitalDTO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.service.HospitalService;
import com.emergency_alert_system.util.DBUtils;
  
public class HospitalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	private HospitalService hospitalService;
	
    public HospitalServlet() {
		DBUtils dbUtils = new DBUtils();
		HospitalDAO hospitalDAO = new HospitalDAO(dbUtils);
		this.hospitalService = new HospitalService(hospitalDAO);
    }

 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("HospitalServlet: GET Method"); 
		
		String task = request.getParameter("task");
		System.out.println("task: "+task);
		
		
		
		
	}
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
   System.out.println("UserServlet: POST Method");
		
		String task = request.getParameter("task");
		System.out.println("task: "+ task);
		
	 
	  if(task.equalsIgnoreCase("signup")) {
			save(request, response);
		 
	}else  if(task.equalsIgnoreCase("login")) {
		findByUsernamepassword(request, response);
	}
	}
	
	
	public void save(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HospitalDTO hospitalDTO = new HospitalDTO();
		
		 String password = request.getParameter("password");
		    String confirmPassword = request.getParameter("confirm_password");

	 
		    if (!password.equals(confirmPassword)) {
		        request.setAttribute("status", "Error");
		        request.setAttribute("message", "Passwords do not match!");
		        request.setAttribute("redirectUrl", "signup.jsp");
		        RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
		        rd.forward(request, response);
		        return; 
		    }
		
		
		hospitalDTO.setName(request.getParameter("name"));
		hospitalDTO.setContact(request.getParameter("mobileNumber"));
		hospitalDTO.setEmail(request.getParameter("email"));
		hospitalDTO.setPassword(password);
		hospitalDTO.setRole(request.getParameter("role"));
	
		
		try {
			int count = hospitalService.save(hospitalDTO);
			if(count > 0) {
				System.out.println("Hospital created successfully");
				request.setAttribute("status", "Success");
				request.setAttribute("message", "Hospital created successfully");
				request.setAttribute("redirectUrl", "login.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}else {
				System.out.println("Failed to create Hospital");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Failed to create Hospital");
				request.setAttribute("redirectUrl", "signup.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
			
			
		} catch (Exception e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to create Hospital due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "signup.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		} 
	
		
	}
	
	
	public void findByUsernamepassword(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String role = request.getParameter("role");
		HospitalDTO hospitalDTO;
		try {
			hospitalDTO = hospitalService.findByUsernamePassword(username, password, role);
			if(hospitalDTO!= null) {
				System.out.println("Login successfull");
				request.setAttribute("loginHospitalDTO", hospitalDTO);
				RequestDispatcher rd = request.getRequestDispatcher("hospital.jsp");
				rd.forward(request, response);
			} 
			else {
				System.out.println("Wrong username or password");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Wrong username or password");
				request.setAttribute("redirectUrl", "signup.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
 
		} catch (SQLException e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to log in due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "signup.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}
		
	
	}

}
