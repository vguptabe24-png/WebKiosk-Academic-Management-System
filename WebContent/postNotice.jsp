<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Post Notice</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <a href="AdminDashboardServlet" class="btn btn-sm btn-secondary mb-3">Back to Dashboard</a>
    <h4>Post Notice</h4>
    <form action="PostNoticeServlet" method="post">
        <div class="mb-3"><input type="text" class="form-control" name="title" placeholder="Title" required></div>
        <div class="mb-3"><textarea class="form-control" name="content" rows="4" placeholder="Content" required></textarea></div>
        <button type="submit" class="btn btn-success">Post</button>
    </form>
</div>
</body>
</html>
