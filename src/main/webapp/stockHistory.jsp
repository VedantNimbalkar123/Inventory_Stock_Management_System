<%@ page import="java.util.List, pojos.StockTransaction" %>
<!DOCTYPE html>
<html>
<head>
    <title>Stock History</title>
</head>
<body>

<h2>Stock History</h2>

<table border="1" cellpadding="5">
    <tr>
        <th>Txn ID</th>
        <th>Product ID</th>
        <th>Quantity</th>
        <th>Type</th>
        <th>Date</th>
    </tr>

<%
    List<StockTransaction> list =
        (List<StockTransaction>) request.getAttribute("historyList");

    if (list != null) {
        for (StockTransaction st : list) {
%>
    <tr>
        <td><%= st.getTransactionId() %></td>
        <td><%= st.getProductId() %></td>
        <td><%= st.getChangeQty() %></td>
        <td><%= st.getTransactionType() %></td>
        <td><%= st.getTransactionDate() %></td>
    </tr>
<%
        }
    }
%>

</table>

<br>
<a href="dashboard">Back to Dashboard</a>

</body>
</html>
