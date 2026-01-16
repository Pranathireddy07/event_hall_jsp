package com.codegnan.dao;


import java.sql.*;
import java.util.*;
import com.codegnan.model.EventHall;
import com.codegnan.util.DBConnection;

public class EventHallDAO {

    public void addHall(EventHall hall) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
            "INSERT INTO event_hall VALUES(null,?,?,?,'Available')");
        ps.setString(1, hall.getHallName());
        ps.setInt(2, hall.getCapacity());
        ps.setDouble(3, hall.getPrice());
        ps.executeUpdate();
    }

    public List<EventHall> getAllHalls() throws Exception {
        List<EventHall> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM event_hall");

        while (rs.next()) {
            EventHall h = new EventHall();
            h.setHallId(rs.getInt("hall_id"));
            h.setHallName(rs.getString("hall_name"));
            h.setCapacity(rs.getInt("capacity"));
            h.setPrice(rs.getDouble("price"));
            h.setStatus(rs.getString("status"));
            list.add(h);
        }
        return list;
    }

	public void addHall(String name, int capacity, double price) {
		// TODO Auto-generated method stub
		
	}

	public void deleteHall(int hallId) {
		// TODO Auto-generated method stub
		
	}
}

