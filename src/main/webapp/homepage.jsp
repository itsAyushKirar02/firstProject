<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.emergency_alert_system.dto.UserDTO" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home - Emergency Alert System</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial, sans-serif; }

        body {
            background-color: #f5f5f5;
            color: #333;
        }

        /* Navbar */
        .navbar {
            background-color: #007bff;
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 { font-size: 24px; }
        .navbar a {
            color: white;
            text-decoration: none;
            margin-left: 20px;
            font-weight: bold;
        }
        .navbar a:hover { text-decoration: underline; }

        /* Welcome section */
        .welcome {
            text-align: center;
            padding: 60px 20px;
            background-color: #e3f2fd;
        }
        .welcome h2 { font-size: 32px; margin-bottom: 10px; }
        .welcome p { font-size: 18px; color: #555; }

        /* Service Cards Section */
        .services {
            padding: 60px 20px;
            background-color: #fff;
            text-align: center;
        }

        .services h2 {
            font-size: 30px;
            color: #007bff;
            margin-bottom: 40px;
            position: relative;
            display: inline-block;
        }

        .services h2::after {
            content: "";
            position: absolute;
            width: 60%;
            height: 3px;
            background-color: #007bff;
            left: 20%;
            bottom: -10px;
            border-radius: 2px;
        }

        .card-container {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 25px;
            padding: 0 40px;
        }

        .card {
            background-color: #f9f9f9;
            border-radius: 12px;
            padding: 25px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            transition: 0.3s ease;
            text-align: center;
        }

        .card:hover {
            transform: translateY(-8px);
            box-shadow: 0 6px 15px rgba(0,0,0,0.15);
        }

        .card i {
            font-size: 40px;
            color: #007bff;
            margin-bottom: 15px;
        }

        .card h3 {
            font-size: 20px;
            color: #333;
            margin-bottom: 10px;
        }

        .card p {
            color: #555;
            font-size: 15px;
            line-height: 1.6;
        }

        /* Footer */
        footer {
            background-color: #007bff;
            color: white;
            text-align: center;
            padding: 15px 0;
            margin-top: 60px;
        }

    </style>
</head>
<body>

    <!-- Navbar -->
    <div class="navbar">
        <h1>Emergency Medical Alert System</h1>
        <div>
            <a href="homepage.jsp">Home</a>
            <a href="login.jsp">Login</a>
            <a href="signup.jsp">Sign Up</a>
        </div>
    </div>

    <!-- Welcome Section -->
    <div class="welcome">
        <%
            UserDTO userDTO = (UserDTO) session.getAttribute("loginUserDTO");
            if(userDTO != null) {
        %>
            <h2>Welcome, <%= userDTO.getName() %>!</h2>
        <%
            } else {
        %>
            <h2>Welcome to Emergency Medical Alert System</h2>
        <%
            }
        %>
        <p>Get instant medical assistance at your fingertips. Stay safe and alert!</p>
    </div>

    <!-- Services Section -->
    <section class="services">
        <h2>Our Emergency Services</h2>
        <div class="card-container">
            <div class="card">
                <i class="fa-solid fa-truck-medical"></i>
                <h3>Emergency Ambulance</h3>
                <p>Quickly request an ambulance service nearest to your location with just one tap.</p>
            </div>

            <div class="card">
                <i class="fa-solid fa-hospital"></i>
                <h3>Nearby Hospitals</h3>
                <p>Find nearby hospitals instantly during emergencies with accurate directions.</p>
            </div>

            <div class="card">
                <i class="fa-solid fa-user-nurse"></i>
                <h3>Medical Assistance</h3>
                <p>Get immediate medical guidance from professionals before reaching the hospital.</p>
            </div>

            <div class="card">
                <i class="fa-solid fa-file-medical"></i>
                <h3>Health Record Access</h3>
                <p>Securely store and access your medical details and history anytime, anywhere.</p>
            </div>

            <div class="card">
                <i class="fa-solid fa-phone-volume"></i>
                <h3>Emergency Contact Alert</h3>
                <p>Automatically notify your emergency contact when you're in critical condition.</p>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer>
        &copy; 2025 Emergency Alert System | All Rights Reserved
    </footer>

</body>
</html>
