package backend;

import db.DBConnection;
import java.sql.*;
import java.util.*;

public class IlacDAO {

    public boolean ekle(Ilac i) throws SQLException {
        String sql = "INSERT INTO ilaclar (barkod, ad, kategori, stok, fiyat, skt) VALUES (?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, i.getBarkod());
                ps.setString(2, i.getAd());
                ps.setString(3, i.getKategori());
                ps.setInt(4, i.getStok());
                ps.setDouble(5, i.getFiyat());
                ps.setDate(6, i.getSkt());
                ps.executeUpdate();
                logla(c, "EKLE", i.getAd(), i.getStok());
                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public List<Ilac> listele() throws SQLException {
        List<Ilac> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM ilaclar ORDER BY ad")) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public Ilac bul(String barkod) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            return bul(c, barkod);
        }
    }

    public boolean guncelle(Ilac i) throws SQLException {
        String sql = "UPDATE ilaclar SET ad=?, kategori=?, stok=?, fiyat=?, skt=? WHERE barkod=?";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, i.getAd());
                ps.setString(2, i.getKategori());
                ps.setInt(3, i.getStok());
                ps.setDouble(4, i.getFiyat());
                ps.setDate(5, i.getSkt());
                ps.setString(6, i.getBarkod());
                boolean ok = ps.executeUpdate() > 0;
                if (ok) logla(c, "GUNCELLE", i.getAd(), i.getStok());
                c.commit();
                return ok;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public boolean sil(String barkod) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                Ilac i = bul(c, barkod);
                if (i == null) return false;
                try (PreparedStatement ps = c.prepareStatement("DELETE FROM ilaclar WHERE barkod=?")) {
                    ps.setString(1, barkod);
                    ps.executeUpdate();
                }
                logla(c, "SIL", i.getAd(), i.getStok());
                c.commit();
                return true;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public List<String[]> hareketleriListele() throws SQLException {
        List<String[]> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM stok_hareketleri ORDER BY tarih_saat DESC")) {
            while (rs.next())
                list.add(new String[]{rs.getString("id"), rs.getString("tarih_saat"),
                        rs.getString("islem_tipi"), rs.getString("ilac_adi"), rs.getString("miktar")});
        }
        return list;
    }

    private Ilac bul(Connection c, String barkod) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM ilaclar WHERE barkod=?")) {
            ps.setString(1, barkod);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    private void logla(Connection c, String tip, String ad, int miktar) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "INSERT INTO stok_hareketleri (islem_tipi, ilac_adi, miktar) VALUES (?,?,?)")) {
            ps.setString(1, tip);
            ps.setString(2, ad);
            ps.setInt(3, miktar);
            ps.executeUpdate();
        }
    }

    private Ilac map(ResultSet rs) throws SQLException {
        Ilac i = new Ilac(rs.getString("barkod"), rs.getString("ad"), rs.getString("kategori"),
                rs.getInt("stok"), rs.getDouble("fiyat"));
        i.setSkt(rs.getDate("skt"));
        return i;
    }
}