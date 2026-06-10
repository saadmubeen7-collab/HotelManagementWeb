<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Booking Success</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/views/common/header.jsp"/>
<h2>
    Booking Created Successfully
</h2>

<a href="${pageContext.request.contextPath}/spring/customer/home">

    Back To Home

</a>

</body>
</html>