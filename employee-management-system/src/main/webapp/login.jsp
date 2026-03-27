<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login page</title>
<link rel="stylesheet" href="style.css">


</head>
<body>
	<div class="main">

		<h1>Employee Login</h1>

		<form action="login" method="post">

			Email:<input type="email" name="currentEmail" required>

			Password:<input type="password" name="currentPassword" required>
			<input type="submit" value="Login">

		</form>

	</div>
</body>
</html>
