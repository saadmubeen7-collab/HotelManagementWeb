<%@ page contentType="text/html;charset=UTF-8" %>

<%@ taglib prefix="c"
           uri="jakarta.tags.core" %>

<!DOCTYPE html>

<html>
<head>
    <title>Rooms</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Room Management</h2>
<a href="${pageContext.request.contextPath}/spring/admin/rooms/add">Add Room</a>

<br><br>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Room Number</th>
        <th>Type</th>
        <th>Price</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="room"
               items="${rooms}">

        <tr>
            <td>
                <c:out value="${room.roomId}"/>
            </td>
            <td>
                <c:out value="${room.roomNumber}"/>
            </td>
            <td>
                <c:out value="${room.roomType}"/>
            </td>
            <td>
                <c:out value="${room.price}"/>
            </td>
            <td>
                <c:out value="${room.status}"/>
            </td>
            <td>
                <a href="${pageContext.request.contextPath}/spring/admin/rooms/edit?roomId=${room.roomId}">Edit</a>

                <form action="${pageContext.request.contextPath}/spring/admin/rooms/delete" method="post" style="display:inline">
                    <input type="hidden" name="roomId" value="${room.roomId}" />
                    <button type="submit" onclick="return confirm('Delete room ${room.roomNumber}?')">Delete</button>
                </form>

                <form action="${pageContext.request.contextPath}/spring/admin/rooms/status" method="post" style="display:inline">
                    <input type="hidden" name="roomId" value="${room.roomId}" />
                    <select name="status">
                                <option value="AVAILABLE" <c:if test="${room.status=='AVAILABLE'}">selected</c:if>>AVAILABLE</option>
                                <option value="OCCUPIED" <c:if test="${room.status=='OCCUPIED'}">selected</c:if>>OCCUPIED</option>
                                <option value="MAINTENANCE" <c:if test="${room.status=='MAINTENANCE'}">selected</c:if>>MAINTENANCE</option>
                    </select>
                    <button type="submit">Update</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>