<%@page import="java.util.List"%>
<%@page import="com.univ.pojo.Transaction"%>
<%@page import="com.univ.daoimpl.TransactionDaoImpl"%>
<%@page import="com.univ.pojo.UserInfo"%>

<%
UserInfo u = (UserInfo) session.getAttribute("user");

if(u == null || !"admin".equals(u.getRole())){
    response.sendRedirect("login.jsp");
    return;
}

TransactionDaoImpl dao = new TransactionDaoImpl();
List<Transaction> list = dao.getAllTransactions();
%>

<!DOCTYPE html>
<html>
<head>
<title>Admin Transactions</title>
 

<link rel="stylesheet" href="/cryptoApp1/css/templatemo-crypto-style.css">

</head>

<body>

<div class="admin-card top">
    <h2>Admin Transaction History</h2>
    <a href="dashboard.jsp"> Back</a>
</div>

<div class="admin-card">
<table class="admin-table">

<table>

<tr>
<th>S.No</th>
<th>User-ID</th>
<th>User</th>
<th>Type</th>
<th>Coin</th>
<th>Qty</th>
<th>Price</th>
<th>Total</th>
<th>Date</th>
</tr>

<%
int i=1;
for(Transaction t : list){
String type = t.getType();

%>

<tr>
<td><%=i++ %></td>

<td><%= t.getUserid() %></td>

<td><%= t.getUsername() %></td>

<td class="
<%= type.equals("BUY")?"buy":
    type.equals("SELL")?"sell":
    type.equals("DEPOSIT")?"deposit":"withdraw" %>">
    <%= type %>
</td>

<td><%= t.getCoinname()==null?"-":t.getCoinname() %></td>

<td><%= t.getQuantity() %></td>

<td>$<%= t.getPrice() %></td>

<td>$<%= t.getAmount() %></td>

<td><%= t.getDate() %></td>

</tr>

<% } %>


</table>
</table>
</div>




</body>
</html>