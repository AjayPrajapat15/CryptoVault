<%@page import="com.univ.daoimpl.CryptoDaoImpl"%>
<%@page import="com.univ.pojo.Crypto"%>

<%
int id = Integer.parseInt(request.getParameter("id"));
CryptoDaoImpl dao = new CryptoDaoImpl();
Crypto c = dao.getCryptoById(id);
%>

<form action="UpdateCryptoServlet" method="post">
    <input type="hidden" name="id" value="<%=c.getId()%>">

    <input type="text" value="<%=c.getCoinname()%>" readonly>
    <input type="text" value="<%=c.getSymbol()%>" readonly>

    <input type="number" step="0.01" name="price" value="<%=c.getPrice()%>">

    <button type="submit">Update Price</button>
</form>