<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Timetable</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="javascript:history.back()" class="btn btn-sm btn-secondary mb-3">Back</a>
    <h4>Timetable</h4>
    <table class="table table-bordered table-striped">
        <thead><tr><th>Course</th><th>Semester</th><th>Day</th><th>Period</th><th>Subject</th></tr></thead>
        <tbody>
        <%
            List<String[]> timetableList = (List<String[]>) request.getAttribute("timetableList");
            for (String[] row : timetableList) {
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
