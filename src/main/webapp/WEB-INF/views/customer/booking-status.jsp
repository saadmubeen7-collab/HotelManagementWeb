<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>

<p>ID:
    <c:out value="${booking.bookingId}"/>
</p>

<p>Room:
    <c:out value="${booking.room.roomNumber}"/>
</p>

<p>Status:
    <c:out value="${booking.bookingStatus}"/>
</p>

<p>Check-In:
    <c:out value="${booking.checkInDate}"/>
</p>

<p>Check-Out:
    <c:out value="${booking.checkOutDate}"/>
</p>

<c:if test="${booking.payment != null}">
    <p>Payment Status:
        <c:out value="${booking.payment.paymentStatus}"/>
    </p>

    <p>Amount:
        <c:out value="${booking.payment.amount}"/>
    </p>
</c:if>

</body>
</html>