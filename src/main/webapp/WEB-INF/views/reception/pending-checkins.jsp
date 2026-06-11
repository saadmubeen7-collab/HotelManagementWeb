<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Pending Check-Ins</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Pending Check-Ins for <c:out value="${checkInDate}"/></h2>

<p><a href="${pageContext.request.contextPath}/spring/reception/dashboard">Back to Dashboard</a></p>

<c:if test="${empty bookings}">
    <p>No pending check-ins for today.</p>
</c:if>

<c:if test="${not empty bookings}">
    <table border="1" cellpadding="10">
        <tr>
            <th>Booking ID</th>
            <th>Customer Name</th>
            <th>Room Number</th>
            <th>Check-In Date</th>
            <th>Check-Out Date</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="booking" items="${bookings}">
            <tr>
                <td><c:out value="${booking.bookingId}"/></td>
                <td><c:out value="${booking.customer.name}"/></td>
                <td><c:out value="${booking.room.roomNumber}"/></td>
                <td><c:out value="${booking.checkInDate}"/></td>
                <td><c:out value="${booking.checkOutDate}"/></td>
                <td><c:out value="${booking.bookingStatus}"/></td>
                <td>
                    <c:if test="${booking.bookingStatus == 'CONFIRMED'}">
                        <form action="${pageContext.request.contextPath}/spring/reception/checkin" method="post" style="display:inline">
                            <input type="hidden" name="bookingId" value="${booking.bookingId}" />
                            <button type="submit">Mark Check-In</button>
                        </form>
                    </c:if>
                    <c:if test="${booking.bookingStatus == 'CHECKED_IN'}">
                        <span style="color: green;">✓ Checked In</span>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if>

</body>
</html>


