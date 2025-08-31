<%-- 
    Document   : trendingGame.jsp
    Created on : Mar 29, 2025, 9:02:51 AM
    Author     : ACER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
         <!-- Trending Games -->
    <section class="py-12 text-center">
        <h2 class="text-3xl font-bold" data-aos="fade-up">? Trending Games</h2>
        <div class="grid grid-cols-1 md:grid-cols-3 gap-6 px-6 mt-6">
            <div class="bg-gray-800 p-6 rounded-lg" data-aos="zoom-in">
                <img src="images/trending1.jpg" class="w-full rounded">
                <h3 class="text-xl font-bold mt-2">CyberWar 2077</h3>
                <p class="text-yellow-400">$49.99</p>
                <a href="store.jsp?game=cyberwar2077" class="mt-2 inline-block bg-yellow-400 text-gray-900 px-4 py-2 rounded font-bold">Buy Now</a>
            </div>
            <div class="bg-gray-800 p-6 rounded-lg" data-aos="zoom-in">
                <img src="images/trending2.jpg" class="w-full rounded">
                <h3 class="text-xl font-bold mt-2">Fantasy Quest</h3>
                <p class="text-yellow-400">$39.99</p>
                <a href="store.jsp?game=fantasyquest" class="mt-2 inline-block bg-yellow-400 text-gray-900 px-4 py-2 rounded font-bold">Buy Now</a>
            </div>
            <div class="bg-gray-800 p-6 rounded-lg" data-aos="zoom-in">
                <img src="images/trending3.jpg" class="w-full rounded">
                <h3 class="text-xl font-bold mt-2">Speed Racer X</h3>
                <p class="text-yellow-400">$29.99</p>
                <a href="store.jsp?game=speedracerx" class="mt-2 inline-block bg-yellow-400 text-gray-900 px-4 py-2 rounded font-bold">Buy Now</a>
            </div>
        </div>
    </section>
    </body>
</html>
