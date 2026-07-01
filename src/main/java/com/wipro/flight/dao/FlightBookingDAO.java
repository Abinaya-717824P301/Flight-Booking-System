package com.wipro.flight.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.flight.bean.FlightBookingBean;
import com.wipro.flight.util.DBUtil;

public class FlightBookingDAO {

    Connection con = DBUtil.getDBConnection();

    PreparedStatement ps;

    ResultSet rs;

    public String createRecord(FlightBookingBean bookingBean) {

        try {

            String sql = "INSERT INTO FLIGHTBOOK_TB VALUES(?,?,?,?,?,?,?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, bookingBean.getRecordId());
            ps.setString(2, bookingBean.getPassengerName());
            ps.setString(3, bookingBean.getFlightNumber());
            ps.setDate(4, bookingBean.getTravelDate());
            ps.setString(5, bookingBean.getSeatNo());
            ps.setString(6, bookingBean.getTicketNo());
            ps.setString(7, bookingBean.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                return "SUCCESS";
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    public FlightBookingBean fetchRecord(String passengerName, Date travelDate) {

        try {

            String sql = "SELECT * FROM FLIGHTBOOK_TB WHERE PASSENGERNAME=? AND TRAVEL_DATE=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, passengerName);

            ps.setDate(2, travelDate);

            rs = ps.executeQuery();

            if (rs.next()) {

                FlightBookingBean f = new FlightBookingBean();

                f.setRecordId(rs.getString("RECORDID"));
                f.setPassengerName(rs.getString("PASSENGERNAME"));
                f.setFlightNumber(rs.getString("FLIGHTNUMBER"));
                f.setTravelDate(rs.getDate("TRAVEL_DATE"));
                f.setSeatNo(rs.getString("SEATNO"));
                f.setTicketNo(rs.getString("TICKETNO"));
                f.setRemarks(rs.getString("REMARKS"));

                return f;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public String generateRecordID(String passengerName, Date travelDate) {

        try {

            String sql = "SELECT FLIGHTBOOK_SEQ.NEXTVAL FROM DUAL";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            String seq = "";

            if (rs.next()) {
                seq = rs.getString(1);
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

            String date = sdf.format(travelDate);

            return date
                    + passengerName.toUpperCase().substring(0, 2)
                    + seq;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean recordExists(String passengerName, Date travelDate) {

        try {

            String sql = "SELECT * FROM FLIGHTBOOK_TB WHERE PASSENGERNAME=? AND TRAVEL_DATE=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, passengerName);

            ps.setDate(2, travelDate);

            rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<FlightBookingBean> fetchAllRecors() {

        List<FlightBookingBean> list = new ArrayList<>();

        try {

            String sql = "SELECT * FROM FLIGHTBOOK_TB";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                FlightBookingBean bean = new FlightBookingBean();

                bean.setRecordId(rs.getString("RECORDID"));
                bean.setPassengerName(rs.getString("PASSENGERNAME"));
                bean.setFlightNumber(rs.getString("FLIGHTNUMBER"));
                bean.setTravelDate(rs.getDate("TRAVEL_DATE"));
                bean.setSeatNo(rs.getString("SEATNO"));
                bean.setTicketNo(rs.getString("TICKETNO"));
                bean.setRemarks(rs.getString("REMARKS"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}