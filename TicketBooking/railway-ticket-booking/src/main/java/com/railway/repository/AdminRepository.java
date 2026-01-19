package com.railway.repository;

import java.sql.*;

public class AdminRepository {

    public boolean login(String u, String p) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps =
            con.prepareStatement("SELECT 1 FROM admins WHERE username=? AND password=?");
        ps.setString(1, u);
        ps.setString(2, p);
        ResultSet rs = ps.executeQuery();
        boolean ok = rs.next();
        con.close();
        return ok;
    }
}
