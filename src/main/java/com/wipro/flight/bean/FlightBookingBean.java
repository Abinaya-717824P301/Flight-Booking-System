package com.wipro.flight.bean;
import java.sql.*;
public class FlightBookingBean {
   private String recordId;
   private String passengerName;
   private String flightNumber;
   private Date travelDate;
   private String seatNo;
   private String ticketNo;
   private String remarks;
   
   
   public FlightBookingBean() {
	super();
	// TODO Auto-generated constructor stub
}


   public FlightBookingBean(String recordId, String passengerName, String flightNumber, Date travelDate, String seatNo,
		String ticketNo, String remarks) {
	super();
	this.recordId = recordId;
	this.passengerName = passengerName;
	this.flightNumber = flightNumber;
	this.travelDate = travelDate;
	this.seatNo = seatNo;
	this.ticketNo = ticketNo;
	this.remarks = remarks;
   }


   public String getRecordId() {
	return recordId;
   }


   public void setRecordId(String recordId) {
	this.recordId = recordId;
   }


   public String getPassengerName() {
	return passengerName;
   }


   public void setPassengerName(String passengerName) {
	this.passengerName = passengerName;
   }


   public String getFlightNumber() {
	return flightNumber;
   }


   public void setFlightNumber(String flightNumber) {
	this.flightNumber = flightNumber;
   }


   public Date getTravelDate() {
	return travelDate;
   }


   public void setTravelDate(Date travelDate) {
	this.travelDate = travelDate;
   }


   public String getSeatNo() {
	return seatNo;
   }


   public void setSeatNo(String seatNo) {
	this.seatNo = seatNo;
   }


   public String getTicketNo() {
	return ticketNo;
   }


   public void setTicketNo(String ticketNo) {
	this.ticketNo = ticketNo;
   }


   public String getRemarks() {
	return remarks;
   }


   public void setRemarks(String remarks) {
	this.remarks = remarks;
   }
   
   
   
}
