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