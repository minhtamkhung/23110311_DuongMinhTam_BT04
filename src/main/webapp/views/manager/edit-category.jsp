<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Edit Category - Manager</title>
</head>
<body>
    <h2>Edit Category</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red"><%= request.getAttribute("error") %></p>
    <% } %>
    <form action="${pageContext.request.contextPath}/manager/edit" method="post" enctype="multipart/form-data">
        <input type="hidden" name="cateid" value="${cateidStr}">
        <label>Cate ID: <input type="text" name="cateid" value="${category.cateid}" readonly></label><br>
        <label>Category Name: <input type="text" name="catename" value="${category.catename}" required></label><br>
        <label>Icon: 
            <c:if test="${not empty category.icons}">
                <img src="${pageContext.request.contextPath}/images/${category.icons}" width="50" height="50"/><br>
            </c:if>
            <input type="file" name="icons" accept="image/*">
        </label><br>
        <input type="submit" value="Save">
    </form>
    <a href="${pageContext.request.contextPath}/manager/home">Back to Categories</a>
</body>
</html>