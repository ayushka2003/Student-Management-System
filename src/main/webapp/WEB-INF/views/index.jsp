<html>
	<title>Student Management System</title>
	
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<%@ page contentType="text/html; charset=UTF-8" %>
	<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

	<%@ include file="header.jsp" %>
	
	
	<div id="logindiv">
	    <form name="f1" method="post" action="login">
	        <h3>Login</h3>
	        <table align="center">
	            <tr>
	                <td><input type="text" name="username" placeholder="Username" required></td>
	            </tr>
	            <tr>
	                <td><input type="password" name="password" placeholder="Password" required></td>
	            </tr>
	            <tr>
	                <td>
	                    <select name="role" required>
	                        <option value="">-- Select Role --</option>
	                        <option value="student">Student</option>
	                        <option value="teacher">Teacher</option>
	                    </select>
	                </td>
	            </tr>
	            <tr>
	                <td><input type="submit" value="Login" class="buttoncls"></td>
	            </tr>
	            <tr>
	                <td><input type="reset" value="Reset" class="buttoncls"></td>
	            </tr>
	        </table>
	    </form>
	</div>

		<%@ include file="footer.jsp" %>
</body>
</html>