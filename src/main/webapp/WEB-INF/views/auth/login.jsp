<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
 <jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>Login</h2>
<div class="container">
    <div class="card">
<form method="post" action="${pageContext.request.contextPath}/spring/login">

    <label>Email</label>
    <input type="email" name="email" required>

    <br><br>

    <label>Password</label>
    <input type="password" name="password" required>

    <br><br>

    <button type="submit"> Login </button>

</form>

    </div>
</div>

<p>${errorMessage}</p>

<a href="${pageContext.request.contextPath}/spring/register"> Register Here </a>

</body>
</html>