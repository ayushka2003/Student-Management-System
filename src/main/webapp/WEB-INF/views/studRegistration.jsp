<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration - Student Management System</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <%@ include file="header.jsp" %>

    <div id="logindiv">
        <form name="studentForm" method="post" action="register-student">
            <h3>Student Registration</h3>
            <table align="center">
                <tr>
                    <td><input type="text" name="fname" placeholder="Full Name" required></td>
                </tr>

                <tr>
                    <td><input type="text" name="username" placeholder="Username" required></td>
                </tr>

                <tr>
                    <td><input type="password" name="password" placeholder="Password" required></td>
                </tr>

                <tr>
                    <td><input type="text" name="rollno" placeholder="Roll No" required></td>
                </tr>

                <tr>
                    <td>
                        <select name="course" required>
                            <option value="">--Select Course--</option>
                            <option value="BTech">B.Tech</option>
                            <option value="BCA">BCA</option>
                            <option value="BE">BE</option>
                        </select>
                    </td>
                </tr>

                <tr>
                    <td>
                        <select name="semester" required>
                            <option value="">--Select Semester--</option>
                            <option value="1">1st Semester</option>
                            <option value="2">2nd Semester</option>
                            <option value="3">3rd Semester</option>
                            <option value="4">4th Semester</option>
                        </select>
                    </td>
                </tr>

                <tr>
                    <td><input type="date" name="birthdate" required></td>
                </tr>

                <tr>
                    <td>
                        <label><input type="radio" name="gender" value="Female" required> Female</label>
                        <label><input type="radio" name="gender" value="Male"> Male</label>
                    </td>
                </tr>

                <tr>
                    <td><input type="text" name="mobile" placeholder="Mobile Number" maxlength="10" required></td>
                </tr>

                <tr>
                    <td><input type="submit" class="buttoncls" value="Register"></td>
                </tr>
            </table>
        </form>
    </div>

    <%@ include file="footer.jsp" %>

</body>
</html>
