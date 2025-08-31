<%@page import="java.util.ArrayList"%>
<%@page import="com.game.model.User"%>
<%@page import="com.game.dao.CartDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.game.model.CartItem" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@page import="java.sql.*" %>
<%
    HttpSession userSession = request.getSession();
    ArrayList<CartItem> cart = (ArrayList<CartItem>) userSession.getAttribute("items");
    
    User user = (User)session.getAttribute("activeUser");
    
    
    if (cart == null || cart.isEmpty()) {
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Game Cart - Game Zone</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: url('images/game-bg.jpg') no-repeat center center fixed;
            background-size: cover;
            color: white;
        }
        .cart-container {
            max-width: 900px;
            margin: auto;
            padding: 20px;
            background: rgba(0, 0, 0, 0.8);
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(255, 255, 255, 0.3);
        }
        .table {
            color: white;
        }
        .btn-action {
            margin-right: 5px;
        }
    </style>
</head>
<body>
    
<div class="container cart-container text-center">
    <h2 class="text-warning">🛒 Your Cart is Empty!</h2>
    <a href="GameStoreServlet" class="btn btn-primary">🎮 Continue Shopping</a>
</div>

</body>
</html>
<%
    return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <title>Game Cart - Game Zone</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: url('images/game-bg.jpg') no-repeat center center fixed;
            background-size: cover;
            color: white;
        }
        .cart-container {
            max-width: 100%;
            margin: auto;
            padding: 20px;
            background: rgba(0, 0, 0, 0.9);
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(255, 255, 255, 0.3);
        }
        .table {
            color: white;
        }
        .btn-action {
            margin-right: 5px;
        }
        img {
            width: 130px;
            height: auto;
        }

        
    </style>
</head>
<body>

<div class="container cart-container">
    <h2 class="text-center text-warning">🛒 Your Cart</h2>
    <table class="table table-dark table-striped">
        <thead>
            <tr>
                <th>🖥️ image</th>
                <th>🎮 Game</th>
                <th>💰 Price</th>
                <th>📦 Quantity</th>
                <th>💲 Total</th>
                <th>⚙️ Action</th>
            </tr>
        </thead>
        <tbody>
            <%
                double grandTotal = 0;
                for (CartItem item: cart) {
                    String gameImg = item.getImageurl();
                    String gameName = item.getGameName();
                    double price = item.getGamePrice();
                    int quantity = item.getQuantity();
                    double total = item.getQuantity()*item.getGamePrice();
                    int gameId = item.getGameId();
                    grandTotal += total;
            %>
            <tr>
                <td><<img src="<%= gameImg %>" alt="<%= gameName %>"/></td>
                <td><%= gameName %></td>
                <td>₹ <%= price %></td>
                <td>
                    <form action="UpdateCartServlet" method="post">
                        <input type="hidden" name="gameId" value="<%= gameId %>">
                        <input type="number" name="quantity" value="<%= quantity %>" min="1" class="form-control">
                        <button type="submit" class="btn btn-sm btn-warning btn-action">🔄 Update</button>
                    </form>
                </td>
                <td>₹ <%= total %></td   >
                <td>
                    <a href="RemoveFromCartServlet?gameId=<%= gameId %>" class="btn btn-sm btn-danger btn-action">❌ Remove</a>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>

    <h3 class="text-right text-warning">Grand Total: ₹ <%= grandTotal %></h3>

    <div class="d-flex justify-content-between">
        <a href="GameStoreServlet" class="btn btn-secondary">🔙 Continue Shopping</a>
        <a href="CheckoutServlet" class="btn btn-success">✅ Checkout</a>
    </div>
</div>

</body>
</html>
