package application.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import application.model.Buku;
import application.model.Pelanggan;
import application.model.Penjualan;
import application.util.DatabaseConnection;

public class PenjualanDAO {

    public List<Penjualan> getAll() throws SQLException {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT p.penjualan_id, p.jumlah, p.total_harga, p.tanggal, "
                   + "pl.pelanggan_id, pl.nama, pl.email, pl.telepon, "
                   + "b.buku_id, b.judul, b.penulis, b.harga, b.stok "
                   + "FROM penjualan p "
                   + "JOIN pelanggan pl ON p.pelanggan_id = pl.pelanggan_id "
                   + "JOIN buku b ON p.buku_id = b.buku_id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Pelanggan pl = new Pelanggan(
                    rs.getInt("pelanggan_id"),
                    rs.getString("nama"),
                    rs.getString("email"),
                    rs.getString("telepon")
                );
                Buku b = new Buku(
                    rs.getInt("buku_id"),
                    rs.getString("judul"),
                    rs.getString("penulis"),
                    rs.getDouble("harga"),
                    rs.getInt("stok")
                );
                list.add(new Penjualan(
                    rs.getInt("penjualan_id"),
                    rs.getInt("jumlah"),
                    rs.getDouble("total_harga"),
                    rs.getDate("tanggal").toLocalDate(),
                    pl,
                    b
                ));
            }
        }
        return list;
    }

    public void insert(Penjualan pj) throws SQLException {
        String sql = "INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pj.getJumlah());
            ps.setDouble(2, pj.getTotalHarga());
            ps.setDate(3, Date.valueOf(pj.getTanggal()));
            ps.setInt(4, pj.getPelangganId());
            ps.setInt(5, pj.getBukuId());
            ps.executeUpdate();
        }
    }

    public void update(Penjualan pj) throws SQLException {
        String sql = "UPDATE penjualan SET jumlah = ?, total_harga = ?, tanggal = ?, pelanggan_id = ?, buku_id = ? "
                   + "WHERE penjualan_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pj.getJumlah());
            ps.setDouble(2, pj.getTotalHarga());
            ps.setDate(3, Date.valueOf(pj.getTanggal()));
            ps.setInt(4, pj.getPelangganId());
            ps.setInt(5, pj.getBukuId());
            ps.setInt(6, pj.getPenjualanId());
            ps.executeUpdate();
        }
    }

    public void delete(int penjualanId) throws SQLException {
        String sql = "DELETE FROM penjualan WHERE penjualan_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, penjualanId);
            ps.executeUpdate();
        }
    }
}