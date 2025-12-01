<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<html>
<head>
    <title>Teacher Dashboard</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<!-- ✅ Updated Navbar (for teacher login only) -->
<c:if test="${not empty teacher}">
<div class="navbar" style="display: flex; justify-content: space-between; align-items: center; 
      color: white; padding: 10px 20px;">
    
    <span style="font-weight: bold; font-size: 20px;">Student Management System</span>

    <div style="display: flex; align-items: center; gap: 20px;">
        <span>Welcome, <strong>${teacher.name}</strong></span>

        <a href="${pageContext.request.contextPath}/teacher/addMarks" 
           style="color: rgb(255, 128, 128); text-decoration: none;">Add / Update Marks</a>

        <a href="${pageContext.request.contextPath}/teacher/viewMarks" 
           style="color: rgb(255, 128, 128); text-decoration: none;">View Marks</a>

        <a href="${pageContext.request.contextPath}/assign-subject" 
           style="color: rgb(255, 128, 128); text-decoration: none;">Assign Subject</a>

        <a href="${pageContext.request.contextPath}/logout" 
           style="color: White; text-decoration: none; font-weight: bold;">Logout</a>
    </div>
</div>
</c:if>

<!-- Teacher Info -->
<div class="dashboard">
    <h2 style="color:white">My Profile</h2>
    <p><strong>Username:</strong> ${teacher.username}</p>
    <p><strong>Department:</strong> ${teacher.department}</p>
</div>

<!-- Success Messages -->
<c:if test="${param.success == 'attendance_saved'}">
    <div class="success-msg" style="color:white; font-size:22px">✅ Attendance submitted successfully!</div>
</c:if>
<c:if test="${param.success == 'marks_saved'}">
    <div class="success-msg" style="color:white; font-size:22px">✅ Marks saved successfully!</div>
</c:if>

<!-- Registered Students Table -->
<h3 class="tblhead" style="margin-right:22%;">All Registered Students</h3>
<table class="student-table">
    <thead>
        <tr>
            <th>Roll No</th>
            <th>Name</th>
            <th>Username</th>
            <th>Course</th>
            <th>Semester</th>
            <th>Gender</th>
            <th>Mobile</th>
            <th>Birthdate</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="student" items="${studentList}">
            <tr>
                <td>${student.rollno}</td>
                <td>${student.fname}</td>
                <td>${student.username}</td>
                <td>${student.course}</td>
                <td>${student.semester}</td>
                <td>${student.gender}</td>
                <td>${student.mobile}</td>
                <td>${student.birthdate}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<!-- Attendance Form Toggle -->
<div>
    <button onclick="toggleAttendanceForm()" class="attendance-button">Mark Student Attendance</button>
</div>

<!-- Attendance Form -->
<div id="attendanceForm" style="display: none;">
    <h3 class="tblhead" style="margin-right:22%;">Mark Attendance</h3>
    <form action="${pageContext.request.contextPath}/teacher/submitAttendance" method="post">
        <table class="student-table">
            <thead>
                <tr>
                    <th>Roll No</th>
                    <th>Name</th>
                    <th>Course</th>
                    <th>Semester</th>
                    <th>Attendance</th> 
                </tr>
            </thead>
            <tbody>
                <c:forEach var="student" items="${studentList}">
                    <tr>
                        <td>${student.rollno}</td>
                        <td>${student.fname}</td>
                        <td>${student.course}</td>
                        <td>${student.semester}</td>
                        <td>
                            <label>
                                <input type="radio" name="attendance_${student.studId}" value="Present" required /> Present
                            </label>
                            <label>
                                <input type="radio" name="attendance_${student.studId}" value="Absent" /> Absent
                            </label>
                        </td>
                        <input type="hidden" name="rollno_${student.studId}" value="${student.rollno}" />
                        <input type="hidden" name="studentIds" value="${student.studId}" />
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <input type="submit" value="Submit Attendance" class="attendance-button"/>
    </form>
</div>

<!-- Attendance Records -->
<c:if test="${not empty attendanceList}">
    <h3 class="tblhead" style="margin-right:22%;">Attendance Records</h3>
    <table class="student-table">
        <thead>
            <tr>
                <th>Roll No</th>
                <th>Status</th>
                <th>Date</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="att" items="${attendanceList}">
                <tr>
                    <td>${att.rollNo}</td>
                    <td>${att.status}</td>
                    <td>${att.date}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</c:if>

<!-- ✅ Only attendance form script -->
<script>
    function toggleAttendanceForm() {
        const el = document.getElementById("attendanceForm");
        el.style.display = (el.style.display === "none") ? "block" : "none";
    }
</script>

</body>
</html>
