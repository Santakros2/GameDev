
<%@page import="com.game.dao.UserDao"%>
<%@page import="com.game.model.Review"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.game.model.Game"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Game Detail - GameZone</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
    <style>
        body {
            background-color: #121212;
            color: #ffffff;
            font-family: 'Arial', sans-serif;
        }
        .rating-stars {
            display: flex;
            gap: 5px;
            font-size: 2rem;
            cursor: pointer;
        }
        .star {
            color: gray;
            transition: color 0.3s;
        }
        .star:hover,
        .star.active {
            color: gold;
        }
    
        
    </style>
</head>
<body>

    <!-- Navbar Section -->
<!--    <nav class="bg-gray-900 p-4 text-white">
        <div class="container mx-auto flex justify-between items-center">
            <h1 class="text-xl font-bold">GameZone</h1>
            <div class="space-x-4">
                <a href="#" class="hover:text-gray-400">Home</a>
                <a href="#" class="hover:text-gray-400">Categories</a>
                <a href="#" class="hover:text-gray-400">Cart</a>
            </div>
        </div>
    </nav>-->
    <%@ include file="navbar.jsp" %>
    
    <%
        Game game = (Game) request.getAttribute("game");
        ArrayList<Review> reviews = (ArrayList<Review>) request.getAttribute("reviews");
    %>

    <!-- Game Detail Section -->
    <div class="container mx-auto p-8">
        <div class="flex justify-between items-start space-x-12" id ="gameId" >
            <!-- Left Section: Game Info -->
            <div class="w-2/5">
                <img src="<%=game.getImageUrl()%>" alt="Game Image" class="rounded-lg shadow-lg w-full h-auto" data-aos="fade-right" data-aos-duration="1000">
            </div>

            <!-- Right Section: Game Details -->
            <div class="w-3/5" id="gameDetails" data-game-id="<%=game.getId()%>">
                <h2 class="text-4xl font-bold text-white" data-aos="fade-up" data-aos-duration="1000"><%=game.getName()%></h2>
                <p class="text-xl text-gray-400 mt-2" data-aos="fade-up" data-aos-duration="1200">About Game</p>
                <p data-aos="fade-up" data-aos-duration="1200"><%=game.getDescription()%></p>
                
                <h3 class="text-2xl mt-5 font-bold text-white" data-aos="fade-up" data-aos-duration="1200">Price: <%=game.getPrice()%></h3>
                <!-- Popularity Rating -->
                <div class="flex items-center mt-4" data-aos="fade-up" data-aos-duration="1400">
                    <span class="text-yellow-400 text-lg font-semibold">★★★★★</span>
                    <span class="ml-2 text-white">150 Reviews</span>
                </div>

                <!-- Reviews Section -->
                <div class="mt-6" data-aos="fade-up" data-aos-duration="1600">
                    <h3 class="text-2xl font-semibold text-white">Reviews</h3>
                    <div class="space-y-4 mt-4">
                        <% for(Review review: reviews){%>
                        <div class="bg-gray-800 p-4 rounded-lg shadow-lg">
                            <p class="text-white text-sm" ><%=review.getReviewText()%></p>
                            <%
                                UserDao udao= new UserDao(); 
                                String userName = udao.getUserName(review.getUserId());
                            %>
                            <p class="text-yellow-400 text-sm mt-2">- <%=userName%></p>
                        </div>
                        <%}%>
                       
                    </div>
                </div>

                <!-- User Review Input -->
                <div class="mt-8" data-aos="fade-up" data-aos-duration="1800">
                    <h3 class="text-2xl font-semibold text-white mb-4">Leave a Review</h3>
                    <textarea id="userReview" class="w-full p-4 text-white bg-gray-800 rounded-lg" rows="4" placeholder="Write your review..."></textarea>
                    <button id="addReviewBtn" class="mt-4 bg-blue-500 text-white px-6 py-2 rounded-lg hover:bg-blue-600 transition">Add Review</button>
                </div>
                
                <div class="mt-6" data-aos="fade-up" data-aos-duration="1600">
                    <h3 class="text-2xl font-semibold text-white mb-3">Rate This Game</h3>
                    <div class="rating-stars">
                        <span class="star" data-value="1">★</span>
                        <span class="star" data-value="2">★</span>
                        <span class="star" data-value="3">★</span>
                        <span class="star" data-value="4">★</span>
                        <span class="star" data-value="5">★</span>
                    </div>
                    <p id="ratingDisplay" class="text-white mt-2">Selected Rating: 0</p>
                </div>

                <!-- Add to Cart Button -->
                <div class="mt-6">
                    <button class="w-full bg-red-500 text-white px-6 py-3 rounded-lg hover:bg-red-600 transition">Add to Cart</button>
                </div>
            </div>
        </div>
    </div>

    <!-- Footer Section -->
    <%@include file="footer.jsp" %>

    <script>
        AOS.init();  // Initialize AOS (Animate On Scroll)
    // Handle Star Rating Selection
           const stars = document.querySelectorAll(".star");
           let selectedRating = 0;

           stars.forEach(star => {
               star.addEventListener("mouseover", function() {
                   resetStars();
                   highlightStars(this.getAttribute("data-value"));
               });

               star.addEventListener("click", function() {
                   selectedRating = this.getAttribute("data-value");
                   document.getElementById("ratingDisplay").innerText = "Selected Rating: " + selectedRating;
               });

               star.addEventListener("mouseleave", function() {
                   resetStars();
                   if (selectedRating > 0) {
                       highlightStars(selectedRating);
                   }
               });
           });

           function highlightStars(count) {
               for (let i = 0; i < count; i++) {
                   stars[i].classList.add("active");
               }
           }

           function resetStars() {
               stars.forEach(star => star.classList.remove("active"));
           }

        // Add Review Button Logic
        document.getElementById("addReviewBtn").addEventListener("click", function() {
            const reviewText = document.getElementById("userReview").value;
//            const rating = document.getElementById("")
//            if (reviewText.trim() !== "") {
//                const newReview = document.createElement("div");
//                newReview.classList.add("bg-gray-800", "p-4", "rounded-lg", "shadow-lg");
//                newReview.innerHTML = `<p class="text-white text-sm">"${reviewText}"</p><p class="text-yellow-400 text-sm mt-2">- Current User</p>`;
//                document.querySelector(".space-y-4").appendChild(newReview);
//                document.getElementById("userReview").value = "";  // Clear the review input
//            } else {
//                alert("Please write a review before submitting.");
//            }
            
            const gameId = document.getElementById("gameDetails").getAttribute("data-game-id");
            const rating = selectedRating;
            const review = document.getElementById("userReview").value;
            
            console.log("gameId" + gameId+ "\n rating :"+ rating+"\nreview :" +review );
            fetch("RatingServlet", {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
               body: "gameId=" + gameId + "&rating=" + rating + "&review=" + review
            })
            .then(response => response.text())
            .then(data => {
                Swal.fire({
                    title: "Success!",
                    text: "Rating Submitted Successfully!",
                    icon: "success",
                    confirmButtonText: "OK"
                }).then((result) => {
                    if (result.isConfirmed) {
                        location.reload(); // Reload the page after clicking OK
                    }
                });
            })
            .catch(error => {Swal.fire({
                    title: "Error!",
                    text: "Failed to submit rating!",
                    icon: "error",
                    confirmButtonText: "OK"
                });
                console.error("Error:", error);
        });
    });
        
//        document.getElementById("submitRating").addEventListener("click", function() {
//            const gameId = document.getElementById("gameId").value;
//            const rating = document.getElementById("rating").value;
//            const review = document.getElementById("review").value;
//
//            fetch("RatingServlet", {
//                method: "POST",
//                headers: {
//                    "Content-Type": "application/x-www-form-urlencoded"
//                },
//                body: `gameId=${gameId}&rating=${rating}&review=${review}`
//            })
//            .then(response => response.text())
//            .then(data => {
//                alert("Rating Submitted Successfully!");
//            })
//            .catch(error => console.error("Error:", error));
//        });
    </script>

</body>
</html>