<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script type="text/javascript">
	function delete() {
		alert("Delete record....!!");
		
		document.fn.action="delete";
		document.fn.submit();
	}
</script>
</head>
<body>
	<h1>LOGIN SUCCESS.....!!</h1>
	<h1>Welcome : </h1> 
	
	<form name="fn">
	<table border="1">
		<tr>
			<th>Rollno</th>
			<th>Name</th>
			<th>Email</th>
			<th>Contact</th>
			<th>Address</th>
			<th>Action</th>
		</tr>
		
		<c:forEach items="${data}" var="s">
			<tr>
				<td>${s.rollno}</td>
				<td>${s.name}</td>
				<td>${s.email}</td>
				<td>${s.contact}</td>
				<td>${s.address}</td>
				<td><button onclick="delete()">DELETE</button></td>
			</tr>
		</c:forEach>
	</table>
	</form>
</body>
</html>