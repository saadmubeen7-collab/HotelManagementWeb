<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Error</title>
</head>
<body>

<h2>Error</h2>

<p>${errorMessage}</p>

<a href="${pageContext.request.contextPath}/spring/login">
    Back
</a>

</body>
</html>