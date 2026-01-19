package com.railway.repository;

import java.sql.*;
import com.railway.model.Passenger;

public class PassengerRepository {

    public int save(Connection con, Passenger p) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO passengers(name,age,gender) VALUES(?,?,?) RETURNING passenger_id");
        ps.setString(1, p.name);
        ps.setInt(2, p.age);
        ps.setString(3, p.gender);

        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }
}
