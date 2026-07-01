<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.wipro.flight.bean.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >
td{ 
style="border : solid black 2px";
}

</style>
</head>
<body>
<h1> FLIGHT BOOKING DETAILS </h1>
<% FlightBookingBean b = (FlightBookingBean) request.getAttribute("bean");
if(b==null){
%>
<h1>No matching records exists!Please try again!</h1>
<%
} 
else{ %>

<table style="border : solid black 2px">
<tr>
<th style="border : solid black 2px">Record Id</th>
<th style="border : solid black 2px">Passenger Name</th>
<th style="border : solid black 2px">Flight Number</th>
<th style="border : solid black 2px">Travel Date</th>
<th style="border : solid black 2px"> Seat No</th>
<th style="border : solid black 2px">Ticket No</th>
<th style="border : solid black 2px">Remarks</th>
</tr>

<tr>
<td style="border : solid black 2px"><%= b.getRecordId() %></td>
<td style="border : solid black 2px"><%= b.getPassengerName() %></td>
<td style="border : solid black 2px"><%=b.getFlightNumber() %></td>
<td style="border : solid black 2px"><%= b.getTravelDate() %></td>
<td style="border : solid black 2px"><%= b.getSeatNo() %></td>
<td style="border : solid black 2px"><%= b.getTicketNo() %></td>
<td style="border : solid black 2px"><%= b.getRemarks() %></td>
</tr>

</table>
<%} %>
<button><a href="menu.html">Menu</a></button>
</body>
</html>