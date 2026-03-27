package com.qsp.employee_management_sysyemController;

import java.io.IOException;

import com.qsp.employee_management_sysyemDAO.EmployeeDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class deleteEmployeeByID extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

          String id= req.getParameter("id");
          
          EmployeeDAO Dao= new EmployeeDAO();
          
          boolean b=Dao.deleteByID(Integer.parseInt(id));
          
          if(b){
        	  System.out.println("data is deleted....");
        	  resp.sendRedirect("display");
          }
          else
        	  System.out.println("id is not found....");
	}

}
