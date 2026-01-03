<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Profile</title>
</head>
<body>

<h3>Edit Profile...</h3>

<form action="UserMedicalServlet" method="post">
<input type="hidden" name="task" value="update">

  <table>
    <tr>
    <td>Height</td>
    <td><input type="number" name="height" ></td>
    </tr>
    
<tr>
  <td>Weight</td>
    <td><input type="number" name="weight" ></td>
</tr>    
    
    <tr>
  <td>Age</td>
    <td><input type="number" name="age" ></td>
</tr>    
    
    <tr>
      <td>Emergency Contact</td>
    <td><input type="text" name="emergencyContactNumber" ></td>
    </tr>
    
   
   <tr>
     <td>Medical Condition</td>
    <td><input type="text" name="medicalCondition" ></td>
   </tr> 
   
   <tr>
     <td>Medical Report</td>
    <td><input type="file" name="reportFile" accept=".pdf,.jpg,.png" ></td>
   </tr>
   
   <tr>
     <td><input type="submit" name="Submit"></td>
    <td><input type="reset" name="Reset"></td>
   </tr>
    </table>




</form>



</body>
</html>