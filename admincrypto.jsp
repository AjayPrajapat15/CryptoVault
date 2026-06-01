

<%@page import="com.univ.pojo.UserInfo"%>
<%@ page import="java.util.*" %>
<%@ page import="com.univ.pojo.Crypto" %>
<%@ page import="com.univ.daoimpl.CryptoDaoImpl" %>

<%
CryptoDaoImpl dao = new CryptoDaoImpl();
List<Crypto> list = dao.getAllCrypto();
%>

<div class="card" style="margin:20px;">
    <h1 style="color:#b87333;">Add Crypto</h1>

    <form action="AddCryptoServlet" method="post">
        <input type="text" name="coinname" placeholder="Crypto Name" required>
        <input type="text" name="symbol" placeholder="Symbol" required>
        <input type="number" step="0.01" name="price" placeholder="Price" required>

        <button type="submit">Add Crypto </button>
    </form>
</div>

<div class="card" style="margin:20px;">
     <h2 style="color:#b87333;">All Crypto</h2>
     <br>

     <table style="width:100%; color:white; border-collapse:collapse;" border="1">
        <tr>
            <th>ID</th>
            <th>Coin-Name</th>
            <th>Symbol</th>
            <th>Price</th>
            <th>Action</th>
        </tr>

        <%
        for(Crypto c : list){
        %>
        <tr>
            <td><%=c.getId()%></td>
            <td><%=c.getCoinname()%></td>
            <td><%=c.getSymbol()%></td>
            <td><%=c.getPrice()%></td>
            <td>
                <a href="DeleteCryptoServlet?id=<%=c.getId()%>">Delete</a>            
                <a href="editcrypto.jsp?id=<%=c.getId()%>">Edit</a>

            </td>
        </tr>
        <%
        }
        %>
    </table>
</div>

<a href="dashboard.jsp">Back to Dashboard</a>
 <<style>
           body {
    background: linear-gradient(135deg, #020617, #0f172a);

</style>