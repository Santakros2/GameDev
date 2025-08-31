<%@page import="com.game.model.Game"%>
<%@page import="com.game.dao.GameDao"%>
<%@page import="com.game.model.Order"%>
<%@page import="com.game.dao.OrderDao"%>
<%@page import="com.game.model.User"%>
<%@page import="com.game.model.OrderInfo"%>
<%@page import="java.util.List"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Order Details</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; padding: 20px; }
        .container { width: 80%; margin: auto; padding: 20px; border: 1px solid #ddd; border-radius: 10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        .btn { display: inline-block; padding: 10px 20px; background: blue; color: white; text-decoration: none; border-radius: 5px; margin-top: 20px; }
    </style>
</head>
<body>

<div class="container">
    <h2>Order Details</h2>
    <div>
    <%
        List<OrderInfo> orderInfo = (List<OrderInfo>)request.getAttribute("orderInfo");
        User user =(User)session.getAttribute("activeUser");
    %>

    
    <p><strong>User:</strong> <%=user.getName()%>(<%=user.getEmail()%>)</p>
    <p><strong>Order Date:</strong> 2025-04-03</p>

    <h3>Games Purchased</h3>
    <%for(OrderInfo o: orderInfo){
        OrderDao dao = new OrderDao();
        List<Order> orders = dao.getOrder(user.getId(), o.getOrderId());
    %>
    <p><strong>Order ID:</strong> <%=o.getOrderId()%></p>
    <table>
        
        <tr>
            <th>Game Name</th>
            <th>Price</th>
        </tr>
        <%for (Order order: orders){
            GameDao gdao = new GameDao();
            Game game = gdao.getGameById(order.getGameId());
        
        %>
        <tr>
            <td><%=game.getName()%></td>
            <td><%=game.getPrice()%></td>
        </tr>
        <%}%>
        
    </table>

    <p><strong>Total Price:</strong> <%=o.getTotalCost()%></p>
    <hr>
    <%}%>
    </div>
    <a href="homepage.jsp" class="btn">Back to Home</a>
</div>

</body>
</html>