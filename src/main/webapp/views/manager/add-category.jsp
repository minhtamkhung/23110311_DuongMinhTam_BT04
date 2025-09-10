<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Add Category - Manager</title>
</head>
<body>
    <h2>Add Category</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/manager/add" method="post" enctype="multipart/form-data">
        <label>Cate ID: <input type="text" name="cateid" required></label><br>
        <label>Category Name: <input type="text" name="catename" required></label><br>
        <label>Icon: <input type="file" name="icons" accept="image/*"></label><br>
        <input type="submit" value="Save">
    </form>
    <a href="${pageContext.request.contextPath}/manager/home">Back to Categories</a>
</body>
</html>