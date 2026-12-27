<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Enter Marks</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="AdminDashboardServlet" class="btn btn-sm btn-secondary mb-3">Back to Dashboard</a>
    <h4>Enter Marks</h4>
    <form action="EnterMarksServlet" method="post" class="row g-2">
        <div class="col-md-2">
            <select class="form-select" name="studentId" required>
                <%
                    List<String[]> studentList = (List<String[]>) request.getAttribute("studentList");
                    for (String[] row : studentList) {
                %>
                    <option value="<%= row[0] %>"><%= row[1] %> (<%= row[2] %>)</option>
                <% } %>
            </select>
        </div>
        <div class="col-md-2"><input type="text" class="form-control" name="subject" placeholder="Subject" required></div>
        <div class="col-md-2"><input type="text" class="form-control" name="examType" placeholder="Exam Type" required></div>
        <div class="col-md-2"><input type="number" class="form-control" name="obtained" placeholder="Marks Obtained" required></div>
        <div class="col-md-2"><input type="number" class="form-control" name="max" placeholder="Max Marks" required></div>
        <div class="col-md-2"><button type="submit" class="btn btn-success">Save</button></div>
    </form>
</div>
</body>
</html>
