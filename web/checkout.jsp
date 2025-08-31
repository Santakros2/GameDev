<%@page import="com.game.dao.OrderDao"%>
<%@page import="com.game.model.User"%>
<%@page import="com.game.model.CartItem"%>
<%@page import="com.game.model.Game"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map, javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout</title>
    <script src="https://checkout.razorpay.com/v1/checkout.js"></script> 
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f9fa;
            padding: 20px;
        }
        .container {
            width: 80%;
            margin: auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
            display: flex;
            justify-content: space-between;
        }
        .left, .right {
            width: 48%;
        }
        h2 {
            text-align: center;
        }
        label {
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }
        input, textarea {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        .btn {
            width: 100%;
            padding: 10px;
            background: #28a745;
            border: none;
            color: white;
            font-size: 16px;
            cursor: pointer;
            border-radius: 5px;
            margin-top: 7px;
        }
        .btn:hover {
            background: #218838;
        }
    </style>
</head>
<body>

<%
    HttpSession sessionObj = request.getSession();
    ArrayList<CartItem> order= (ArrayList<CartItem>)sessionObj.getAttribute("order");
    double totalPrice = 0;
%>

    <div class="container">
        <!-- Left Section: User Information -->
        <div class="left">
            <h2>User Information</h2>
            <form action="checkout.jsp" method="post" id="checkoutForm">
                <label>Full Name</label>
                <input type="text" name="fullname" required>

                <label>Email</label>
                <input type="email" name="email" required>

                <label>Phone Number</label>
                <input type="tel" name="phone" required>

                <label>Address</label>
                <textarea name="address" rows="3" required></textarea>

                <label>City</label>
                <input type="text" name="city" required>

                <label>State</label>
                <input type="text" name="state" required>

                <label>Zip Code</label>
                <input type="text" name="zipcode" required>

                <button type="submit" class="btn">Place Order</button>
            </form>
        </div>

        <!-- Right Section: Product Details -->
        <div class="right">
            <h2>Order Summary</h2>
            <table>
                <tr>
                    <th>Product Name</th>
                    <th>Quantity</th>
                    <th>Price</th>
                </tr>
                <%
                    if (order != null ) {
                        for (CartItem item : order) {
                            String productName = item.getGameName();
                            int quantity = item.getQuantity();
                            double price = item.getTotal();
                            totalPrice += price;
                %>
                            <tr>
                                <td id="name-"<%=item.getId()%>><%= productName %></td>
                                <td id="quantity-"<%=item.getId()%>><%= quantity %></td>
                                <td id="price-"<%=item.getId()%>>₹ <%= price %></td>
                            </tr>
                <%
                        }
                    } else {
                %>
                    <tr><td colspan="3">No items in cart</td></tr>
                <%
                    }
                %>
            </table>

                <h3  >Total Price: ₹ <span id="total"><%= totalPrice %></span></h3>
        </div>
    </div>
        <script>
            document.getElementById('checkoutForm').addEventListener('submit', function(event) {
               event.preventDefault();
//               const placeOrder = () =>{
               const name = document.getElementsByName("fullname")[0].value;
               const email = document.getElementsByName("email")[0].value;
               const phone = document.getElementsByName("phone")[0].value;
               const total = document.getElementById("total").innerText;
               
               console.log("Your name: "+name+"\nemail: "+email+"\ntotal: "+total);
               
               
            let xhr = new XMLHttpRequest();
            xhr.open("POST", "CreateOrderServlet", true);
            xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
            
            xhr.onload = function() {
                if (xhr.status === 200) {
                    // If the request was successful, process the response
                    const res = JSON.parse(xhr.responseText);
                    const order = JSON.parse(res.order);
                    console.log("Response from server: "+ JSON.stringify(order));
                   var options = {
                        "key": "rzp_test_WvCItjOOd0lblh", // Enter the Key ID generated from the Dashboard
                        "amount": order.amount, // Amount is in currency subunits. Default currency is INR. Hence, 50000 refers to 50000 paise
                        "currency": "INR",
                        "name": "Kora", //your business name
                        "description": "Test Transaction",
                        "image": "https://cdn.vectorstock.com/i/500p/14/64/monkey-ape-coder-logo-mascot-programmer-vector-28641464.jpg",
                        "order_id": res.id, //This is a sample Order ID. Pass the `id` obtained in the response of Step 1
                        "callback_url": "https://eneqd3r9zrjok.x.pipedream.net/",
                        "handler": function (response){
                            console.log("payment_id = "+response.razorpay_payment_id);
                            console.log("order_id" + order.id);
                            // Send payment details to the server using AJAX
                            let xhr = new XMLHttpRequest();
                            xhr.open("POST", "UpdatePaymentServlet", true);
                            xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                            // Send Payment ID & Order ID
                            xhr.send("paymentId=" + response.razorpay_payment_id + "&orderId=" + order.id);

                            xhr.onload = function () {
                                if (xhr.status === 200) {
                                    Swal.fire({
                                        title: "Payment Successful!",
                                        text: "Your payment has been updated successfully.",
                                        icon: "success",
                                        confirmButtonText: "OK"
                                    }).then((result) => {
                                        if (result.isConfirmed) {
                                            window.location.href = "MyOrdersServlet"; // Redirect to order details page
                                        }
                                    });
                                    
                                } else {
                                    Swal.fire({
                                        title: "Error!",
                                        text: "Error updating payment. Please try again.",
                                        icon: "error",
                                        confirmButtonText: "OK"
                                    });
                                }
                            };
//                           
                            
                        },
                        "prefill": { //We recommend using the prefill parameter to auto-fill customer's contact information especially their phone number
                            "name": name, //your customer's name
                            "email": email,
                            "contact": phone //Provide the customer's phone number for better conversion rates 
                        },
                        "notes": {
                            "address": "GameZone by Shrutik"
                        },
                        "theme": {
                            "color": "#3399cc"
                        }
                    };
                    var rzp1 = new Razorpay(options);
                    rzp1.open();
                    rzp1.on('payment.failed', function (response){
                        alert(response.error.code);
                        alert(response.error.description);
                        alert(response.error.source);
                        alert(response.error.step);
                        alert(response.error.reason);
                        alert(response.error.metadata.order_id);
                        alert(response.error.metadata.payment_id);
                    });
                
                
                } else {
                    console.error("Request failed with status:", xhr.status);
                    alert("Something went wrong !!! Please try again later.");
                    
                }
            
            };
            xhr.send("name="+name+"&email="+email+"&phone="+phone+"&total="+total);
            });
               
                        
        </script>
</body>
</html>