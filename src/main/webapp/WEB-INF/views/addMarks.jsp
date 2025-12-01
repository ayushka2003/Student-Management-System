<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Add / Update Marks</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/addmarks.css">
</head>

<body class="addmarks-body">

    <!-- 🌸 Header Bar -->
    <header class="addmarks-header">
        <h2>📘 Add / Update Marks</h2>
        <a href="${pageContext.request.contextPath}/teacher-dashboard" class="back-to-dashboard">⬅ Back to Dashboard</a>
    </header>

    <!-- 🌸 Main Card -->
    <div class="addmarks-container">
        <!-- ✅ FIXED ACTION URL -->
        <form action="${pageContext.request.contextPath}/teacher/saveMarks" method="post">

            <!-- Filters Section -->
            <div class="filters">
                <label>Subject:</label>
                <select name="subjectId" required>
                    <option value="">-- Select Subject --</option>
                    <c:forEach var="sub" items="${teacherSubjects}">
                        <option value="${sub.id}">${sub.subjectName}</option>
                    </c:forEach>
                </select>
                <!-- ✅ Hidden field to send subjectName -->
                <input type="hidden" name="subjectName" id="subjectName">

                <label>Semester:</label>
                <select name="semester" required>
                    <option value="">-- Select Semester --</option>
                    <option value="Sem-1">Sem-1</option>
                    <option value="Sem-2">Sem-2</option>
                    <option value="Sem-3">Sem-3</option>
                    <option value="Sem-4">Sem-4</option>
                </select>

                <label>Exam Type:</label>
                <select name="examType" required>
                    <option value="">-- Select Exam Type --</option>
                    <option value="Midterm">Midterm</option>
                    <option value="Final">Final</option>
                </select>
            </div>

            <!-- Marks Table -->
            <table class="addmarks-table">
                <thead>
                    <tr>
                        <th>Roll No</th>
                        <th>Student Name</th>
                        <th>Marks</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="s" items="${students}">
                        <tr>
                            <td>${s.studId}</td>
                            <td>${s.fname}</td>
                            <td><input type="number" name="marks_${s.studId}" min="0" max="100" required></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>

            <div class="btn-section">
                <button type="submit" class="save-btn">💾 Save Marks</button>
            </div>
        </form>
    </div>

    <!-- ✅ JS to capture selected subject name -->
    <script>
    document.querySelector("select[name='subjectId']").addEventListener("change", function() {
        let selectedText = this.options[this.selectedIndex].text;
        document.getElementById("subjectName").value = selectedText;
    });
    </script>

</body>
</html>
