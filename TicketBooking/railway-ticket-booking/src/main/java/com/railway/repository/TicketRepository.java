package com.railway.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.railway.service.*;

public class TicketRepository {

    public int createTicket(Connection con,
                            int passengerId,
                            int trainId,
                            String travelClass,
                            String status,
                            Date journeyDate) throws Exception {

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO tickets(passenger_id, train_id, class, status, journey_date) " +
            "VALUES (?, ?, ?, ?, ?) RETURNING ticket_id");

        ps.setInt(1, passengerId);
        ps.setInt(2, trainId);
        ps.setString(3, travelClass);
        ps.setString(4, status);
        ps.setDate(5, journeyDate);

        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }
    
    public ResultSet getAllTickets(Connection con) throws Exception {

        String sql =
            "SELECT t.ticket_id, p.name, p.age, p.gender, " +
            "t.train_id, t.class, t.status, t.journey_date " +
            "FROM tickets t " +
            "JOIN passengers p ON t.passenger_id = p.passenger_id " +
            "ORDER BY t.ticket_id";

        PreparedStatement ps = con.prepareStatement(sql);
        return ps.executeQuery();
    }


}
