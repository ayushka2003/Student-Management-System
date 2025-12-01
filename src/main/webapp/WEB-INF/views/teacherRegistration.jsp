<html>
	<title>Teacher Registration</title>
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ page contentType="text/html; charset=UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

	<%@ include file="header.jsp" %>
	

	<div id="logindiv">
		<form name="teacherForm" method="post" action="register-teacher">
			<h3>Teacher Registration</h3>
			<table align="center">
				<tr><td><input type="text" name="name" placeholder="Full Name" required></td></tr>
				<tr><td><input type="text" name="username" placeholder="Username" required></td></tr>
				<tr><td><input type="password" name="password" placeholder="Password" required></td></tr>
				<tr><td><input type="text" name="department" placeholder="Department" required></td></tr>
				<tr><td><input type="text" name="qualification" placeholder="Qualification" required></td></tr>
				<tr><td><input type="date" name="dob" placeholder="Date of Birth" required></td></tr>
				<tr><td><input type="number" maxlength="10" name="mobile" placeholder="Mobile Number" required></td></tr>
				<tr><td>
					<input type="radio" name="gender" value="female"> Female
					<input type="radio" name="gender" value="male"> Male
				</td></tr>
				<tr><td><input type="submit" class="buttoncls" value="Register"></td></tr>
			</table>
		</form>
	</div>
	<%@ include file="footer.jsp" %>
</body>
</html>
