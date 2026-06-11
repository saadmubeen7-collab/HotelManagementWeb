<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Receptionist Dashboard</title>
</head>
<body>

<h2>Receptionist Dashboard</h2>

<a href="${pageContext.request.contextPath}/spring/receptionist/checkins">
    Pending Check-Ins
</a>

<br><br>

<a href="${pageContext.request.contextPath}/spring/receptionist/checkouts">
    Pending Check-Outs
</a>

<br><br>

<a href="${pageContext.request.contextPath}/spring/receptionist/rooms">
    Available Rooms
</a>

</body>
</html>