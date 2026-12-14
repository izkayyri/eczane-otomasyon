package dao;

import db.DBConnection;
import model.Ilac;
import java.sql.*;
import java.util.*;

public class IlacDAO {

    public int ekle(Ilac i) throws SQLException {
        String sql = "INSERT INTO ilac (barkod, ad, kategori_id, birim_fiyat, min_stok) VALUES (?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.barkod);
            ps.setString(2, i.ad);
            ps.setInt(3, i.kategoriId);
            ps.setDouble(4, i.birimFiyat);
            ps.setInt(5, i.minStok);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        }
    }

    public List<Ilac> listele() throws SQLException {
        List<Ilac> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM ilac ORDER BY ad")) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public Ilac barkodaGore(String barkod) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM ilac WHERE barkod=?")) {
            ps.setString(1, barkod);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean guncelle(Ilac i) throws SQLException {
        String sql = "UPDATE ilac SET ad=?, kategori_id=?, birim_fiyat=?, min_stok=? WHERE ilac_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.ad);
            ps.setInt(2, i.kategoriId);
            ps.setDouble(3, i.birimFiyat);
            ps.setInt(4, i.minStok);
            ps.setInt(5, i.ilacId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean sil(int ilacId) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM ilac WHERE ilac_id=?")) {
            ps.setInt(1, ilacId);
            return ps.executeUpdate() > 0;
        }
    }

    private Ilac map(ResultSet rs) throws SQLException {
        Ilac i = new Ilac();
        i.ilacId = rs.getInt("ilac_id");
        i.barkod = rs.getString("barkod");
        i.ad = rs.getString("ad");
        i.kategoriId = rs.getInt("kategori_id");
        i.birimFiyat = rs.getDouble("birim_fiyat");
        i.minStok = rs.getInt("min_stok");
        return i;
    }
}