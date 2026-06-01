<%@page import="com.univ.daoimpl.PortfolioDaoImpl"%>
<%@page import="com.univ.pojo.UserInfo"%>

<%
UserInfo u = (UserInfo) session.getAttribute("user");

if(u == null){
    response.sendRedirect("login.jsp");
    return;
}

PortfolioDaoImpl dao = new PortfolioDaoImpl();
List<Portfolio> list = dao.getUserPortfolio(u.getId());


%>

<%@page import="java.util.List"%>
<%@page import="com.univ.pojo.Portfolio"%>


<%
double totalCurrent = 0;
double totalInvestment = 0;
double profitLoss = 0;


for(Portfolio p : list){

    double invest = p.getAvgprice() * p.getQuantity();
    double current = p.getCurrentprice() * p.getQuantity();

    totalInvestment += invest;
    totalCurrent += current;
}

profitLoss = totalCurrent - totalInvestment;
%>

<!DOCTYPE html>
<html>
<head>
    <title>Portfolio</title>
    <link rel="stylesheet" href="/cryptoApp1/css/templatemo-crypto-style.css">
</head>
<body>


<div class="portfolio-card top-card">


    <h2>My Portfolio</h2>
    <h3>Holding</h3>

    <h1>$<%= totalCurrent %></h1>

    <p class="<%= profitLoss>=0?"profit":"loss" %>">
        <%= profitLoss>=0?"+":"" %>$<%= profitLoss %>
    </p>

    <p style="color:#aaa;">Total Invested: $<%= totalInvestment %></p>

</div>

<div class="portfolio-card">

<table class="portfolio-table">

<thead>
    <tr>
        <th>Coin</th>
        <th>Quantity</th>
        <th>Avg Price</th>
        <th>Current</th>
        <th>Invested</th>
        <th>Value</th>
        <th>P/L</th>
    </tr>
</thead>

<tbody>

<a href="dashboard.jsp">Back</a>
<%
for(Portfolio p : list){

    double invest = p.getAvgprice() * p.getQuantity();
    double current = p.getCurrentprice() * p.getQuantity();
    double pl = current - invest;
%>

<tr>

    <td>
        <div class="coin-box">
            <div class="coin-icon">💰</div>
            <div>
                <div><%= p.getCoinname() %></div>
                <small style="color:#aaa;"><%= p.getSymbol() %></small>
            </div>
        </div>
    </td>

    <td><%= p.getQuantity() %></td>

    <td>$<%= p.getAvgprice() %></td>

    <td>$<%= p.getCurrentprice() %></td>

    <td>$<%= invest %></td>

    <td>$<%= current %></td>

    <td class="<%= pl>=0?"profit":"loss" %>">
        <%= pl>=0?"+":"" %>$<%= pl %>
    </td>

</tr>

<%
}
%>

</tbody>

</table>

</div>

</body>
</html>