package com.qsp.employee_management_sysyemController;

import java.io.IOException;

import com.qsp.employee_management_sysyemDAO.EmployeeDAO;
import com.qsp.employee_management_sysyemEntity.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class SaveEmployeeController extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String empid = req.getParameter("empid");
		String name = req.getParameter("empName");
		String age = req.getParameter("empAge");
		String email = req.getParameter("empEmail");
		String department = req.getParameter("empDepartment");
		String password = req.getParameter("empPassword");
		String gender = req.getParameter("empGender");
		String address = req.getParameter("useraddress");

		// create an object for employee class
		Employee emp = new Employee();
		emp.setEmpid(Integer.parseInt(empid));
		emp.setName(name);
		emp.setAge(Integer.parseInt(age));
		emp.setEmail(email);
		emp.setDepartment(department);
		emp.setPassword(password);
		emp.setGender(gender);
		emp.setAddress(address);

		// we have to create an object if employeeDAO to call dao method
		EmployeeDAO dao = new EmployeeDAO();

		boolean b = dao.saveEmployee(emp);

		if (b) {
			System.out.println("data is inserted");
			resp.sendRedirect("display");
		} else
			System.out.println("data is not inserted");

	}

}
