<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" 
value="viewRecord"> 
<table>

<tr>
<td>Enter Passanger Name</td>
<td><input type="text" name="name"/></td>
</tr>

<tr>
<td>Enter Travel Date</td>
<td><input type="date" name="tdate"/></td>
</tr>

<tr>
<td><button type="submit">Search Booking</button></td>
</tr>


</table>
</form>
</body>
</html>