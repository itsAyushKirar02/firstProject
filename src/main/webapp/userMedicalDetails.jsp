<%@page import="com.emergency_alert_system.dto.UserDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Medical Details</title>
<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background-color: #f7f8fa;
        margin: 0;
        padding: 40px;
    }
    .container {
        max-width: 700px;
        margin: auto;
        background: #fff;
        padding: 25px 40px;
        border-radius: 15px;
        box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }
    h2 {
        text-align: center;
        color: #2c3e50;
        margin-bottom: 20px;
    }
    table {
        width: 100%;
        border-collapse: collapse;
    }
    th, td {
        text-align: left;
        padding: 10px;
    }
    th {
        color: #555;
        width: 40%;
    }
    td {
        background: #f2f4f7;
        border-radius: 6px;
    }
    .buttons {
        text-align: center;
        margin-top: 25px;
    }
    .btn {
        text-decoration: none;
        padding: 10px 20px;
        border-radius: 8px;
        color: white;
        margin: 0 8px;
        font-weight: 500;
        display: inline-block;
        transition: all 0.2s ease-in;
    }
    .btn-view { background-color: #27ae60; }
    .btn-edit { background-color: #27ae60; }
    .btn-delete { background-color: #27ae60; }
    .btn-logout { background-color: #2980b9; margin-top: 15px; }
    .btn:hover { opacity: 0.85; }
</style>
</head>
<body>

<div class="container">
    <h2>Your Medical Details</h2>

    <%
        UserDTO medical = (UserDTO) request.getAttribute("medicalDetails");
        if (medical != null) {
    %>
    <table>
        <tr><th>Height</th><td><%= medical.getHeight() %> cm</td></tr>
        <tr><th>Weight</th><td><%= medical.getWeight() %> kg</td></tr>
        <tr><th>Age</th><td><%= medical.getAge() %></td></tr>
        <tr><th>Blood Group</th><td><%= medical.getBlood_Group() %></td></tr>
        <tr><th>Allergies</th><td><%= medical.getAllergies() %></td></tr>
        <tr><th>Emergency Contact</th><td><%= medical.getEmergency_contact() %></td></tr>
        <tr><th>Medical Condition</th><td><%= medical.getMedical_condition() %></td></tr>
        <tr>
            <th>Uploaded Report</th>
            <td>
                <% if (medical.getReport_file() != null && !medical.getReport_file().isEmpty()) { %>
                    <a href="uploads/<%= medical.getReport_file()%>" target="_blank" class="btn btn-view">View / Download</a>
                <% } else { %>
                    <span style="color: #999;">No report uploaded</span>
                <% } %>
            </td>
        </tr>
    </table>

    <!-- Edit and Delete Buttons -->
    <div class="buttons">
        <form action="UserMedicalServlet" method="get" style="display:inline;">
            <input type="hidden" name="task" value="findById">
            <input type="hidden" name="userId" value="<%=medical.getUserId()%>">
            <button class="btn btn-edit" type="submit">Edit Details</button>
        </form>

        <form action="UserMedicalServlet" method="get" style="display:inline;" onsubmit="return confirmDelete();">
            <input type="hidden" name="task" value="deleteById">
            <input type="hidden" name="userId" value="<%=medical.getUserId()%>">
            <button class="btn btn-delete" type="submit">Delete Details</button>
        </form>

        <!-- Logout Button -->
        <div>
            
             <a class="btn btn-logout" href="logout">Logout</a>
            
        </div>
    </div>

    <script>
        function confirmDelete() {
            return confirm("Are you sure you want to delete this medical detail?");
        }
    </script>

    <% } else { %>
        <p style="text-align:center; color:gray;">No medical details found for your account.</p>
    <% } %>
</div>

<%
    if(request.getAttribute("editUserDTO")!=null) {
    	UserDTO editUserDTO = (UserDTO)request.getAttribute("editUserDTO");
%>
<h4>Edit Profile</h4>
<form action="UserMedicalServlet" method="post" enctype="multipart/form-data">
    <input type="hidden" name="task" value="update">
    <input type="hidden" name="userId" value="<%=editUserDTO.getUserId()%>">
    <table>
        <tr><td>Height</td><td><input type="number" name="height" value="<%=editUserDTO.getHeight()%>"></td></tr>
        <tr><td>Weight</td><td><input type="number" name="weight" value="<%=editUserDTO.getWeight()%>"></td></tr>
        <tr><td>Age</td><td><input type="number" name="age" value="<%=editUserDTO.getAge()%>"></td></tr>
        <tr><td>Emergency Contact</td><td><input type="text" name="emergencyContactNumber" value="<%=editUserDTO.getEmergency_contact()%>"></td></tr>
        <tr><td>Medical Condition</td><td><input type="text" name="medicalCondition" value="<%=editUserDTO.getMedical_condition()%>"></td></tr>
        <tr><td>Medical Report</td><td><input type="file" name="reportFile" accept=".pdf,.jpg,.png"></td></tr>
        <tr><td><input type="submit" value="Update"></td><td><input type="reset" value="Reset"></td></tr>
    </table>
</form>
<% } %>






</body>
</html>
