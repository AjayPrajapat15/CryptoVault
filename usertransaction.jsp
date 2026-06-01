<%@page import="com.univ.pojo.UserInfo"%>
<%
UserInfo u = (UserInfo) session.getAttribute("user");
if(u == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<%@ page import="java.util.*, com.univ.pojo.Transaction, com.univ.daoimpl.TransactionDaoImpl" %>

<%
TransactionDaoImpl dao = new TransactionDaoImpl();
List<Transaction> list = dao.getUserTransactions(u.getId());
%>

<!DOCTYPE html>
<html>
<head>
<title>User Transactions</title>

<link rel="stylesheet" href="/cryptoApp1/css/templatemo-crypto-style.css">


</head>

<body>

<div class="user-card">
    <h2> Transactions History</h2>
     <a href="wallet.jsp"> Back</a>
</div>
     <table class="user-table">
           <tr>
               <th>S.No</th>
               <th>Type</th>
               <th>Coin</th>
               <th>Qty</th>
               <th>Total</th>
               <th>Date</th>
          </tr>

          <%
             int i = 1;
             for(Transaction t : list){
          %>

          <tr>
              <td><%=i++ %></td>
              <td class="<%= t.getType().equals("BUY")?"green":"red" %>">
              <%= t.getType() %>
              </td>

                  <td><%= t.getCoinname()==null?"-":t.getCoinname() %></td>
                  <td><%= t.getQuantity() %></td>
                  <td>$<%= t.getAmount() %></td>
                  <td><%= t.getDate() %></td>

         </tr>

         <% 
         } 
         %>

        </table>
      

</body>
</html>