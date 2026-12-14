package app;

import dao.*;
import model.Ilac;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        IlacDAO ilacDao = new IlacDAO();
        StokDAO stokDao = new StokDAO();

        System.out.println("--- İlaçlar ---");
        for (Ilac i : ilacDao.listele()) System.out.println(i);

        System.out.println("--- Toplam Stok ---");
        for (Map<String, Object> r : stokDao.toplamStok()) System.out.println(r);

        System.out.println("--- Kritik Stok ---");
        for (Map<String, Object> r : stokDao.kritikStok()) System.out.println(r);

        System.out.println("--- SKT Yaklaşan ---");
        for (Map<String, Object> r : stokDao.sktYaklasan()) System.out.println(r);

        stokDao.satis(1, 5);
        System.out.println("Satış yapıldı.");

        stokDao.partiEkle(2, 1, "A002", 30, java.sql.Date.valueOf("2027-06-01"));
        System.out.println("Parti eklendi.");
    }
}