<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Oops! Something Went Wrong</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #1e1e1e;
            color: #fff;
            font-family: Arial, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .error-box {
            background: #2c2c2c;
            padding: 40px;
            border-radius: 12px;
            text-align: center;
            box-shadow: 0 0 15px rgba(255, 0, 0, 0.2);
        }
        .error-box h1 {
            font-size: 3rem;
            color: #ff4c4c;
        }
        .error-box p {
            font-size: 1.2rem;
        }
        .btn-home {
            margin-top: 20px;
            background-color: #ff4c4c;
            color: white;
            border: none;
        }
        .btn-home:hover {
            background-color: #e84118;
        }
    </style>
</head>
<body>
    <div class="error-box">
        <h1> Oops!</h1>
        <p>Something went wrong. We're working on it!</p>
        <% if (exception != null) { %>
            <p><small>Error: <%= exception.getMessage() %></small></p>
        <% } %>
        <a href="login.jsp" class="btn btn-home">Go to Home</a>
    </div>
</body>
</html>
