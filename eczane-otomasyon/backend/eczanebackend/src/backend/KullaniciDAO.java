package backend;

import db.DBConnection;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;

public class KullaniciDAO {

    public boolean girisKontrol(String kullaniciAdi, String sifre) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM kullanicilar WHERE kullanici_adi=? AND sifre=?")) {
            ps.setString(1, kullaniciAdi);
            ps.setString(2, hash(sifre));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean kayitOl(String kullaniciAdi, String sifre) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO kullanicilar (kullanici_adi, sifre) VALUES (?,?)")) {
            ps.setString(1, kullaniciAdi);
            ps.setString(2, hash(sifre));
            return ps.executeUpdate() > 0;
        }
    }

    private static String hash(String s) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte x : MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)))
            sb.append(String.format("%02x", x));
        return sb.toString();
    }
}