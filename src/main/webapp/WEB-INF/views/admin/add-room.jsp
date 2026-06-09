<%@ page contentType="text/html;charset=UTF-8" %>
${errorMessage}
<!DOCTYPE html>

<html>

<head>

    <title>Add Room</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

</head>

<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Add Room</h2>

<form action="${pageContext.request.contextPath}/spring/spring/admin/rooms/add"
      method="post">

    <label>
        Room Number
    </label>

    <input type="text"
           name="roomNumber"
           required>

    <br><br>

    <label>
        Room Type
    </label>

    <select name="roomType">

        <option value="STANDARD">
            STANDARD
        </option>

        <option value="DELUXE">
            DELUXE
        </option>

        <option value="SUITE"> SUITE
        </option>

    </select>

    <br><br>

    <label> Price </label>

    <input type="number" step="0.01" name="price" required>

    <br><br>

    <button type="submit">  Save </button>
</form>

<p> ${errorMessage}</p>
</body>
</html>