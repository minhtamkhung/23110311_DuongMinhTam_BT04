<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>User Categories</title>
</head>
<body>
    <h2>User Home</h2>
    <a href="${pageContext.request.contextPath}/user/add">Add New Category</a>
    <h3>Categories</h3>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color: red"><%= request.getAttribute("error") %></p>
    <% } %>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Icon</th>
            <th>Actions</th>
        </tr>
        <c:forEach items="${categories}" var="category">
            <tr>
                <td>${category.cateid}</td>
                <td>${category.catename}</td>
                <td>
                    <c:if test="${not empty category.icons}">
                        <img src="${pageContext.request.contextPath}/images/${category.icons}" width="50" height="50"/>
                    </c:if>
                </td>
                <td>
                    <c:if test="${category.user.id == sessionScope.user.id}">
                        <a href="${pageContext.request.contextPath}/user/edit/${category.cateid}">Edit</a>
                        <a href="${pageContext.request.contextPath}/user/delete/${category.cateid}" 
                           onclick="return confirm('Are you sure to delete?')">Delete</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>