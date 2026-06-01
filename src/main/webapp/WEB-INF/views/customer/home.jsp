<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Customer Home</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h1> Welcome</h1>

<h3> ${sessionScope.loggedInUser}</h3>

<a href="${pageContext.request.contextPath}/logout"> Logout</a>

<br><br>

<a href="${pageContext.request.contextPath}/customer/bookings/create">

    Create Booking

</a>

<br><br>

<a href="${pageContext.request.contextPath}/customer/reports/bookings">

    View Booking Report

</a>

<br><br>

<a href="${pageContext.request.contextPath}/customer/reports/async">

    Generate Async Report

</a>

</body>
</html>