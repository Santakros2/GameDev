<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <style>
        /* Global Styles */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Arial', sans-serif;
        }
        body {
            display: flex;
            min-height: 100vh;
            background: #f5f5f5;
        }

        /* Sidebar */
        .sidebar {
            width: 250px;
            background: #2C3E50;
            color: white;
            padding: 20px;
            position: fixed;
            height: 100%;
            transition: width 0.3s;
        }
        .sidebar h2 {
            text-align: center;
            margin-bottom: 30px;
        }
        .sidebar ul {
            list-style: none;
            padding: 0;
        }
        .sidebar ul li {
            padding: 15px;
            border-bottom: 1px solid rgba(255, 255, 255, 0.2);
        }
        .sidebar ul li a {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
        }
        .sidebar ul li:hover {
            background: #34495E;
            cursor: pointer;
        }

        /* Main Content */
        .main-content {
            margin-left: 250px;
            padding: 20px;
            flex: 1;
            transition: margin-left 0.3s;
            width: calc(100% - 250px);
        }
        .top-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            background: #2980B9;
            color: white;
            padding: 15px;
            border-radius: 8px;
        }
        .top-bar h3 {
            margin: 0;
        }

        /* Cards */
        .card-container {
            display: flex;
            gap: 20px;
            margin-top: 20px;
            flex-wrap: wrap;
        }
        .card {
            background: white;
            padding: 20px;
            border-radius: 12px;
            box-shadow: 0px 4px 8px rgba(0, 0, 0, 0.1);
            flex: 1;
            min-width: 250px;
            text-align: center;
            transition: transform 0.3s ease-in-out;
        }
        .card:hover {
            transform: translateY(-5px);
        }
        .card h3 {
            margin-bottom: 10px;
            font-size: 20px;
        }
        .card p {
            font-size: 22px;
            font-weight: bold;
            color: #2980B9;
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            .sidebar {
                width: 80px;
            }
            .sidebar h2 {
                display: none;
            }
            .sidebar ul li a {
                justify-content: center;
            }
            .main-content {
                margin-left: 80px;
                width: calc(100% - 80px);
            }
        }
    </style>
</head>
<body>

    <!-- Sidebar -->
    <div class="sidebar">
        <h2>My Dashboard</h2>
        <ul>
            <li><a href="#">🏠 Home</a></li>
            <li><a href="#">📊 Analytics</a></li>
            <li><a href="#">📂 Files</a></li>
            <li><a href="#">⚙️ Settings</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <div class="top-bar">
            <h3>Welcome to Your Dashboard!</h3>
        </div>

        <div class="card-container">
            <div class="card">
                <h3>📈 Total Sales</h3>
                <p>$50,000</p>
            </div>
            <div class="card">
                <h3>👥 Active Users</h3>
                <p>1,250</p>
            </div>
            <div class="card">
                <h3>📅 Tasks Completed</h3>
                <p>230</p>
            </div>
            <div class="card">
                <h3>🚀 Performance Score</h3>
                <p>92%</p>
            </div>
        </div>
    </div>

</body>
</html>
