<%@page import="java.util.List"%>
<%@page import="com.emergency_alert_system.dto.UserDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page..</title>
</head>
<body>

<%
if(request.getAttribute("loginUserDTO")!=null){
	UserDTO userDTO = (UserDTO)request.getAttribute("loginUserDTO");
	%>	
	
	<h2>Welcome 
	
	<%=userDTO.getName() %></h2>
	
	<%
}	
	%>

<h3>Find by Mobile</h3>
<form action="UserServlet" method="get">
<input type="hidden" name="task" value="findByMobileNumber">
 
 <table>
 <tr>
 <th><input type="text" name="mobileNumber"></th>
  <th><input type="submit" name="submit" value="Find"></th>
 </tr>
 </table>
</form>

<h2>OR</h2>
<form action="UserServlet" method="get">
<input type="hidden" name="task" value="findAll">

<table>
<tr>
<th><input type="submit" name="submit" value="FindAll"></th>

</tr>
</table>
</form>

<h3>User Details:-</h3>

<table  border="2px solid black">
<tr>
<th>#</th>
<th>Name</th>
<th>Mobile</th>
<th>Email</th>
<th>Age</th>
<th>Blood Group</th>
<th>Emergency Contact</th>
<th>Action</th>
</tr>



<%if(request.getAttribute("userDTO")!=null) {
	UserDTO userDTO = (UserDTO)request.getAttribute("userDTO");
	%>
 <tr>
 <td><%=userDTO.getId()%></td>
  <td><%=userDTO.getName()%></td>
  <td><%=userDTO.getMobile_no()%></td>
   <td><%=userDTO.getEmail_id()%></td>
     <td><%=userDTO.getAge()%></td>
    
      <td><%=userDTO.getEmergency_contact()%></td>
      <td>
      <form action="UserServlet" method="get">
      <input type="hidden" name="task" value="findById">
      <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
      <button>Edit</button>
      </form>
      
       <form action="UserServlet" method="get">
      <input type="hidden" name="task" value="deleteById">
      <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
      <button>Delete</button>
      </form>
       </td>
      
 </tr>
	
	
	
	


<%
}else if(request.getAttribute("userDTOList")!=null){
	List<UserDTO> userDTOList = (List) request.getAttribute("userDTOList");
	for(UserDTO userDTO : userDTOList) {
	%>
	
	
	
	<tr>
	<td><%=userDTO.getId() %></td>
	<td><%=userDTO.getName()%></td>
	<td><%=userDTO.getMobile_no()%></td>
	<td><%=userDTO.getEmail_id()%></td>
	<td><%=userDTO.getAge()%></td>
 
	<td><%=userDTO.getEmergency_contact()%></td>
	    <td>
      <form action="UserServlet" method="get">
      <input type="hidden" name="task" value="findById">
      <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
      <button>Edit</button>
      </form>
      
       <form action="UserServlet" method="get">
      <input type="hidden" name="task" value="deleteById">
      <input type="hidden" name="userId" value="<%=userDTO.getId()%>">
      <button>Delete</button>
      </form>
       </td>
	</tr>
	
	
	
	
	<%
	}
	}else {
		 
	%>
	
	<tr>
	<td colspan="8" style="text-align: center;">No Data</td>
	</tr>
	
	<%
	}
	%>
	
	</table>
	
	
	<%
	if(request.getAttribute("editUserDTO")!=null){
	UserDTO editUserDTO = (UserDTO)request.getAttribute("editUserDTO");

	%>
	<h3>Edit Profile..</h3>
	    <form action="UserServlet" method="post">
      <input type="hidden" name="task" value="update">
      <input type="hidden" name="userId" value="<%=editUserDTO.getId()%>">
	
	<table>
	<tr>
	<td>Name</td>
	<td><input type="text" name="name" value="<%=editUserDTO.getName()%>"></td>
	</tr>
	<tr>
	<td>Mobile Number</td>
	<td><input type="text" name="mobileNumber" value="<%=editUserDTO.getMobile_no()%>"></td>
	</tr>
	<tr>
	<td>Email</td>
	<td><input type="text" name="email" value="<%=editUserDTO.getEmail_id()%>"></td>
	</tr>
	<tr>
	<td>Password</td>
	<td><input type="password" name="password" value="<%=editUserDTO.getPassword()%>"></td>
	</tr>
	<tr>
	<td>Emergency Contact</td>
	<td><input type="text" name="emergencyContact" value="<%=editUserDTO.getEmergency_contact()%>"></td>
	</tr>
	
	
	<tr>
	<td>
	<input type="submit" name="Submit">
	<input type="reset" name="Reset">
	</td>
	</tr>
	
	</table>
	 </form>
	
<%
}
%>
</body>
</html>