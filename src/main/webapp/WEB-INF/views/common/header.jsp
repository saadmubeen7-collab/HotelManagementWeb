<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="navbar">

    <c:choose>

        <c:when test="${sessionScope.role == 'ADMIN'}">

           <a href="${pageContext.request.contextPath}/spring/admin/home">
               Home
           </a>

           <a href="${pageContext.request.contextPath}/spring/admin/rooms">
               Room Management
           </a>

            <a href="${pageContext.request.contextPath}/spring/admin/reports/bookings">
                Reports
            </a>

        </c:when>

        <c:when test="${sessionScope.role == 'RECEPTIONIST'}">

            <a href="${pageContext.request.contextPath}/spring/reception/dashboard">
                Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/spring/reception/checkins">
                Check-Ins
            </a>

            <a href="${pageContext.request.contextPath}/spring/reception/checkouts">
                Check-Outs
            </a>

        </c:when>

        <c:otherwise>

            <a href="${pageContext.request.contextPath}/spring/customer/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/spring/customer/bookings/create">
                Booking
            </a>

            <a href="${pageContext.request.contextPath}/spring/admin/reports/bookings">
                Reports
            </a>
            <a href="${pageContext.request.contextPath}/spring/customer/payments">
                My Payments
            </a>

        </c:otherwise>

    </c:choose>

    <a href="${pageContext.request.contextPath}/spring/logout">
        Logout
    </a>

</div>