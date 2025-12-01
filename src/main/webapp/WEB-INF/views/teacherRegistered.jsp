<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Success - Student Management System</title>
    
    <!-- Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
   
</head>
<body>

<%@ include file="header.jsp" %>

<div id="success-box">
    <i class="fas fa-check-circle fa-3x" style="color: #00ff7f;"></i>
    
    <p class="success-message">
        ${msg}
    </p>
    
    <!-- Optional: Display summary info -->
    <c:if test="${not empty teacher}">
        <p><strong>Name:</strong> ${teacher.name}</p>
        <p><strong>Username:</strong> ${teacher.username}</p>
        <p><strong>Department:</strong> ${teacher.department}</p>
      
    </c:if>

    <a href="/register-teacher-reg">
        <button class="buttonreg">Register Another Teacher</button>
    </a>
	
	<a href="/">
	    <button class="buttonreg">Go to Dashboard</button>
	</a>
</div>

<%@ include file="footer.jsp" %>

<!-- Optional: Auto redirect -->
<%-- 
<script>
    setTimeout(function () {
        window.location.href = 'student-registration.jsp';
    }, 5000);
</script>
--%>

</body>
</html>
