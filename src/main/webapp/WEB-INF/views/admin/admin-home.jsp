<%@ page contentType="text/html;charset=UTF-8" %>

<html>

<head>

    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

</head>

<body>

<jsp:include page="/WEB-INF/views/common/header.jsp"/>

<div class="container">

    <div class="card">

        <h1>Admin Dashboard</h1>
        <hr>

        <h3>System Statistics</h3>

        <p>
            <strong>Total Rooms:</strong>
            ${totalRooms}
        </p>

        <p>
            <strong>Available Rooms:</strong>
            ${availableRooms}
        </p>

        <p>
            <strong>Occupied Rooms:</strong>
            ${occupiedRooms}
        </p>

        <hr>

        <p>
            Welcome Administrator
        </p>

        <br>

        <h3>Available Modules</h3>

        <ul>

            <li>
                Room Management
            </li>

            <li>
                Booking Reports
            </li>

            <li>
                System Monitoring
            </li>

        </ul>

    </div>

</div>

</body>

</html>