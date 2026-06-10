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
        </tr>
    </c:forEach>
</table>
</body>
</html>