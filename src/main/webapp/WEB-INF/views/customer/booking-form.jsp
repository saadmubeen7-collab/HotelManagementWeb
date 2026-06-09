<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Create Booking</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Create Booking - SPRING VERSION</h2>
<div class="container">
    <div class="card">
<form method="post"
     action="${pageContext.request.contextPath}/spring/customer/bookings/create">

    <label>Customer ID</label>

    <input type="number"
           name="customerId"
           required>

    <br><br>

    <label>Room</label>

    <select name="roomId">

        <c:forEach var="room"
                   items="${rooms}">

            <option value="${room.roomId}">

                <c:out value="${room.roomNumber}"/>

                -

                <c:out value="${room.roomType}"/>

            </option>

        </c:forEach>

    </select>

    <br><br>

    <label>Check In</label>

    <input type="date"
           name="checkInDate"
           required>

    <br><br>

    <label>Check Out</label>

    <input type="date"
           name="checkOutDate"
           required>

    <br><br>

    <button type="submit">
        Create Booking
    </button>

</form>

    </div>
</div>
<p>

    <c:out value="${errorMessage}"/>

</p>

</body>
</html>