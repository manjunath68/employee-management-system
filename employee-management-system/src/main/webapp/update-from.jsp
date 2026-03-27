<!DOCTYPE html>
<%@page import="com.qsp.employee_management_sysyemEntity.Employee"%>
<%@page import="com.qsp.employee_management_sysyemDAO.EmployeeDAO"%>

<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

	<%
	String id = request.getParameter("id");

	EmployeeDAO dao = new EmployeeDAO();

	Employee e = dao.getEmployeeByID(Integer.parseInt(id));
	%>

	<div class="form-container">

		<h1 class="form-title">Update Employee</h1>

		<form action="update-employee" method="post" class="employee-form">

			<div class="form-group">
				empID : <input class="input-field" type="text" name="empid"
					value="<%=e.getEmpid()%>" readonly>
			</div>

			<div class="form-group">
				Name : <input class="input-field" type="text" name="empName"
					value="<%=e.getName()%>">
			</div>

			<div class="form-group">
				Email : <input class="input-field" type="text" name="empEmail"
					value="<%=e.getEmail()%>">
			</div>

			<div class="form-group">
				Age : <input class="input-field" type="number" name="empAge"
					value="<%=e.getAge()%>">
			</div>

			<div class="form-group">
				Department : <input class="input-field" type="text"
					name="empDepartment" value="<%=e.getDepartment()%>">
			</div>

			<div class="form-group">
				Password : <input class="input-field" type="password"
					name="empPassword" value="<%=e.getPassword()%>">
			</div>

			<div class="form-group">
				Male : <input type="radio" value="male" name="empGender"
					<%=e.getGender().equals("male") ? "checked" : ""%>>

				Female : <input type="radio" value="female" name="empGender"
					<%=e.getGender().equals("female") ? "checked" : ""%>>
			</div>

			<div class="form-group">
				Address : <input class="input-field" type="text" name="useraddress"
					value="<%=e.getAddress()%>">
			</div>

			<input class="submit-btn" type="submit" value="Update">

		</form>

	</div>

</body>
</html>