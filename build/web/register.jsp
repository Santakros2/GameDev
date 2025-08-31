<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GameZone Store</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
</head>
<body class="bg-gray-900 text-white">
    
    <!-- Navbar -->
    <%@include file="navbar.jsp" %>
    
    
    <!-- Registration Section -->
    <section class="flex justify-center items-center h-screen transform -translate-y-10">
        <div class="bg-gray-800 p-8 rounded-lg shadow-lg w-96">
            <h2 class="text-2xl font-bold text-yellow-400 text-center mb-4">Register for GameZone</h2>
            <form id ="registrationform" action="RegisterServlet" method="post">
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2" >Username</label>
                    <input type="text" id="username" name="username"required class="w-full p-2 rounded bg-gray-700 text-white" placeholder="Choose a username">
                </div>
                 <div class="mb-4">
                    <label class="block text-white font-bold mb-2" >Name</label>
                    <input type="text" id="name" name="name" required class="w-full p-2 rounded bg-gray-700 text-white" placeholder="Enter Your Name"> 
                </div>
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2">Email</label>
                    <input type="email" id="email" name="email" required class="w-full p-2 rounded bg-gray-700 text-white" placeholder="Enter your email">
                </div>
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2">Password</label>
                    <input type="password" id="password"  name="password" required class="w-full p-2 rounded bg-gray-700 text-white" placeholder="Create a password">
                </div>
                <button type="submit" class="w-full bg-yellow-400 text-gray-900 font-bold p-2 rounded">Register</button>
            </form>
            <p class="text-center text-gray-400 mt-4">Already have an account? <a href="login.jsp" class="text-yellow-400">Login</a></p>
        </div>
    </section>
    
    <script> AOS.init(); </script>
   
    
   
</body>
</html>
