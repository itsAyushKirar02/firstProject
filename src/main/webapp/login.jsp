<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    margin: 0;
}

form {
    background-color: #fff;
    padding: 30px;
    border-radius: 12px;
    box-shadow: 0px 4px 20px rgba(0,0,0,0.15);
    width: 400px;
    text-align: center;
}

h4 {
    text-align: center;
    color: #333;
    margin-bottom: 25px;
    font-size: 22px;
}

input[type="text"], 
input[type="password"], 
select {
    width: 100%;
    padding: 10px;
    margin-bottom: 15px;
    border-radius: 6px;
    border: 1px solid #ccc;
    box-sizing: border-box;
    font-size: 14px;
    transition: border-color 0.3s;
}

input[type="text"]:focus, 
input[type="password"]:focus, 
select:focus {
    border-color: #4CAF50;
    outline: none;
}

.role-select {
    margin-bottom: 15px;
    text-align: left;
}

label {
    font-weight: bold;
    display: block;
    margin-bottom: 5px;
    color: #444;
}

button {
    width: 48%;
    padding: 12px;
    border-radius: 6px;
    border: none;
    cursor: pointer;
    font-size: 15px;
    transition: background-color 0.3s ease;
}

.submit-btn {
    background-color: #4CAF50;
    color: white;
}

.submit-btn:hover {
    background-color: #45a049;
}

.reset-btn {
    background-color: #f44336;
    color: white;
}

.reset-btn:hover {
    background-color: #e53935;
}

.buttons {
    display: flex;
    justify-content: space-between;
    margin-top: 10px;
}

.signup-link {
    margin-top: 15px;
    text-align: center;
    font-size: 14px;
    color: #555;
}

.signup-link a {
    color: #4CAF50;
    text-decoration: none;
    font-weight: bold;
}

.signup-link a:hover {
    text-decoration: underline;
}
</style>
</head>
<body>

<form id="login" action="UserServlet" method="post">
<input type="hidden" name="task" value="login">

<h4>Login here</h4>

<input type="text" name="username" placeholder="Username" required>
<input type="password" name="password" placeholder="Password" required>

<div class="role-select">
    <label for="role">Role:</label>
    <select id="role" name="role" required>
        <option value="admin">Admin</option>
        <option value="user">User</option>
        <option value="hospital">Hospital</option>
    </select>
</div>

<div class="buttons">
    <button type="submit" class="submit-btn">Login</button>
    <button type="reset" class="reset-btn">Reset</button>
</div>

<div class="signup-link">
    Not registered? <a href="signup.jsp">Sign Up here</a>
</div>
</form>

<script>
   document.getElementById("login").addEventListener("submit", function () {
    const role = document.getElementById("role").value;
    if (role === "hospital") {
      this.action = "HospitalServlet"; 
    } else {
      this.action = "UserServlet";  
    }
  });
</script>

</body>
</html>
