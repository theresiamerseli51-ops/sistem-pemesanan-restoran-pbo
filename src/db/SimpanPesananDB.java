package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SimpanPesananDB {

    public static void simpanPesanan(String kodePesanan, String namaPelanggan, double totalAkhir) {
        String sqlInsert = "INSERT INTO pesanan (kode_pesanan, nama_pelanggan, total_akhir) VALUES (?, ?, ?)";

        try (Connection conn = KoneksiDB.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement stmt = conn.prepareStatement(sqlInsert)) {
                stmt.setString(1, kodePesanan);
                stmt.setString(2, namaPelanggan);
                stmt.setDouble(3, totalAkhir);
                stmt.executeUpdate();

                conn.commit();
                System.out.println("Pesanan berhasil disimpan ke database.");
            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Transaksi dibatalkan (rollback): " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Koneksi error: " + e.getMessage());
        }
    }
}
