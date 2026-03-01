package com.assign2.controller;

import jakarta.servlet.ServletException;

import com.assign2.dao.RegistrationDao;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.assign2.model.Registration;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Registration reg = new Registration();
		
		reg.setUsername(request.getParameter("username"));
		reg.setPassword(request.getParameter("password"));
		reg.setRetypePassword(request.getParameter("retypePassword"));
		reg.setMobile(request.getParameter("mobile"));
		reg.setEmail(request.getParameter("email"));
		
		// Calling the DAO method to insert all of the Registration data into the database
		try {
			RegistrationDao dao = new RegistrationDao();
		    int result = dao.registrationDao(reg);

		    if (result > 0) {
		        response.sendRedirect("Success.jsp");
		    } else {
		        response.sendRedirect("Registration.jsp");
		    }

		} catch (ClassNotFoundException e) {
		    e.printStackTrace();
		    response.sendRedirect("Registration.jsp");
		}
	}
}
