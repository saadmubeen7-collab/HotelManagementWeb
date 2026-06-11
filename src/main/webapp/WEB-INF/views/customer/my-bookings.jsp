<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Bookings</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>My Bookings</h2>
<c:if test="${empty bookings}">
    <p>No bookings found.</p>
</c:if>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Room</th>
        <th>Check-In</th>
        <th>Check-Out</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="b" items="${bookings}">
        <tr>
            <td><c:out value="${b.bookingId}"/></td>
            <td><c:out value="${b.room.roomNumber}"/></td>
            <td><c:out value="${b.checkInDate}"/></td>
            <td><c:out value="${b.checkOutDate}"/></td>
            <td><c:out value="${b.bookingStatus}"/></td>
            <td>
                <a href="${pageContext.request.contextPath}/spring/customer/bookings/status?bookingId=${b.bookingId}">Track</a>
                <form action="${pageContext.request.contextPath}/spring/customer/bookings/cancel" method="post" style="display:inline">
                    <input type="hidden" name="bookingId" value="${b.bookingId}" />
                    <input type="hidden" name="customerId" value="${customerId}" />
                    <button type="submit" onclick="return confirm('Cancel booking ${b.bookingId}?')">Cancel</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

