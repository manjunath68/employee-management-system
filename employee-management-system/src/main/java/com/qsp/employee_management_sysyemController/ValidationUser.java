package com.qsp.employee_management_sysyemController;

import java.io.IOException;

import com.qsp.employee_management_sysyemDAO.EmployeeDAO;
import com.qsp.employee_management_sysyemEntity.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class ValidationUser extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String currentEmail = req.getParameter("currentEmail");
		String currentPassword = req.getParameter("currentPassword");

		EmployeeDAO dao = new EmployeeDAO();
		Employee emp = dao.getEmployeeByEmailandPassword(currentEmail, currentPassword);
		
		if (emp != null) {
			HttpSession session = req.getSession();
			session.setAttribute("name", emp.getName()); 
			resp.sendRedirect("home.jsp");
		} 
		else {
			resp.sendRedirect("registration.html");
		}
	}
}
