<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GameZone - Buy & Play Digital Games</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
</head>
<body class="bg-gray-900 text-white">
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


    <%@include file="navbar.jsp" %>
    <%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");
    %>
    
    <!-- Hero Section -->
    <section class="relative w-full h-[650px] bg-cover bg-center flex items-center justify-center text-center img-fluid" id="bkg" style="background-image: url('img/hero.jpg');">
        <div class="bg-black bg-opacity-50 p-8 rounded-lg">
            <c:choose>
                <c:when test ="${sessionScope.activeUser != null}">
                <h1 class="text-4xl font-bold" data-aos="fade-up">Welcome ${sessionScope.activeUser.getName() }</h1>
            <p class="mt-2 text-gray-300" data-aos="fade-up" data-aos-delay="200">Discover the Best Digital Games</p>
            
                </c:when>
                <c:otherwise>
            <h1 class="text-4xl font-bold" data-aos="fade-up">Discover the Best Digital Games</h1>
            <p class="mt-2 text-gray-300" data-aos="fade-up" data-aos-delay="200">Play instantly. No downloads. No waiting.</p>
            </c:otherwise>
        </c:choose>
            <a href="GameStoreServlet" class="mt-4 inline-block bg-yellow-400 text-gray-900 px-6 py-3 rounded text-lg font-bold" data-aos="fade-up" data-aos-delay="400">Explore Now</a>
        </div>
    </section>
    
    <!-- Game Categories -->
    <%@include file= "gameCategory.jsp" %>
    
    <%@include file="trendingGame.jsp" %>
    
    <!-- Footer -->

    <%@include file="footer.jsp" %>
    
    <script>
        AOS.init();
    </script>
</body>
</html>
