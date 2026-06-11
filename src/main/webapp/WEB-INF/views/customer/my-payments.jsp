<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>My Payments</title>
</head>
<body>

<h2>My Payments</h2>

<table border="1">

    <tr>
        <th>Payment ID</th>
        <th>Amount</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <c:forEach items="${payments}" var="payment">

        <tr>

            <td>${payment.paymentId}</td>

            <td>${payment.amount}</td>

            <td>${payment.paymentStatus}</td>

            <td>

                <c:if test="${payment.paymentStatus == 'PENDING'}">

                    <a href="${pageContext.request.contextPath}/spring/customer/payment?paymentId=${payment.paymentId}">
                        Pay Now
                    </a>

                </c:if>

                <c:if test="${payment.paymentStatus == 'COMPLETED'}">

                    Paid

                </c:if>

            </td>

        </tr>

    </c:forEach>

</table>

</body>
</html>