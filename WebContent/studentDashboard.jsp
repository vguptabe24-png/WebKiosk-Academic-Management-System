<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
        <span class="navbar-brand">WebKiosk &mdash; Student</span>
        <a href="LogoutServlet" class="btn btn-outline-light btn-sm">Logout</a>
    </div>
</nav>
<div class="container">
    <h4>Welcome, <%= request.getAttribute("studentName") %></h4>
    <p>
        Roll No: <%= request.getAttribute("rollNo") %> &nbsp;|&nbsp;
        Course: <%= request.getAttribute("course") %> &nbsp;|&nbsp;
        Semester: <%= request.getAttribute("semester") %>
    </p>

    <a href="TimetableServlet" class="btn btn-secondary btn-sm mb-3">View Timetable</a>

    <h5 class="mt-4">Attendance</h5>
    <table class="table table-bordered table-striped">
        <thead><tr><th>Subject</th><th>Present</th><th>Total</th><th>Percentage</th></tr></thead>
        <tbody>
        <%
            List<String[]> attendanceList = (List<String[]>) request.getAttribute("attendanceList");
            for (String[] row : attendanceList) {
        %>
            <tr>
                <td><%= row[0] %></td>
                <td><%= row[1] %></td>
                <td><%= row[2] %></td>
                <td><%= row[3] %>%</td>
            </tr>
        <% } %>
        </tbody>
    </table>

    <h5 class="mt-4">Marks</h5>
    <table class="table table-bordered table-striped">
        <thead><tr><th>Subject</th><th>Exam Type</th><th>Obtained</th><th>Max</th></tr></thead>
        <tbody>
        <%
            List<String[]> marksList = (List<String[]>) request.getAttribute("marksList");
            for (String[] row : marksList) {
        %>
            <tr>
                <td><%= row[0] %></td>
                <td><%= row[1] %></td>
                <td><%= row[2] %></td>
                <td><%= row[3] %></td>
            </tr>
        <% } %>
        </tbody>
    </table>

    <h5 class="mt-4">Notices</h5>
    <ul class="list-group mb-4">
        <%
            List<String[]> noticeList = (List<String[]>) request.getAttribute("noticeList");
            for (String[] row : noticeList) {
        %>
            <li class="list-group-item">
                <strong><%= row[0] %></strong> <span class="text-muted">(<%= row[2] %>)</span>
                <p class="mb-0"><%= row[1] %></p>
            </li>
        <% } %>
    </ul>
</div>
</body>
</html>
