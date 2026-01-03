<%@page import="com.emergency_alert_system.dto.UserDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard</title>
<style>
body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: linear-gradient(135deg, #d4fc79, #96e6a1);
    display: flex;
    justify-content: center;
    align-items: flex-start;
    min-height: 100vh;
    padding: 40px 0;
    margin: 0;
}

.container {
    background-color: #fff;
    padding: 30px 40px;
    border-radius: 15px;
    box-shadow: 0px 6px 20px rgba(0, 0, 0, 0.1);
    width: 420px;
    text-align: center;
}

h3 {
    color: #2e7d32;
    font-size: 24px;
    margin-bottom: 10px;
}

h4 {
    color: #333;
    margin-bottom: 25px;
    border-bottom: 2px solid #4CAF50;
    display: inline-block;
    padding-bottom: 5px;
}

form {
    display: flex;
    flex-direction: column;
    gap: 12px;
    text-align: left;
}

input[type="number"],
input[type="text"],
select,
input[type="file"] {
    padding: 10px;
    border-radius: 8px;
    border: 1px solid #ccc;
    font-size: 14px;
    transition: border-color 0.3s ease;
}

input:focus,
select:focus {
    border-color: #4CAF50;
    outline: none;
}

label {
    font-weight: bold;
    color: #444;
    margin-top: 5px;
}

button {
    background-color: #4CAF50;
    color: white;
    border: none;
    padding: 12px;
    border-radius: 8px;
    cursor: pointer;
    font-size: 15px;
    transition: background-color 0.3s;
    margin-top: 10px;
}

button:hover {
    background-color: #43a047;
}

.footer {
    margin-top: 20px;
    font-size: 13px;
    color: #555;
}
</style>
</head>
<body>

<div class="container">
<%
    if(request.getAttribute("loginUserDTO") != null){
        UserDTO userDTO = (UserDTO)request.getAttribute("loginUserDTO");
%>
    <h3>Welcome, <%=userDTO.getName()%> 👋</h3>
<%
    }
%>

<%
UserDTO user = (UserDTO) session.getAttribute("loginUserDTO");
if (user == null) {
    response.sendRedirect("login.jsp");
} else {
    com.emergency_alert_system.service.UserMedicalService medicalService = 
        new com.emergency_alert_system.service.UserMedicalService(
            new com.emergency_alert_system.dao.UserMedicalDAO(
                new com.emergency_alert_system.util.DBUtils()
            )
        );
    com.emergency_alert_system.dto.UserDTO med = medicalService.getMedicalInfoById(user.getUserId());
    if (med != null) {
        response.sendRedirect("userMedicalDetails.jsp");
    }
}
%>


    <h4>Enter Your Medical Details</h4>

    <form action="UserMedicalServlet" method="post" enctype="multipart/form-data" >
        <input type="hidden" name="task" value="medical">
        <input type="hidden" name="userId" value="${loginUserDTO.id}">

        <label>Height (cm)</label>
        <input type="number" name="height" placeholder="Enter height in cm" required>

        <label>Weight (kg)</label>
        <input type="number" name="weight" placeholder="Enter weight in kg" required>

        <label>Age</label>
        <input type="number" name="age" placeholder="Enter your age" required min="1" max="120">

        <label>Blood Group</label>
        <select name="bloodGroup" required>
            <option value="">--Select--</option>
            <option value="A+">A+</option>
            <option value="A-">A-</option>
            <option value="B+">B+</option>
            <option value="B-">B-</option>
            <option value="O+">O+</option>
            <option value="O-">O-</option>
            <option value="AB+">AB+</option>
            <option value="AB-">AB-</option>
        </select>

        <label>Allergies</label>
        <input type="text" name="allergies" placeholder="Enter any allergies">

        <label>Emergency Contact</label>
        <input type="text" name="emergencyContactNumber" placeholder="Enter emergency contact number" required>

        <label>Medical Conditions</label>
        <input type="text" name="medicalCondition" placeholder="Enter medical conditions (if any)">

        <label>Upload Medical Report</label>
        <input type="file" name="reportFile" accept=".pdf,.jpg,.png">

        <button type="submit">Save Details</button>
    </form>

    <div class="footer">
        Stay healthy 💚 — Emergency Medical Alert System
    </div>
</div>

</body>
</html>
