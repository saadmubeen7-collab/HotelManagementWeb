<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Payment</title>
</head>
<body>

<h2>Payment Details</h2>

<p>Payment ID: ${payment.paymentId}</p>

<p>Amount: ${payment.amount}</p>

<p>Status: ${payment.paymentStatus}</p>

<form method="post"
      action="${pageContext.request.contextPath}/spring/customer/payment/complete">

    <input type="hidden"
           name="paymentId"
           value="${payment.paymentId}">

    <button type="submit">
        Pay Now
    </button>

</form>

</body>
</html>