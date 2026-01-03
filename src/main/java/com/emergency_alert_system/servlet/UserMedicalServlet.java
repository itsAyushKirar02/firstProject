package com.emergency_alert_system.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import com.emergency_alert_system.dao.UserMedicalDAO;
import com.emergency_alert_system.dto.UserDTO;
import com.emergency_alert_system.service.UserMedicalService;
import com.emergency_alert_system.util.DBUtils;
 
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
maxFileSize = 1024 * 1024 * 10,      // 10 MB
maxRequestSize = 1024 * 1024 * 50)   // 50 MB
 public class UserMedicalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	private UserMedicalService userMedicalService;
	
    public UserMedicalServlet() {
    	 DBUtils dbUtils = new DBUtils();
    	 UserMedicalDAO userMedicalDAO = new UserMedicalDAO(dbUtils);
         this.userMedicalService = new UserMedicalService(userMedicalDAO);    
    }
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("UserMedicalServlet: GET Method"); 
		
		String task = request.getParameter("task");

		if (task.equalsIgnoreCase("findById")) {
			getMedicalDetailsById(request, response);
			

		}else if (task.equalsIgnoreCase("deleteById")) {
			deleteMedicalDetailsById(request, response);

		}else {
		    System.out.println("Invalid or missing task parameter");
		}
		
		
		
	}
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("UserMedicalServlet: POST Method"); 
		String task = request.getParameter("task");
		if (task != null && task.equalsIgnoreCase("medical")) {
		    save(request, response);
		} else if (task.equalsIgnoreCase("update")) {
			update(request, response);
		}
		
		
		else {
		    System.out.println("Invalid or missing task parameter");
		}
		
	}
	
	public void save(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		UserDTO userDTO = new UserDTO();
		
		userDTO.setUserId(Integer.parseInt(request.getParameter("userId")));
		userDTO.setHeight(Float.parseFloat(request.getParameter("height")));
		userDTO.setWeight(Float.parseFloat(request.getParameter("weight")));
		userDTO.setAge(Integer.parseInt(request.getParameter("age")));
		userDTO.setBlood_Group(request.getParameter("bloodGroup"));
		userDTO.setAllergies(request.getParameter("allergies"));
		userDTO.setEmergency_contact(request.getParameter("emergencyContactNumber"));
 		userDTO.setMedical_condition(request.getParameter("medicalCondition"));
	//	userDTO.setReport_file(request.getParameter("reportFile"));
		
	     Part filePart = request.getPart("reportFile");
         String fileName = filePart != null ? filePart.getSubmittedFileName() : null;
         String uploadPath = getServletContext().getRealPath("/uploads");

         File uploadDir = new File(uploadPath);
         if (!uploadDir.exists()) uploadDir.mkdir();

         String filePath = null;
         if (fileName != null && !fileName.isEmpty()) {
        	 filePart.write(new File(uploadPath, fileName).getAbsolutePath());
           //  filePath = "uploads/" + fileName;
             userDTO.setReport_file(fileName);
      
             
             
//             String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
//             String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
//             File fileSaveDir = new File(uploadPath);
//             if (!fileSaveDir.exists()) {
//                 fileSaveDir.mkdirs();
//             }
//             filePart.write(uploadPath + File.separator + fileName);
//
//             // save only the name
//             userDTO.setReport_file(fileName);
         }
		
		
		
		try {
			int count = userMedicalService.saveMedicalInfo(userDTO);
			
			if(count > 0) {
				
				
				System.out.println("Medical Details added successfully");
				
				 UserDTO savedDetails = userMedicalService.getMedicalInfoById(userDTO.getUserId());
                 
				  request.setAttribute("medicalDetails", savedDetails);
	                RequestDispatcher rd = request.getRequestDispatcher("userMedicalDetails.jsp");
	                rd.forward(request, response);
				
//				request.setAttribute("status", "Success");
//				request.setAttribute("message", "Medical Details added successfully");
//				request.setAttribute("redirectUrl", "user.jsp");
//				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
//				rd.forward(request, response);
			}else {
				System.out.println("Failed to upload medical details");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Failed to upload medical details");
				request.setAttribute("redirectUrl", "user.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
			
			
		} catch (SQLException e) {
 			e.printStackTrace();
 			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to upload medical details due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "login.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}
		
	}
	
	private void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			UserDTO userDTO = new UserDTO();
			userDTO.setUserId(Integer.parseInt(request.getParameter("userId")));
			userDTO.setHeight(Float.parseFloat(request.getParameter("height")));
			userDTO.setWeight(Float.parseFloat(request.getParameter("weight")));
			userDTO.setAge(Integer.parseInt(request.getParameter("age")));
			userDTO.setEmergency_contact(request.getParameter("emergencyContactNumber"));
			userDTO.setMedical_condition(request.getParameter("medicalCondition"));
			userDTO.setReport_file(request.getParameter("reportFile"));
			
			int count = userMedicalService.updateMedicalInfo(userDTO);
			if (count > 0) {
				System.out.println("Medical Details updated successfully");
				 UserDTO updatedDetails = userMedicalService.getMedicalInfoById(userDTO.getUserId());

				    request.setAttribute("medicalDetails", updatedDetails);
				    RequestDispatcher rd = request.getRequestDispatcher("userMedicalDetails.jsp");
				    rd.forward(request, response);
			} else {
				System.out.println("Failed to update medical details");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "Failed to update customer");
				request.setAttribute("redirectUrl", "userMedicalDetails.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to update medical details due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "userMedicalDetails.jsp");
			 RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			 rd.forward(request, response);
		}
	}
	
	
	
public void getMedicalDetailsById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {
			int id = (Integer.parseInt(request.getParameter("userId")));
			UserDTO userDTO = userMedicalService.getMedicalInfoById(id);
			if (userDTO != null) {
				System.out.println("User Medical Details found..");
				
				request.setAttribute("editUserDTO", userDTO);
				RequestDispatcher rd = request.getRequestDispatcher("userMedicalDetails.jsp");
				rd.forward(request, response);
			} else {
				System.out.println("No Medical Details found..");
				request.setAttribute("status", "Error");
				request.setAttribute("message", "No user found");
				request.setAttribute("redirectUrl", "user.jsp");
				RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
				rd.forward(request, response);
			}
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("status", "Error");
			request.setAttribute("message", "No Medical Details found due to "+ e.getMessage());
			request.setAttribute("redirectUrl", "user.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}
	}
 
public void deleteMedicalDetailsById(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	try {
		int id = Integer.parseInt(request.getParameter("userId"));
		int count = userMedicalService.deleteMedicalDetailsById(id);
		if (count > 0) {
			System.out.println("Medical details deleted successfully");
			request.setAttribute("status", "Success");
			request.setAttribute("message", "Medical details deleted successfully");
			request.setAttribute("redirectUrl", "user.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
			
		} else {
			System.out.println("Failed to delete medical details ");
			request.setAttribute("status", "Error");
			request.setAttribute("message", "Failed to delete medical details");
			request.setAttribute("redirectUrl", "user.jsp");
			RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
			rd.forward(request, response);
		}
	} catch (Exception e) {
		e.printStackTrace();
		request.setAttribute("status", "Error");
		request.setAttribute("message", "Failed to delete medical details due to "+ e.getMessage());
		request.setAttribute("redirectUrl", "user.jsp");
		RequestDispatcher rd = request.getRequestDispatcher("message.jsp");
		rd.forward(request, response);
	}
	
	
}

}
