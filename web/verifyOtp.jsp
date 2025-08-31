

<%
    String message = (String) session.getAttribute("message");
    if (message == null) message = "";
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Verify OTP - GameZone</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>
    <link rel="stylesheet" href="https://unpkg.com/aos@2.3.1/dist/aos.css">
</head>
<body class="bg-gray-900 text-white">
    
    <!-- Navbar -->
   <%@include file="navbar.jsp" %>
    
    <!-- OTP Verification Section -->
    <section class="flex justify-center items-center h-screen">
        <div class="bg-gray-800 p-8 rounded-lg shadow-lg w-96">
            <h2 class="text-2xl font-bold text-yellow-400 text-center mb-4">Verify OTP</h2>
            <% if (!message.isEmpty()) { %>
                <p class="text-red-400 text-center mb-2"><%= message %></p>
                <% session.removeAttribute("message"); %>
            <% } %>
            <form action="VerifyOTPServlet" method="post">
                <div class="mb-4">
                    <label class="block text-white font-bold mb-2">Enter OTP</label>
                    <input type="text" name="otp" class="w-full p-2 rounded bg-gray-700 text-white" placeholder="Enter the OTP received" required>
                </div>
                <button type="submit" class="w-full bg-yellow-400 text-gray-900 font-bold p-2 rounded">Verify OTP</button>
            </form>
            <p class="text-center text-gray-400 mt-4">Didn't receive an OTP? <a href="SendOTPServlet" class="text-yellow-400">Resend</a></p>
        </div>
    </section>
    
    <script>
        AOS.init();
    </script>
</body>
</html>