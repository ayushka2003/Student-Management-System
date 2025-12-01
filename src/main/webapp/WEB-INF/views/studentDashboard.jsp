<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<!-- Navbar -->
<div class="navbar">
    <span>Student Management System</span>
    <div>
        <span>Welcome, ${student.fname}</span>
        <a href="${pageContext.request.contextPath}/logout" class="logoutlink">Logout</a>
    </div>
</div>

<!-- Student Info -->
<div class="dashboard">
    <h2 style="color:white">My Profile</h2>
    <p><strong>Roll Number:</strong> ${student.rollno}</p>
    <p><strong>Username:</strong> ${student.username}</p>
    <p><strong>Course:</strong> ${student.course}</p>
    <p><strong>Semester:</strong> ${student.semester}</p>
    <p><strong>Birthdate:</strong> ${student.birthdate}</p>
    <p><strong>Gender:</strong> ${student.gender}</p>
</div>

<!-- Attendance Section -->
<div class="attendance-dashboard">
    <h3>📊 My Attendance</h3>

    <c:choose>
        <c:when test="${not empty totalClasses && totalClasses > 0}">
            <div class="attendance-summary">
                <p><strong>Total Classes:</strong> ${totalClasses}</p>
                <p><strong>Classes Attended:</strong> ${attendedClasses}</p>
                <p class="attendance-percentage">
                    <fmt:formatNumber 
                        value="${(attendedClasses * 100.0) / totalClasses}" 
                        type="number" 
                        maxFractionDigits="1" 
                    />%
                </p>
            </div>
        </c:when>
        <c:otherwise>
            <p class="no-records">No attendance records available yet.</p>
        </c:otherwise>
    </c:choose>

    <c:if test="${not empty attendanceList}">
        <h4 class="attend-record">Attendance Records</h4>
        <table class="attendance-table">
            <thead>
                <tr>
                    <th>Date</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="att" items="${attendanceList}">
                    <tr style="color:white">
                        <td>${att.date}</td>
                        <td>
                            <c:choose>
                                <c:when test="${att.status == 'Present'}">✅ Present</c:when>
                                <c:otherwise>❌ Absent</c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</div>

<hr class="section-divider">

<!-- Marks Section -->
<div class="attendance-dashboard">
    <h3>🎯 My Marks</h3>

    <c:choose>
        <c:when test="${not empty studentMarks}">
            <table class="attendance-table">
                <thead>
                    <tr>
                        <th>Subject</th>
                        <th>Exam Type</th>
                        <th>Semester</th>
                        <th>Marks</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="m" items="${studentMarks}">
                        <tr style="color:white">
                            <td>${m.subjectName}</td>
                            <td>${m.examType}</td>
                            <td>${m.semester}</td>
                            <td>${m.marks}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p class="no-records">No marks available yet.</p>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>
