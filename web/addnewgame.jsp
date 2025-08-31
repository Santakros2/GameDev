<%@page import="java.lang.System.Logger.Level"%>
<%@page import="java.lang.System.Logger"%>
<%@page import="com.game.controller.CategoryServlet"%>
<%@page import="java.util.List"%>
<%@page import="com.game.dao.CategoryDao"%>
<%@page import="com.game.model.Category"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.ArrayList"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add New Game - Game Zone</title>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f7fc;
            padding: 20px;
            margin: 0;
        }

        .container {
            width: 70%;
            max-width: 800px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
            margin-top: 30px;
        }

        h2 {
            text-align: center;
            color: #333;
            font-size: 24px;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
            color: #444;
            display: block;
            margin-bottom: 8px;
            font-size: 16px;
        }

        input, select, textarea {
            width: 100%;
            padding: 12px;
            border-radius: 8px;
            border: 1px solid #ccc;
            margin-bottom: 15px;
            font-size: 14px;
            transition: all 0.3s;
        }

        input[type="number"], input[type="date"], input[type="url"] {
            padding-left: 15px;
        }

        input:focus, select:focus, textarea:focus {
            border-color: #007bff;
            outline: none;
        }

        textarea {
            resize: vertical;
            min-height: 100px;
        }

        button {
            padding: 12px 25px;
            background-color: #28a745;
            color: white;
            border: none;
            font-size: 16px;
            border-radius: 8px;
            cursor: pointer;
            width: 100%;
            transition: all 0.3s;
        }

        button:hover {
            background-color: #218838;
        }

        .form-section {
            margin-bottom: 30px;
        }

        .file-upload {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .file-upload label {
            margin-right: 10px;
            font-size: 16px;
        }

        .file-upload input {
            width: 80%;
        }

        @media screen and (max-width: 768px) {
            .container {
                width: 90%;
                padding: 20px;
            }
        }
    </style>
</head>
<body class="bg-gray-800 shadow-lg">
     <%@include file="navbar.jsp" %>
     <%
         CategoryDao dao = new CategoryDao();
         List<Category> category = null;
         try {
            category = dao.getAllCategories();
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }
      %>
    <div class="container">
        <h2>Add a New Game</h2>
        <form action="AddGameServlet" method="POST" enctype="multipart/form-data">
            <div class="form-section">
                <label for="gameName">Game Name</label>
                <input type="text" id="gameName" name="gameName" required placeholder="Enter game name">
            </div>

            <div class="form-section">
                <label for="category">Category</label>
                <select id="category" name="category" required>
                    <%if (category != null){
                    for (Category cat: category) {%>
                    <option value="<%=cat.getId()%>"><%=cat.getName()%></option>
                    <%}}%>
                    
                </select>
            </div>

            <div class="form-section">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="4" required placeholder="Enter game description"></textarea>
            </div>

            <div class="form-section">
                <label for="price">Price (in INR)</label>
                <input type="number" id="price" name="price" min="0" step="0.01" required placeholder="Enter game price">
            </div>

            <div class="form-section">
                <label for="image">Game Image</label>
                <input type="file" id="image" name="image" required accept="image/*" placeholder="Enter game image file (optional)">
            </div>

            

            <button type="submit">Add Game</button>
        </form>
    </div>
    <script>
        // Show success message if it exists
        window.onload = function() {
            <% if (session.getAttribute("successMessage") != null) { %>
                Swal.fire({
                    title: "Success!",
                    text: "<%= session.getAttribute("successMessage") %>",
                    icon: "success",
                    timer: 3000, // Auto close after 3 sec
                    showConfirmButton: false
                });
                <% session.removeAttribute("successMessage"); %>  // Clear message after displaying
            <% } %>

            // Show error message if it exists
            <% if (session.getAttribute("errorMessage") != null) { %>
                Swal.fire({
                    title: "Error!",
                    text: "<%= session.getAttribute("errorMessage") %>",
                    icon: "error",
                    timer: 3000,
                    showConfirmButton: false
                });
                <% session.removeAttribute("errorMessage"); %>  // Clear error after displaying
            <% } %>
        };
    </script>
</body>
</html>