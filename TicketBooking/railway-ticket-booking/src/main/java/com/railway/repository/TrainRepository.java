package com.railway.repository;

import java.sql.*;
import java.util.*;
import com.railway.model.Train;

public class TrainRepository {

    public List<Train> searchTrains(String src, String dest) throws Exception {
        List<Train> list = new ArrayList<>();
        Connection con = DBUtil.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM trains WHERE source=? AND destination=?");
        ps.setString(1, src);
        ps.setString(2, dest);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Train(
                rs.getInt("train_id"),
                rs.getString("train_name"),
                rs.getString("source"),
                rs.getString("destination"),
                rs.getInt("sl"),
                rs.getInt("ac3"),
                rs.getInt("ac2"),
                rs.getInt("ac1")
            ));
        }
        con.close();
        return list;
    }

    public int getSeats(Connection con, int id, String cls) throws Exception {
        ResultSet rs =
            con.prepareStatement("SELECT " + cls + " FROM trains WHERE train_id=" + id)
               .executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public void reduceSeat(Connection con, int id, String cls) throws Exception {
        con.prepareStatement(
            "UPDATE trains SET " + cls + "=" + cls + "-1 WHERE train_id=" + id)
            .executeUpdate();
    }

    public List<Train> getAllTrains() throws Exception {
        List<Train> list = new ArrayList<>();
        Connection con = DBUtil.getConnection();
        ResultSet rs = con.prepareStatement("SELECT * FROM trains").executeQuery();
        while (rs.next()) {
            list.add(new Train(
                rs.getInt(1), rs.getString(2),
                rs.getString(3), rs.getString(4),
                rs.getInt(5), rs.getInt(6),
                rs.getInt(7), rs.getInt(8)
            ));
        }
        con.close();
        return list;
    }
    public void addTrain(int id, String name, String src, String dest,
            int sl, int ac3, int ac2, int ac1) throws Exception {

Connection con = DBUtil.getConnection();
PreparedStatement ps = con.prepareStatement(
"INSERT INTO trains VALUES (?,?,?,?,?,?,?,?)");

ps.setInt(1, id);
ps.setString(2, name);
ps.setString(3, src);
ps.setString(4, dest);
ps.setInt(5, sl);
ps.setInt(6, ac3);
ps.setInt(7, ac2);
ps.setInt(8, ac1);

ps.executeUpdate();
con.close();
}

public void deleteTrain(int id) throws Exception {
Connection con = DBUtil.getConnection();
PreparedStatement ps =
con.prepareStatement("DELETE FROM trains WHERE train_id=?");
ps.setInt(1, id);
ps.executeUpdate();
con.close();
}

public void updateSeats(int id, int sl, int ac3, int ac2, int ac1) throws Exception {
Connection con = DBUtil.getConnection();
PreparedStatement ps = con.prepareStatement(
"UPDATE trains SET sl=?, ac3=?, ac2=?, ac1=? WHERE train_id=?");

ps.setInt(1, sl);
ps.setInt(2, ac3);
ps.setInt(3, ac2);
ps.setInt(4, ac1);
ps.setInt(5, id);

ps.executeUpdate();
con.close();
}

}
