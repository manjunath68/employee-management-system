<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home page</title>
<link rel="stylesheet" href="style.css">

</head>
<body>
	<%
	String name = (String) session.getAttribute("name");
	%>

	<%
	if (name != null) {
	%>

	<div class="container">

		<h1>Employee Management System</h1>
		<a href="registration.html">Add Employee</a> 
		<a href="display">ViewEmployee</a> 
		<a href="logout">Logout</a>

	</div>

	<%
	} else {
	%>

	<h1>First login then access the resource</h1>
	<a href="login.jsp"> login</a>

	<%
	}
	%>
</body>
</html>