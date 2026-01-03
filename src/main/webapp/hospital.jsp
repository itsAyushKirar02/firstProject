<%@page import="com.emergency_alert_system.dto.HospitalDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hospital</title>
</head>
<body>

 <%if(request.getAttribute("loginHospitalDTO")!=null){
	 HospitalDTO hospitalDTO = (HospitalDTO)request.getAttribute("loginHospitalDTO");
	 %>
 
 <h3>Welcome to
 
 <%=hospitalDTO.getName() %></h3>
 
 <%
 }
 %>

<form action="HospitalServlet" method="post">
<table>
<tr>
<th></th>


</tr>



</table>



</form>








</body>
</html>