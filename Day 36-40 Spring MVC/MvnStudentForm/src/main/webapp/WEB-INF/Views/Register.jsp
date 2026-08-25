<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>Register</h1>
	<form action="registered" method="post">
		<label>Roll Number:</label><br>
		<input type="text" name="rollNum" placeholder="roll number"/><br>
	
		<label>Name:</label><br>
		<input type="text" name="name" placeholder="name"/><br>
		
		<label>Password:</label><br>
		<input type="text" name="password" placeholder="Password"/><br>
	
		<label>Phone Number:</label><br>
		<input type="text" name="phoneNum" placeholder="phone number"/><br>
		
		<label>Email:</label><br>
		<input type="text" name="email" placeholder="email"/><br>
		
		<label>Marks:</label><br>
		<input type="text" name="marks" placeholder="marks"/><br>
		
		<button type="submit">Register</button>
	
	</form>
</body>
</html>