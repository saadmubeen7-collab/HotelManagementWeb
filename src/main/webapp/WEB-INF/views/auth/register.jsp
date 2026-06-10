<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Customer Registration</h2>

<form method="post" action="${pageContext.request.contextPath}/spring/register">

    <input type="text" name="name" placeholder="Name" required>

    <br><br>

    <input type="email" name="email" placeholder="Email" required>

    <br><br>

    <input type="text" name="phone" placeholder="Phone" required>

    <br><br>

    <input type="password" name="password" placeholder="Password" required>

    <br><br>

    <button type="submit"> Register </button>
</form>

<p> ${errorMessage} </p>
</body>
</html>