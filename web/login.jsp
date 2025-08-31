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
    
    <!-- Login Section -->
    <section class="flex justify-center items-center h-screen">
        <div class="bg-gray-800 p-8 rounded-lg shadow-lg w-96">
            <h2 class="text-2xl font-bold text-yellow-400 text-center mb-4">Login to GameZone</h2>
            <form action="LoginServlet" method="post">
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2">Email</label>
                    <input type="email" name="email" class="w-full p-2 rounded bg-gray-700 text-white" required placeholder="Enter your email">
                </div>
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2">Password</label>
                    <input type="password" name="password" class="w-full p-2 rounded bg-gray-700 text-white" required placeholder="Enter your password">
                </div>
                <button type="submit" class="w-full bg-yellow-400 text-gray-900 font-bold p-2 rounded">Login</button>
            </form>
            <p class="text-center text-gray-400 mt-4">Don't have an account? <a href="register.jsp" class="text-yellow-400">Sign Up</a></p>
        </div>
    </section>
    
    <script>
        AOS.init();
    </script>
</body>
</html>
