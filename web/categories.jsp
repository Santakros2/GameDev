<%@ page import="java.util.concurrent.atomic.AtomicInteger"%>
<%@ page import="com.game.model.Game"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.List"%>
<%@ page import="com.game.model.Category"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Game Zone - Categories</title>

    <!-- Swiper.js CDN -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/swiper@9/swiper-bundle.min.css"/>
    <script src="https://cdn.jsdelivr.net/npm/swiper@9/swiper-bundle.min.js"></script>

    <!-- Tailwind CSS -->
    <script src="https://cdn.tailwindcss.com"></script>

    <style>
        .swiper-button-prev, .swiper-button-next {
            color: white !important;
            font-size: 2rem;
            background-color: rgba(0, 0, 0, 0.5);
            border-radius: 50%;
            padding: 10px;
        }

        .swiper-button-prev:hover, .swiper-button-next:hover {
            background-color: rgba(0, 0, 0, 0.7);
        }

        .swiper-slide img {
            transition: transform 0.3s ease;
        }

        .swiper-slide img:hover {
            transform: scale(1.1);
        }
    </style>
</head>
<body class="bg-gray-900 text-white">

    <%@ include file="navbar.jsp" %>

    <%
        List<Category> category = (List<Category>)request.getAttribute("category");
        ArrayList<ArrayList<Game>> gameCat = (ArrayList<ArrayList<Game>>)request.getAttribute("gameCat");
    %>

    <h1 class="text-3xl font-bold text-center my-6">Browse Games</h1>

    <!-- Game Categories -->
    <div class="container mx-auto px-6">
        
        <%
          if (category != null && gameCat != null) {
              int index = 0;
              for (Category cat : category) {
              
                  if (gameCat.get(index).size() > 0) {
                  System.out.println("Its size is "+gameCat.get(index).size());
                      int catId = cat.getId();
                      String catName = cat.getName();
        %>

        <h2 class="text-2xl font-semibold mb-2 mt-5" id="<%= catId %>"><%= catName %></h2>
        
        <div class="swiper mySwiper">
            
            <div class="swiper-wrapper">
                <% 
                  for (Game game : gameCat.get(index)) {
                %>
                <div class="swiper-slide">
                    <img src="<%= game.getImageUrl() %>" class="rounded-lg  h-40" alt="<%= game.getName() %>" loading="lazy">
                </div>
                    <!-- Navigation Buttons -->
                <div class="swiper-button-next"></div>
                <div class="swiper-button-prev"></div>
                <% } %>
            </div>
             

            
             
        </div>

        <%
              } index++;
        }
}
        %>
    </div>

    <%@ include file="footer.jsp" %>

    <script>
        var swiper = new Swiper(".mySwiper", {
            slidesPerView: 5,
            spaceBetween: 20,
            loop: true,
            navigation: {
                nextEl: ".swiper-button-next",
                prevEl: ".swiper-button-prev",
            },
            breakpoints: {
                640: { slidesPerView: 2, spaceBetween: 10 },
                768: { slidesPerView: 3, spaceBetween: 10 },
                1024: { slidesPerView: 4, spaceBetween: 15 },
                1280: { slidesPerView: 5, spaceBetween: 20 },
            }
        });
    </script>

</body>
</html>
