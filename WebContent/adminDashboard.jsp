<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
        <span class="navbar-brand">WebKiosk &mdash; Admin</span>
        <a href="LogoutServlet" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
</nav>
<div class="container">
    <div class="mb-4">
        <a href="MarkAttendanceServlet" class="btn btn-sm btn-primary">Mark Attendance</a>
        <a href="EnterMarksServlet" class="btn btn-sm btn-primary">Enter Marks</a>
        <a href="PostNoticeServlet" class="btn btn-sm btn-primary">Post Notice</a>
        <a href="TimetableServlet" class="btn btn-sm btn-secondary">View Timetable</a>
    </div>

    <h5>Add New Student</h5>
    <form action="AddStudentServlet" method="post" class="row g-2 mb-4">
        <div class="col"><input type="text" class="form-control" name="name" placeholder="Name" required></div>
        <div class="col"><input type="text" class="form-control" name="rollNo" placeholder="Roll No" required></div>
        <div class="col"><input type="text" class="form-control" name="course" placeholder="Course" required></div>
        <div class="col"><input type="text" class="form-control" name="semester" placeholder="Semester" required></div>
        <div class="col"><input type="password" class="form-control" name="password" placeholder="Password" required></div>
        <div class="col"><button type="submit" class="btn btn-success">Add</button></div>
    </form>

    <h5>All Students</h5>
    <table class="table table-bordered table-striped">
        <thead><tr><th>ID</th><th>Name</th><th>Roll No</th><th>Course</th><th>Semester</th></tr></thead>
        <tbody>
        <%
            List<String[]> studentList = (List<String[]>) request.getAttribute("studentList");
            for (String[] row : studentList) {
        %>
            <tr>
                <td><%= row[0] %></td>
                <td><%= row[1] %></td>
                <td><%= row[2] %></td>
                <td><%= row[3] %></td>
                <td><%= row[4] %></td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>
