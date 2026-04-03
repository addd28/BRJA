package com.herogame;

import java.sql.*;

public class PlayerDAO {

    public void insertPlayer(Player p) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO Player(NationalId, PlayerName, HighScore, Level) VALUES (?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, p.getNationalId());
        ps.setString(2, p.getPlayerName());
        ps.setInt(3, p.getHighScore());
        ps.setInt(4, p.getLevel());

        ps.executeUpdate();
        System.out.println("✔ Thêm player thành công!");
    }

    public void deletePlayer(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM Player WHERE PlayerId = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("✔ Xóa player!");
    }

    public void displayAll() throws Exception {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, n.NationalName " +
                "FROM Player p LEFT JOIN National n ON p.NationalId = n.NationalId";

        ResultSet rs = conn.createStatement().executeQuery(sql);

        System.out.println("\n===== DANH SÁCH PLAYER =====");
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Score", "Level", "National");

        while (rs.next()) {
            System.out.printf("%-5d %-15s %-10d %-10d %-15s\n",
                    rs.getInt("PlayerId"),
                    rs.getString("PlayerName"),
                    rs.getInt("HighScore"),
                    rs.getInt("Level"),
                    rs.getString("NationalName")
            );
        }
    }

    public void findByName(String name) throws Exception {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, n.NationalName " +
                "FROM Player p LEFT JOIN National n ON p.NationalId = n.NationalId " +
                "WHERE p.PlayerName LIKE ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + name + "%");

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== KẾT QUẢ TÌM =====");
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Score", "Level", "National");

        while (rs.next()) {
            System.out.printf("%-5d %-15s %-10d %-10d %-15s\n",
                    rs.getInt("PlayerId"),
                    rs.getString("PlayerName"),
                    rs.getInt("HighScore"),
                    rs.getInt("Level"),
                    rs.getString("NationalName")
            );
        }
    }

    public void top10() throws Exception {
        Connection conn = DBConnection.getConnection();

        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, n.NationalName " +
                "FROM Player p LEFT JOIN National n ON p.NationalId = n.NationalId " +
                "ORDER BY p.HighScore DESC LIMIT 10";

        ResultSet rs = conn.createStatement().executeQuery(sql);

        System.out.println("\n===== TOP 10 PLAYER =====");
        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Score", "Level", "National");

        while (rs.next()) {
            System.out.printf("%-5d %-15s %-10d %-10d %-15s\n",
                    rs.getInt("PlayerId"),
                    rs.getString("PlayerName"),
                    rs.getInt("HighScore"),
                    rs.getInt("Level"),
                    rs.getString("NationalName")
            );
        }
    }
}