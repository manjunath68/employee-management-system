package com.qsp.employee_management_sysyemDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.employee_management_sysyemConnection.GetConnectionObject;
import com.qsp.employee_management_sysyemEntity.Employee;

public class EmployeeDAO {
	Connection con = GetConnectionObject.getConnection();

	public boolean saveEmployee(Employee emp) {

		String insertQuery = "insert into employee values(?,?,?,?,?,?,?,?);";

		try {
			PreparedStatement pstm = con.prepareStatement(insertQuery);
			pstm.setInt(1, emp.getEmpid());
			pstm.setString(2, emp.getName());
			pstm.setInt(3, emp.getAge());
			pstm.setString(4, emp.getEmail());
			pstm.setString(5, emp.getDepartment());
			pstm.setString(6, emp.getPassword());
			pstm.setString(7, emp.getGender());
			pstm.setString(8, emp.getAddress());

			int res = pstm.executeUpdate();

			return res > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	public List<Employee> getAllEmployee() {
		String sql = "select * from employee";

		List<Employee> listEmp = new ArrayList<Employee>();

		try {
			PreparedStatement pstm = con.prepareStatement(sql);

			ResultSet res = pstm.executeQuery();

			while (res.next()) {
				int empid = res.getInt("empid");
				String name = res.getString("name");
				int age = res.getInt("age");
				String email = res.getString("email");
				String department = res.getString("department");
				String password = res.getString("password");
				String gender = res.getString("gender");
				String address = res.getString("address");

				Employee emp = new Employee();

				emp.setEmpid(empid);
				emp.setName(name);
				emp.setAge(age);
				emp.setEmail(email);
				emp.setDepartment(department);
				emp.setPassword(password);
				emp.setGender(gender);
				emp.setAddress(address);

				listEmp.add(emp);
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return listEmp;

	}

	public boolean deleteByID(int id) {

		String sql = "delete from employee where empid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);

			return pstm.executeUpdate() > 0;
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return false;
	}

	public Employee getEmployeeByID(int id) {
		String sql = "select * from employee where empid=?";

		Employee emp = null;

		try {
			PreparedStatement pstm = con.prepareStatement(sql);

			pstm.setInt(1, id);

			ResultSet res = pstm.executeQuery();

			while (res.next()) {
				int empid = res.getInt("empid");
				String name = res.getString("name");
				int age = res.getInt("age");
				String email = res.getString("email");
				String department = res.getString("department");
				String password = res.getString("password");
				String gender = res.getString("gender");
				String address = res.getString("address");

				emp = new Employee();

				emp.setEmpid(empid);
				emp.setName(name);
				emp.setAge(age);
				emp.setEmail(email);
				emp.setDepartment(department);
				emp.setPassword(password);
				emp.setGender(gender);
				emp.setAddress(address);

			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		return emp;

	}

	public boolean updateEmployeeById(Employee emp) {

		String updateQuery = "update employee set name=?,age=?,email=?,department=?,password=?,gender=?,address=? where empid=?;";

		PreparedStatement pstm;
		try {
			pstm = con.prepareStatement(updateQuery);
			pstm.setString(1, emp.getName());
			pstm.setInt(2, emp.getAge());
			pstm.setString(3, emp.getEmail());
			pstm.setString(4, emp.getDepartment());
			pstm.setString(5, emp.getPassword());
			pstm.setString(6, emp.getGender());
			pstm.setString(7, emp.getAddress());
			pstm.setInt(8, emp.getEmpid());

			return pstm.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;

	}
	
	
	public Employee getEmployeeByEmailandPassword(String userEmail,String userPassword) {
		String sql = "select * from employee where email=? And  password=?";

		Employee emp = null;

		try {
			PreparedStatement pstm = con.prepareStatement(sql);

			pstm.setString(1, userEmail);
			pstm.setString(2, userPassword);
 
			ResultSet res = pstm.executeQuery();

			if(res.next()) {
				int empid = res.getInt("empid");
				String name = res.getString("name");
				int age = res.getInt("age");
				String email = res.getString("email");
				String department = res.getString("department");
				String password = res.getString("password");
				String gender = res.getString("gender");
				String address = res.getString("address");

				emp = new Employee();

				emp.setEmpid(empid);
				emp.setName(name);
				emp.setAge(age);
				emp.setEmail(email);
				emp.setDepartment(department);
				emp.setPassword(password);
				emp.setGender(gender);
				emp.setAddress(address);

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return emp;

	}

}
