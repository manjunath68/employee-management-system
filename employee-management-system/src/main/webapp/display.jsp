<%@page import="com.qsp.employee_management_sysyemEntity.Employee"%>
<%@page import="java.util.List"%>
<%@page import="com.qsp.employee_management_sysyemDAO.EmployeeDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee Data</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<div class="container">

		<h1 class="title">Employee Management System</h1>

		<%
		List<Employee> emp = (List<Employee>) request.getAttribute("employee");
		%>

		<table class="employee-table">

			<tr>
				<th>EmpId</th>
				<th>Name</th>
				<th>Age</th>
				<th>Email</th>
				<th>Department</th>
				<th>Password</th>
				<th>Gender</th>
				<th>Address</th>
				<th colspan="2">Action</th>
			</tr>

			<%
			for (Employee e : emp) {
			%>

			<tr>

				<td><%=e.getEmpid()%></td>
				<td><%=e.getName()%></td>
				<td><%=e.getAge()%></td>
				<td><%=e.getEmail()%></td>
				<td><%=e.getDepartment()%></td>
				<td><%=e.getPassword()%></td>
				<td><%=e.getGender()%></td>
				<td><%=e.getAddress()%></td>

				<td><a class="update-btn"
					href="update-from.jsp?id=<%=e.getEmpid()%>">Update</a></td>

				<td><a class="delete-btn" href="delete?id=<%=e.getEmpid()%>">Delete</a>
				</td>

			</tr>

			<%
			}
			%>

		</table>

		<div class="nav-buttons">

			<a class="add-btn" href="registration.html">Add Employee</a> <a
				class="home-btn" href="home.jsp">Back to Home</a>

		</div>

	</div>

</body>
</html>