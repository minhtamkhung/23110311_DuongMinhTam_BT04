<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Add Category - Admin</title>
</head>
<body>
    <h2>Add Category</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/admin/add" method="post" enctype="multipart/form-data">
        <label>Cate ID: <input type="text" name="cateid" required></label><br>
        <label>Category Name: <input type="text" name="catename" required></label><br>
        <label>User: 
            <select name="user_id" required>
                <option value="">-- Select User --</option>
                <c:forEach items="${allUsers}" var="user">
                    <option value="${user.id}">${user.hoten} (ID: ${user.id})</option>
                </c:forEach>
            </select>
        </label><br>
        <label>Icon: <input type="file" name="icons" accept="image/*"></label><br>
        <input type="submit" value="Save">
    </form>
    <a href="${pageContext.request.contextPath}/admin/home">Back to Categories</a>
</body>
</html>