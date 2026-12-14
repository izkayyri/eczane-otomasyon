package app;

import backend.*;
import java.sql.Date;

public class Test2 {
    public static void main(String[] args) throws Exception {
        KullaniciDAO k = new KullaniciDAO();
        System.out.println("Giris: " + k.girisKontrol("admin", "admin123"));

        IlacDAO d = new IlacDAO();
        Ilac i = new Ilac("111", "Test Ilac", "Vitamin", 40, 25.5);
        i.setSkt(Date.valueOf("2027-05-01"));
        d.ekle(i);
        i.setStok(35);
        d.guncelle(i);
        for (Ilac x : d.listele()) System.out.println(x);
        d.sil("111");
        for (String[] h : d.hareketleriListele()) System.out.println(String.join(" | ", h));
    }
}