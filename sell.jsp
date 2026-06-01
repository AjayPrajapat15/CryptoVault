<%@ page import="com.univ.pojo.UserInfo" %>
<%
UserInfo u = (UserInfo) session.getAttribute("user");
if(u == null){
    response.sendRedirect("login.jsp");
    return;
}

int cryptoId = Integer.parseInt(request.getParameter("id"));
%>

<h1 style="color:#b87333;">Sell Crypto</h1>

<form action="SellServlet" method="post">
    
    <input type="hidden" name="cryptoId" value="<%=cryptoId%>">

    <input type="number" name="amount" placeholder="Enter Quantity" required>

    <button type="submit">Sell</button>

</form>
<<style>
           body {
    background: linear-gradient(135deg, #020617, #0f172a);

</style>