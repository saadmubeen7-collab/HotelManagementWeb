<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>

<html>
<head>
    <title>Edit Room</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Edit Room</h2>

<form action="${pageContext.request.contextPath}/spring/admin/rooms/edit" method="post">

    <input type="hidden" name="roomId" value="${room.roomId}" />

    <label>
        Room Number
    </label>
    <input type="text" name="roomNumber" value="${room.roomNumber}" required />

    <br><br>

    <label>
        Room Type
    </label>
    <select name="roomType">
        <c:forEach var="rt" items="${roomTypes}">
            <option value="${rt}" <c:if test="${rt==room.roomType}">selected</c:if>>${rt}</option>
        </c:forEach>
    </select>

    <br><br>

    <label> Price </label>
    <input type="number" step="0.01" name="price" value="${room.price}" required />

    <br><br>

    <label> Status </label>
    <select name="status">
        <c:forEach var="rs" items="${roomStatuses}">
            <option value="${rs}" <c:if test="${rs==room.status}">selected</c:if>>${rs}</option>
        </c:forEach>
    </select>

    <br><br>

    <button type="submit"> Update </button>

</form>

<p> ${errorMessage}</p>
</body>
</html>


