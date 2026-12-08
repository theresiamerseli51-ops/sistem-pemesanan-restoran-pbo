package db;

import model.Menu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TesKoneksiRestoran {

    public static void main(String[] args) {
        String sql = "SELECT kode_menu, nama_menu, harga FROM menu ORDER BY kode_menu";
        List<Menu> daftarMenu = new ArrayList<>();

        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Berhasil terhubung ke PostgreSQL!");

            while (rs.next()) {
                String kode = rs.getString("kode_menu");
                String nama = rs.getString("nama_menu");
                double harga = rs.getDouble("harga");
                daftarMenu.add(new Menu(kode, nama, harga));
            }

            System.out.println("=== DAFTAR MENU DARI DATABASE ===");
            for (Menu m : daftarMenu) {
                System.out.println(m.getInfo());
            }

        } catch (SQLException e) {
            System.out.println("Gagal koneksi atau query database: " + e.getMessage());
        }
    }
}
