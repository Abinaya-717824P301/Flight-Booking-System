<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1 style="text-align:ceter">ADD FLIGHT BOOKING</h1>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" 
value="newRecord"/> 
RECORD ID:<input type="text" name="id"/>
<br/><br/>
PASSENGER NAME:<input type="text" name="name"/><br/><br/>
FLIGHT NUMBER:<input type= "text" name="no"/><br/><br/>
TRAVEL DATE:<input type="date" name = "tdate"/><br/><br/>
SEAT NO:<input type="text" name="seatno" /><br/><br/>
TICKET NO:<input type="text" name="ticketno" /><br/><br/>
REMARKS:<textarea name="remarks"row="10" ></textarea><br/><br/>
<button type="submit">Create Booking</button>
<button><a href="menu.html">Menu</a></button>
</form>
</body>
</html>