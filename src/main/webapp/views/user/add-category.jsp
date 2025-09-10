<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Category</title>
</head>
<body>
    <h2>Add Category</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red;"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/user/add" method="post" enctype="multipart/form-data">
        <label>Cate ID: <input type="text" name="cateid" required></label><br>
        <label>Category Name: <input type="text" name="catename" required></label><br>
        <label>Icon: <input type="file" name="icons" accept="image/*"></label><br>
        <input type="submit" value="Save">
    </form>
</body>
</html>