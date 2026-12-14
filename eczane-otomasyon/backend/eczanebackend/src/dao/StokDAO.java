package dao;

import db.DBConnection;
import java.sql.*;
import java.util.*;

public class StokDAO {

    // Yeni parti girişi + hareket kaydı
    public void partiEkle(int ilacId, int tedarikciId, String partiNo, int adet, java.sql.Date skt) throws SQLException {
        String sql = "INSERT INTO stok_parti (ilac_id, tedarikci_id, parti_no, adet, skt) VALUES (?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, ilacId);
                ps.setInt(2, tedarikciId);
                ps.setString(3, partiNo);
                ps.setInt(4, adet);
                ps.setDate(5, skt);
                ps.executeUpdate();
                int partiId;
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    partiId = rs.getInt(1);
                }
                try (PreparedStatement h = c.prepareStatement(
                        "INSERT INTO stok_hareket (parti_id, tur, adet) VALUES (?, 'GIRIS', ?)")) {
                    h.setInt(1, partiId);
                    h.setInt(2, adet);
                    h.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    // FEFO satış (prosedürü çağırır)
    public void satis(int ilacId, int adet) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             CallableStatement cs = c.prepareCall("{CALL sp_satis(?,?)}")) {
            cs.setInt(1, ilacId);
            cs.setInt(2, adet);
            cs.execute();
        }
    }

    // SKT'si geçmiş partileri imha et (stoktan düş + hareket yaz)
    public int skt_gecenleri_imha() throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                int n;
                try (Statement st = c.createStatement()) {
                    st.executeUpdate("INSERT INTO stok_hareket (parti_id, tur, adet) " +
                            "SELECT parti_id, 'IMHA', adet FROM stok_parti WHERE skt < CURRENT_DATE AND adet > 0");
                    n = st.executeUpdate("UPDATE stok_parti SET adet = 0 WHERE skt < CURRENT_DATE AND adet > 0");
                }
                c.commit();
                return n;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public List<Map<String, Object>> toplamStok()   throws SQLException { return viewOku("v_toplam_stok"); }
    public List<Map<String, Object>> kritikStok()   throws SQLException { return viewOku("v_kritik_stok"); }
    public List<Map<String, Object>> sktYaklasan()  throws SQLException { return viewOku("v_skt_yaklasan"); }

    private List<Map<String, Object>> viewOku(String view) throws SQLException {
        List<Map<String, Object>> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM " + view)) {
            ResultSetMetaData md = rs.getMetaData();
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                for (int i = 1; i <= md.getColumnCount(); i++)
                    row.put(md.getColumnLabel(i), rs.getObject(i));
                list.add(row);
            }
        }
        return list;
    }
}