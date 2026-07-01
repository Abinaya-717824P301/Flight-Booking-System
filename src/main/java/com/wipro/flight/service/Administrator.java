package com.wipro.flight.service;

import java.util.Date;
import java.util.List;

import com.wipro.flight.bean.FlightBookingBean;
import com.wipro.flight.dao.FlightBookingDAO;
import com.wipro.flight.util.InvalidInputException;

public class Administrator {

    FlightBookingDAO d = new FlightBookingDAO();

    public String addRecord(FlightBookingBean bookingBean) throws InvalidInputException {

        if (bookingBean == null
                || bookingBean.getPassengerName() == null
                || bookingBean.getTravelDate() == null) {

            throw new InvalidInputException("INVALID INPUT");
        }

        if (bookingBean.getPassengerName().trim().length() < 2) {
            throw new InvalidInputException("INVALID PASSENGER NAME");
        }

        if (!bookingBean.getTravelDate().after(new Date())) {
            throw new InvalidInputException("INVALID DATE");
        }

        if (d.recordExists(bookingBean.getPassengerName(),
                bookingBean.getTravelDate())) {

            throw new InvalidInputException("RECORD ALREADY EXISTS");
        }

        String recordId = d.generateRecordID(
                bookingBean.getPassengerName(),
                bookingBean.getTravelDate());

        bookingBean.setRecordId(recordId);

        String status = d.createRecord(bookingBean);

        if ("FAIL".equals(status)) {
            return "FAIL";
        }

        return "SUCCESS";
    }

    public FlightBookingBean viewRecord(String passengerName,
                                        java.sql.Date travelDate) {

        return d.fetchRecord(passengerName, travelDate);
    }

    public List<FlightBookingBean> viewAllRecors() {

        return d.fetchAllRecors();
    }
}