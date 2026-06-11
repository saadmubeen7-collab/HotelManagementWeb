<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Booking History</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Booking History</h2>
<c:if test="${empty bookings}">
    <p>No booking history found.</p>
</c:if>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Room</th>
        <th>Check-In</th>
        <th>Check-Out</th>
        <th>Status</th>
    </tr>
    <c:forEach var="b" items="${bookings}">
        <tr>
            <td><c:out value="${b.bookingId}"/></td>
            <td><c:out value="${b.room.roomNumber}"/></td>
            <td><c:out value="${b.checkInDate}"/></td>
            <td><c:out value="${b.checkOutDate}"/></td>
            <td><c:out value="${b.bookingStatus}"/></td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

