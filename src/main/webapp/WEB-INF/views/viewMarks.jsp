<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>View Marks</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body class="view-marks-page">

    <!-- 🌸 Header bar same as Assign Subject -->
    <div class="header-bar">
        <h2>📘 Marks Obtained</h2>
        <a href="${pageContext.request.contextPath}/teacher-dashboard" class="back-btn">⬅ Back to Dashboard</a>
    </div>

    <div class="marks-container">
        <c:choose>
            <c:when test="${empty marksList}">
                <p class="no-data-msg">No marks found.</p>
            </c:when>
            <c:otherwise>
                <table class="marks-table">
                    <thead>
                        <tr>
                            <th>Student ID</th>
                            <th>Subject</th>
                            <th>Semester</th>
                            <th>Exam Type</th>
                            <th>Marks</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="m" items="${marksList}">
                            <tr>
                                <td>${m.studentId}</td>
                                <td>${m.subjectName}</td>
                                <td>${m.semester}</td>
                                <td>${m.examType}</td>
                                <td>${m.marks}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

</body>
</html>
