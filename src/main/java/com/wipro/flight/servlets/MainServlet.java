package com.wipro.flight.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.flight.bean.FlightBookingBean;
import com.wipro.flight.service.Administrator;
import com.wipro.flight.util.InvalidInputException;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	FlightBookingBean b = new FlightBookingBean();
	Administrator a = new Administrator();

	String result1 = "";
	FlightBookingBean result2;
	List<FlightBookingBean> result3;

	public String addRecord(HttpServletRequest request) {

		b.setRecordId(request.getParameter("id"));
		b.setPassengerName(request.getParameter("name"));
		b.setFlightNumber(request.getParameter("no"));

		String traveldate = request.getParameter("tdate");

		if (traveldate != null && !traveldate.trim().isEmpty()) {

			try {

				SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
				java.util.Date utilDate = format.parse(traveldate.trim());

				java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

				b.setTravelDate(sqlDate);

			} catch (Exception e) {
				e.printStackTrace();
				return "FAIL";
			}
		}

		b.setSeatNo(request.getParameter("seatno"));
		b.setTicketNo(request.getParameter("ticketno"));
		b.setRemarks(request.getParameter("remarks"));

		try {
			return a.addRecord(b);

		} catch (InvalidInputException e) {
			e.printStackTrace();
			return "FAIL";
		}
	}
	public FlightBookingBean viewRecord(HttpServletRequest request) {

	    String name = request.getParameter("name");
	    String traveldate = request.getParameter("tdate");

	    System.out.println("Passenger Name = " + name);
	    System.out.println("Travel Date = " + traveldate);

	    java.sql.Date sqlDate = null;

	    try {
	        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
	        java.util.Date utilDate = format.parse(traveldate);
	        sqlDate = new java.sql.Date(utilDate.getTime());
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    System.out.println("SQL Date = " + sqlDate);

	    return a.viewRecord(name, sqlDate);
	}
	public List<FlightBookingBean> viewAllRecords() {

		return a.viewAllRecors();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String operation = request.getParameter("operation");

		if ("newRecord".equals(operation)) {

			result1 = addRecord(request);

			if ("FAIL".equals(result1)) {

				RequestDispatcher rd = request.getRequestDispatcher("error.html");
				rd.forward(request, response);

			} else {

				RequestDispatcher rd = request.getRequestDispatcher("success.html");
				rd.forward(request, response);
			}

		}

		else if ("viewRecord".equals(operation)) {

			result2 = viewRecord(request);

			if (result2 == null) {

				request.setAttribute("error", "No matching records exists! Please try again!");

			} else {

				request.setAttribute("bean", result2);
			}

			RequestDispatcher rd = request.getRequestDispatcher("displayFlightBooking.jsp");
			rd.forward(request, response);

		}

		else if ("viewAllRecords".equals(operation)) {

			result3 = viewAllRecords();

			if (result3 == null || result3.isEmpty()) {

				request.setAttribute("error", "No Records Available!");

			} else {

				request.setAttribute("Allbean", result3);
			}

			RequestDispatcher rd = request.getRequestDispatcher("displayAllFlightBookings.jsp");
			rd.forward(request, response);
		}

		else {

			RequestDispatcher rd = request.getRequestDispatcher("error.html");
			rd.forward(request, response);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doPost(request, response);
	}
}