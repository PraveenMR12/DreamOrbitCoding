<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"  %>
<%@ page isELIgnored = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>Student Home</h1>
	
	<p><b>Name :</b> ${student.name }<br>
		<b>Roll No :</b> ${student.rollNum }<br>
		<b>Password :</b> ${student.password }<br>
		<b>Phone No :</b> ${student.phoneNum }<br>
		<b>Email :</b> ${student.email }<br>
		<b>Marks :</b> ${student.marks }<br>
	</p>
</body>
</html>