

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--<%@page contentType="text/html" pageEncoding="UTF-8"%>--%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0" >
        <script src="https://cdn.tailwindcss.com"></script>
        <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
        <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
    </head>
    <body>
          <nav class="flex justify-between items-center p-6 bg-gray-800 shadow-lg">
        <div>
        <a href="homepage.jsp" class="m-5 text-2xl font-bold text-yellow-400">GameZone</a>
        
            <c:if test = "${sessionScope.activeUser.role}">
        <a href="addnewgame.jsp" class="text-start text-xl text-white hover:text-yellow-300">Add Game</a>
       </c:if >
       <c:if test = "${!sessionScope.activeUser.role}">
           <a href="MyOrdersServlet" class="text-white hover:text-yellow-300">My Orders</a>
       </c:if>
        </div>
        <ul class="flex space-x-6">
            <li><a href="GameStoreServlet" class="text-white hover:text-yellow-300">Store</a></li>
            <li><a href="CategoryServlet" class="text-white hover:text-yellow-300">Categories</a></li>
            <c:choose>
            <c:when test = "${ empty sessionScope.activeUser}">
            <li><a href="login.jsp" class="text-white hover:text-yellow-300">Login</a></li>
            <li><a href="register.jsp" class="bg-yellow-400 px-4 py-2 rounded text-gray-900 font-bold">Sign Up</a></li>
            </c:when>
            <c:otherwise>
            <li><a href="cartshop.jsp" class="text-white hover:text-yellow-300">Cart</a></li>
            <li><a href="<%= request.getContextPath() %>/LogoutServlet" class="text-white hover:text-yellow-300">Logout</a></li>
            </c:otherwise>
            </c:choose>
        </ul>
    </nav>
    <script>
        AOS.init();
    </script>
    </body>
</html>
