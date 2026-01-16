package com.codegnan.dao;


import java.sql.*;
import com.codegnan.util.DBConnection;

public class BookingDAO {

    public void bookHall(int userId, int hallId, Date date) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
            "INSERT INTO booking VALUES(null,?,?,?,'Pending')");
        ps.setInt(1, userId);
        ps.setInt(2, hallId);
        ps.setDate(3, date);
        ps.executeUpdate();
    }

    public void approveBooking(int bookingId, int hallId) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps1 =
            con.prepareStatement(
            "UPDATE booking SET status='Approved' WHERE booking_id=?");
        ps1.setInt(1, bookingId);
        ps1.executeUpdate();

        PreparedStatement ps2 =
            con.prepareStatement(
            "UPDATE event_hall SET status='Booked' WHERE hall_id=?");
        ps2.setInt(1, hallId);
        ps2.executeUpdate();
    }

	public void cancelBooking(int bookingId) {
		// TODO Auto-generated method stub
		
	}
}

