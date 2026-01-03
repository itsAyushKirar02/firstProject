package com.emergency_alert_system.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
 import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
 
public class LogOutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
 
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
	    response.setHeader("Pragma", "no-cache");
		 
		 HttpSession session = request.getSession();
		session.invalidate();
		RequestDispatcher rd = request.getRequestDispatcher("/homepage.jsp");
		rd.forward(request, response);
	}
 
	 

}
