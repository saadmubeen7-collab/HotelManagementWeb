<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Report</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h1>Booking Report</h1>

<table>

    <tr>
        <th>Booking ID</th>
        <th>Check In</th>
        <th>Check Out</th>
        <th>Status</th>
    </tr>

    <c:forEach var="booking"
               items="${bookings}">

        <tr>

            <td>
                <c:out value="${booking.bookingId}"/>
            </td>

            <td>
                <c:out value="${booking.checkInDate}"/>
            </td>

            <td>
                <c:out value="${booking.checkOutDate}"/>
            </td>

            <td>
                <c:out value="${booking.bookingStatus}"/>
            </td>

        </tr>

    </c:forEach>

</table>

<h3>Total Bookings : ${totalBookings}</h3>


</body>
</html>