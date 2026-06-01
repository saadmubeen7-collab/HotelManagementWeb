
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="navbar">

    <c:choose>

        <c:when test="${sessionScope.role == 'ADMIN'}">

           <a href="${pageContext.request.contextPath}/admin/home">
               Home
           </a>

           <a href="${pageContext.request.contextPath}/admin/rooms">
               Room Management
           </a>

            <a href="${pageContext.request.contextPath}/customer/reports/bookings">
                Reports
            </a>

        </c:when>

        <c:otherwise>

            <a href="${pageContext.request.contextPath}/customer/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/customer/bookings/create">
                Booking
            </a>

            <a href="${pageContext.request.contextPath}/customer/reports/bookings">
                Reports
            </a>

        </c:otherwise>

    </c:choose>

    <a href="${pageContext.request.contextPath}/logout">
        Logout
    </a>

</div>