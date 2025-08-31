    <%@page import="com.game.model.Category"%>
    <%@page import="com.game.dao.CategoryDao"%>
    <%@page import="com.game.model.User"%>
    <%@page import="java.util.List"%>
    <%@page import="com.game.model.Game"%>
    <%@page import="com.game.dao.GameDao"%>
    <%@page import="java.util.ArrayList"%>
    <%@ page import="javax.servlet.http.HttpSession" %>
    <% response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); %>
    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>GameZone - Buy & Play Digital Games</title>
        <script src="https://cdn.tailwindcss.com"></script>
        <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
        <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
            body {
                background-color: #121212;
                color: #ffffff;
                font-family: 'Arial', sans-serif;
                margin: 0;
                padding: 0;
                overflow-x: hidden;
            }
            .container-fluid {
                padding: 0;
            }
            .main-content {
                display: flex;
                height: 100vh;
                width: 100vw;
            }
            .sidebar {
                width: 20%; /* 1:4 ratio */
                background: #1e1e1e;
                padding: 20px;
                border-right: 2px solid #333;
                height: 100vh;
                overflow-y: auto;
            }
            .sidebar select, .sidebar input {
                background: #2c2c2c;
                color: #ffffff;
                border: none;
                width: 100%;
                margin-bottom: 10px;
                padding: 8px;
                border-radius: 5px;
            }
            .content-area {
                width: 80%; /* 1:4 ratio */
                flex-grow: 1;
                padding: 20px;
            }
            .game-card {
                transition: transform 0.3s ease-in-out, box-shadow 0.3s ease-in-out;
                border-radius: 15px;
                overflow: hidden;
                background: #1e1e1e;
                 width: -webkit-fill-available;
                border: none;
                height: 100%;
            }
            .game-card:hover {
                transform: scale(1.05);
                box-shadow: 0 8px 16px rgba(255, 255, 255, 0.2);
                width: -webkit-fill-available;
            }
            .card-img-top {
                height: 220px;
                object-fit: cover;
                border-top-left-radius: 15px;
                border-top-right-radius: 15px;
            }
            .card-body {
                padding: 20px;
                text-align: center;
            }
            .price {
                font-size: 1.25rem;
                font-weight: 500;
                color: #ff4757;
                text-align: center;
            }
            .card-title {
                font-size: 1rem; /* Adjust the text size for readability */
                color: #f8f9fa; /* Light color for contrast against the dark background */
                line-height: 1.5; /* Add line height for better readability */
                text-align: center; /* Center-align the text for a balanced look */
                margin-bottom: 10px; /* Add space between text and other elements */
                opacity: 0.8; /* Slight opacity to make the text less harsh */
                font-size: 1.3rem; 
                text-transform: uppercase;
                text-shadow: 2px 2px 5px rgba(0, 0, 0, 0.6);
            }
            .btn-primary {
                background-color: #ff4757;
                border: none;
                padding: 10px 20px;
                font-size: 0.8rem;
                border-radius: 8px;

                transition: background-color 0.3s ease-in-out, transform 0.2s;
            }
            .btn-primary:hover {
                background-color: #e84118;
                transform: scale(1.05);

            }
            .row {
                display: flex;
                flex-wrap: wrap;
                justify-content: space-between;
            }
            .col-md-3 {
                display: flex;
            }
        </style>
    </head>
    <body>

        <%@include file="navbar.jsp" %>
         <%
             CategoryDao dao = new CategoryDao();
             List<Category> category = null;
             User user = (User)session.getAttribute("activeUser");
             try {
                category = dao.getAllCategories();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
          %>
            <div class="container-fluid">
            <div class="main-content">
                <div class="sidebar">
                    <h4>Filters</h4>
                    <form action="GameStoreServlet" method="GET">
                        <label class="form-label">Genre:</label>
                        <select class="form-select" name="category">
                            <option value="">All</option>
                            <% for (Category cat : category) { %>
                                <option value="<%= cat.getId() %>"><%= cat.getName() %></option>
                            <% } %>
                        </select>

                        <label class="form-label">Sort by:</label>
                        <select class="form-select" name="sort">
                            <option valuew="nun">Not Applied</option>
                            <option value="price_asc">Price: Low to High</option>
                            <option value="price_desc">Price: High to Low</option>
                        </select>

                        <button type="submit" class="btn btn-primary">Apply</button>
                    </form>

                </div>
                <div class="content-area">
                    <h1 class="text-center mb-4 fs-3 fw-bold">Game Store</h1>
                    <div class="row w-100 d-flex justify-content-start">
                        <%
    //                        GameDao gameDao = new GameDao();
    //                        List<Game> games = new ArrayList<Game>(gameDao.getAllGames());   

                             ArrayList<Game> games = (ArrayList<Game> )request.getAttribute("games");


                            if(games != null){

                            for(Game o: games){
                        %>
                        <!-- Game Cards -->

                        <div class="col-md-3 mb-4">
                            <div class="card game-card" id="img" >
                                <img src="<%=o.getImageUrl()%>" class="card-img-top" alt="Game 1" data-id="<%=o.getId()%>">
                            <div class="card-body p-2">
                            <h5 class="card-title fw-bold text-white text-dark pt-2 p-3 rounded" ><%= o.getName() %></h5>
                            </div>
                        <div class="card-body p-3 pt-0">
                            <p class="card-text text-white">Exciting action-packed adventure.</p>
                        <div class="d-flex justify-content-between align-items-center">
                            <!-- Add to Cart Button on Left -->
                            <div>
                            <button class="game-btn btn btn-light" id="cart-btn-<%=o.getId()%>" data-game-id="<%=o.getId()%>">&#128722;</button>
                           <%if(user.getRole())%> <button class="delete-btn btn btn-dark m-1" id="delete-btn%>" data-game-id="<%=o.getId()%>">&#128465;</button>
                            </div>
                        <!-- Price on Right -->
                        <p class="price mb-0">RS. <%=o.getPrice()%></p>
                </div>
            </div>
        </div>
    </div>

                        <%}
                        }else{
                        %><div>
                            <h1>No Games loaded...</h1>
                        </div>
                            <%}%>
                    </div>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <script>
            AOS.init();


           document.addEventListener("DOMContentLoaded", function () {
        let clickCounts = {}; // Object to store button click counts

        document.querySelectorAll(".game-btn").forEach(button => {
            let gameId = button.getAttribute("data-game-id");
    //        console.log(gameId);
            clickCounts[gameId] = 0; // Initialize count for each button

            button.addEventListener("click", function () {
                clickCounts[gameId]++; // Increase count
    //            console.log(clickCounts);
                // Update count display
                console.log(`Click count for gameId ${gameId}: ${clickCounts[gameId]}`);
                    this.innerText = 
                        clickCounts[gameId];

                // Send AJAX request to the servlet
                
                let xhr = new XMLHttpRequest();
                xhr.open("POST", "AddToCartServlet", true);
                xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");
                
                 xhr.onreadystatechange = function () {
                if (xhr.readyState == 4 && xhr.status == 200) {
                    console.log(`Game ID: ${gameId} - Count: 1`);
                    }
                };
                xhr.send("gameId="+gameId+"&count="+clickCounts[gameId]);
                });
            });
        });

    //    console.log(document.querySelectorAll('.card-img-top'));
    //        document.querySelectorAll('.card-img-top').forEach(function(card) {
    //            console.log("Card:", card, "Game ID:", card.getAttribute('data-id'));
    //        });



               document.addEventListener("click", function(event) {
                    if (event.target.classList.contains('card-img-top')) {
                        const gameId = event.target.getAttribute('data-id');
                        console.log("Clicked Game ID:", gameId);
                        if (gameId) {
                            window.location.href = "GameDetailServlet?gameId="+gameId;
                        } else {
                            console.log("Game ID not found!");
                        }
                    }
                });


            document.querySelectorAll(".delete-btn").forEach(button => {
                button.addEventListener("click", function() {
                    let gameId = this.getAttribute("data-game-id"); // Get the custom attribute value
    //                alert("You selected: " + gameId);
                    let xhr = new XMLHttpRequest();
                        xhr.open("POST", "RemoveGameServlet", true);
                        xhr.setRequestHeader("Content-Type", "application/x-www-form-urlencoded");

                        xhr.onreadystatechange = function() {
                            if (xhr.readyState == 4 && xhr.status == 200) {
                                console.log("Game removed successfully!");
                                location.reload(); // Refresh the page to reflect changes
                            }
                        };

                        xhr.send("game_id=" + gameId);
                });
            });
        </script>

    </body>
    </html>