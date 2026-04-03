package com.herogame;

import java.sql.*;

public class NationalDAO {

    public void insertNational(National n) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO National(NationalName) VALUES (?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, n.getNationalName());
        ps.executeUpdate();

        System.out.println("✔ Thêm quốc gia!");
    }

    public void deleteNational(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM National WHERE NationalId = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("✔ Xóa quốc gia!");
    }
}