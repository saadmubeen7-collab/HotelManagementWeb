<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Reception Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        .dashboard-stats {
            display: flex;
            gap: 20px;
            margin: 20px 0;
        }
        .stat-card {
            border: 1px solid #ddd;
            padding: 20px;
            border-radius: 5px;
            flex: 1;
            text-align: center;
        }
        .stat-number {
            font-size: 32px;
            font-weight: bold;
            color: #0066cc;
        }
        .stat-label {
            margin-top: 10px;
            color: #666;
        }
        .action-buttons {
            margin-top: 20px;
            display: flex;
            gap: 10px;
        }
        .action-buttons a {
            padding: 10px 20px;
            background-color: #0066cc;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .action-buttons a:hover {
            background-color: #0052a3;
        }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Reception Dashboard</h2>

<div class="dashboard-stats">
    <div class="stat-card">
        <div class="stat-number"><c:out value="${checkInsCount}"/></div>
        <div class="stat-label">Pending Check-Ins (Today)</div>
    </div>
    <div class="stat-card">
        <div class="stat-number"><c:out value="${checkOutsCount}"/></div>
        <div class="stat-label">Pending Check-Outs (Today)</div>
    </div>
    <div class="stat-card">
        <div class="stat-number"><c:out value="${totalToday}"/></div>
        <div class="stat-label">Total Operations Today</div>
    </div>
    <div class="stat-card">
        <div class="stat-number">
            <c:out value="${availableRooms}"/>
        </div>
        <div class="stat-label">
            Available Rooms
        </div>
    </div>

    <div class="stat-card">
        <div class="stat-number">
            <c:out value="${occupiedRooms}"/>
        </div>
        <div class="stat-label">
            Occupied Rooms
        </div>
    </div>
</div>

<div class="action-buttons">
    <a href="${pageContext.request.contextPath}/spring/reception/checkins">View Check-Ins</a>
    <a href="${pageContext.request.contextPath}/spring/reception/checkouts">View Check-Outs</a>
</div>

</body>
</html>

