<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.ArrayList" %>
     <%@ page import="com.wipro.flight.bean.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% ArrayList<FlightBookingBean> list = (ArrayList<FlightBookingBean>)request.getAttribute
("Allbean");

if(list == null || list.size() == 0){
%>
<h3 align="center">No Schedule Found</h3>

<%
}
else{
%>
<table>
<tr>
<th style="border : solid black 2px">Record Id</th>
<th style="border : solid black 2px">Passenger Name</th>
<th style="border : solid black 2px">Flight Number</th>
<th style="border : solid black 2px">Travel Date</th>
<th style="border : solid black 2px">Seat No</th>
<th style="border : solid black 2px">Ticket No</th>
<th style="border : solid black 2px">Remarks</th>
</tr>
<%
for(FlightBookingBean b  : list){
%>

<tr>
<td style="border : solid black 2px"><%= b.getRecordId() %></td>
<td style="border : solid black 2px"><%= b.getPassengerName() %></td>
<td style="border : solid black 2px"><%=b.getFlightNumber() %></td>
<td style="border : solid black 2px"><%= b.getTravelDate() %></td>
<td style="border : solid black 2px"><%= b.getSeatNo() %></td>
<td style="border : solid black 2px"><%= b.getTicketNo() %></td>
<td style="border : solid black 2px"><%= b.getRemarks() %></td>
</tr>
<%
}
%>

</table>

<%
}
%>
<button><a href="menu.html">Menu</a></button>

</body>
</html>