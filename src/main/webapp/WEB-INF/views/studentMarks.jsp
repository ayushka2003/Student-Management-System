<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>My Marks</title>
</head>
<body>
    <h2>My Marks</h2>
    <table border="1" cellpadding="6">
        <tr>
            <th>Subject</th>
            <th>Semester</th>
            <th>Exam Type</th>
            <th>Marks</th>
        </tr>
        <c:forEach var="m" items="${studentMarks}">
            <tr>
                <td>${m.subjectName}</td>
                <td>${m.semester}</td>
                <td>${m.examType}</td>
                <td>${m.marks}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
