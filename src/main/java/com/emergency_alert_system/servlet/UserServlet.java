package com.emergency_alert_system.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.emergency_alert_system.dao.UserDAO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.service.UserService;
import com.emergency_alert_system.util.DBUtils;
 
 
  
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	private UserService userService;
	
    public UserServlet() {
       DBUtils dbUtils = new DBUtils();
       UserDAO userDAO = new UserDAO(dbUtils);
       this.userService = new UserService(userDAO);
    }


    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("UserServlet: GET Method");
		String task = request.getParameter("task");
		System.out.println("task: "+task);
		
		if(task.equalsIgnoreCase("findById")) {
			findByID(request, response);
		}else if(task.equalsIgnoreCase("findByMobileNumber")) {
			findByMobileNo(request, response);
		}if(task.equalsIgnoreCase("findAll")) {
			findAllDetails(request, response);
		}
	}
	
	
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("UserServlet: POST Method");
		
		String task = request.getParameter("task");
		System.out.println("task: "+ task);
		
		if(task.equalsIgnoreCase("login")) {
			findByUsernamepassword(request, response);
		}else if(task.equalsIgnoreCase("signup")) {
			save(request, response);
		}else if(task.equalsIgnoreCase("update")) {
			update(request, response);
		}else {
			System.out.println("No match found");
		}
		
		
		
	}
	
	public void save(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		UserDTO userDTO = new UserDTO();
		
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
		
		
		userDTO.setName(request.getParameter("name"));
		userDTO.setMobile_no(request.getParameter("mobileNumber"));
		userDTO.setEmail_id(request.getParameter("email"));
		userDTO.setPassword(password);
		userDTO.setRole(request.getParameter("role"));
		
	
		
		try {
			int count = userService.save(userDTO);
			if(count > 0) {
				 System.out.println(userDTO.getRole() + " created successfully");
		            // Role ke basis pe redirect
		            String redirectUrl = userDTO.getRole().equals("hospital") ? "hospitalHome.jsp" : "home.jsp";
		            request.setAttribute("status", "Success");
		            request.setAttribute("message", userDTO.getRole() + " created successfully");
				request.setAttribute("redirectUrl", "login.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}else {
				System.out.println("Failed to create User");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Failed to create User");
				request.setAttribute("redirectUrl", "signup.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
			
			
		} catch (Exception e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to create User due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "signup.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		} 
		 
	}
	
	public void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setId(Integer.parseInt(request.getParameter("userId")));
			userDTO.setMobile_no(request.getParameter("mobileNumber"));
			userDTO.setEmail_id(request.getParameter("email"));
			userDTO.setPassword(request.getParameter("password"));
			userDTO.setEmergency_contact(request.getParameter("emergencyContact"));
			int count = userService.update(userDTO);
			
			if(count > 0) {
				System.out.println("User updated Successfully");
				request.setAttribute("status", "Success");
				request.setAttribute("message", "user updated successfully");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}else {
				System.out.println("Failed to update User");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Failed to update User");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
			
		} catch (Exception e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to update User due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "signup.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		} 
		
		
	}
	public void findByID(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	 try {
		 int id = (Integer.parseInt(request.getParameter("userId")));
		  UserDTO userDTO = userService.findById(id);
		if(userDTO!=null) {
			System.out.println("User Fetched Successfully");
			request.setAttribute("editUserDTO", userDTO);
			RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
			rd.forward(request, response);
		}else {
			System.out.println("Unable to fetch user");
			request.setAttribute("status", "Error");
			request.setAttribute("message", "No user found");
			request.setAttribute("redirectUrl", "home.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}
		
		                       
	} catch (Exception e) {
 		e.printStackTrace();
 		 request.setAttribute("status", "Error");
 		request.setAttribute("message", "No user found due to "+ e.getMessage());
 		request.setAttribute("redirectUrl", "home.jsp");
 		RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
 		rd.forward(request, response);
	}
		
	}
	
	public void findByMobileNo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String mobileNo = request.getParameter("mobileNumber");
		UserDTO userDTO;
		try {
			userDTO = userService.findByMobileNo(mobileNo);
			if(userDTO!=null) {
				System.out.println("User fetched successsfully");
				request.setAttribute("userDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
				rd.forward(request, response);
			}else {
				System.out.println("Unable to fetch user");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Unable to fetch user");
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
			
			
		} catch (Exception e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Unable to fetch user due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "home.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}  
		
	
		
		
	}
	
	public void deletById(HttpServletRequest request, HttpServletResponse response) {
		int id = (Integer.parseInt(request.getParameter("userId")));
	 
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
	public void findByUsernamepassword(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String role = request.getParameter("role");
		UserDTO userDTO;
		try {
			userDTO = userService.findByUsernamePassword(username, password, role);
			if(userDTO!= null) {
				System.out.println("Login successfull");
				
 	            request.setAttribute("loginUserDTO", userDTO);
	            request.getSession().setAttribute("loginUserDTO", userDTO);

 	            com.emergency_alert_system.service.UserMedicalService medicalService = 
	                new com.emergency_alert_system.service.UserMedicalService(
	                    new com.emergency_alert_system.dao.UserMedicalDAO(
	                        new com.emergency_alert_system.util.DBUtils()
	                    )
	                );

	            com.emergency_alert_system.dto.UserDTO medicalDetails = medicalService.getMedicalInfoById(userDTO.getUserId());

	            if (medicalDetails != null) {
 	                System.out.println("Medical details found, redirecting to userMedicalDetails.jsp");
	                request.setAttribute("medicalDetails", medicalDetails);
	                RequestDispatcher rd = request.getRequestDispatcher("userMedicalDetails.jsp");
	                rd.forward(request, response);
	            } else {
 	                System.out.println("No medical details found, redirecting to user.jsp");
	                RequestDispatcher rd = request.getRequestDispatcher("user.jsp");
	                rd.forward(request, response);
	            }
				
				request.setAttribute("loginUserDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("user.jsp");
				rd.forward(request, response);
			}else {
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
	
	   public void findAllDetails(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    	
	    	try {
				List<UserDTO> userDTOList = userService.findByAll();
		//		List<String> mobileNumberList = new ArrayList<>();
				
				if(!userDTOList.isEmpty()) {
					
					for (UserDTO userDTO : userDTOList) {
						System.out.println("User found");
						request.setAttribute("userDTOList", userDTOList);
						RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
						rd.forward(request, response);

					}
					
				}else {
					System.out.println("User not found");
					request.setAttribute("status", "Error");
					request.setAttribute("message", "User not found");
					request.setAttribute("redirectUrl", "home.jsp");
					RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
					rd.forward(request, response);
				}
				
			} catch (SQLException e) {
	 			e.printStackTrace();
	 			request.setAttribute("status", "Error");
				request.setAttribute("message", "User not found due to "+ e.getMessage());
				request.setAttribute("redirectUrl", "home.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
	    }
	

}
