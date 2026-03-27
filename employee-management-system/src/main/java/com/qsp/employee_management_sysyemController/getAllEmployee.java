package com.qsp.employee_management_sysyemController;

import java.io.IOException;
import java.util.List;

import com.qsp.employee_management_sysyemDAO.EmployeeDAO;
import com.qsp.employee_management_sysyemEntity.Employee;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/display")
public class getAllEmployee extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeDAO dao = new EmployeeDAO();

		List<Employee> emp = dao.getAllEmployee();

		req.setAttribute("employee", emp);

		RequestDispatcher dispatcher = req.getRequestDispatcher("display.jsp");
		dispatcher.forward(req, resp);
	}
}
 