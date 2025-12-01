<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Assign Subject to Teacher</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
</head>
<body>

<div class="header-bar">
    <h2 >Assign Subject</h2>
    <a href="${pageContext.request.contextPath}/teacher-dashboard" class="back-btn">⬅ Back to Dashboard</a>
</div>

<div class="dashboard">
    <h2 style="color:rgb(255, 128, 128)">Assign Subject to Teacher</h2>

    <c:if test="${param.success eq 'true'}">
        <div class="success-msg" style="color:white">✅ Subject assigned successfully!</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/assign-subject" method="post">

        <label for="teacherId" style="color:white"><b>Select Teacher:</b></label>
        <select name="teacherId" required>
            <option value="" >-- Select Teacher --</option>
            <c:forEach var="t" items="${teachers}">
                <option value="${t.teacherId}">${t.name} (${t.department})</option>
            </c:forEach>
        </select>
        <br><br>

        <label for="subjectId" style="color:white"><b>Select Subject:</b></label>
        <select name="subjectId" required>
            <option value="">-- Select Subject --</option>
            <c:forEach var="s" items="${subjects}">
                <option value="${s.id}">${s.subjectName} - ${s.semester}</option>
            </c:forEach>
        </select>
        <br><br>

        <button type="submit" class="attendance-button">Assign Subject</button>
    </form>
</div>

</body>
</html>
