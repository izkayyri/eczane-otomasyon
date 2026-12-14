package backend;

import java.sql.Date;

public class Ilac {
    private String barkod, ad, kategori;
    private int stok;
    private double fiyat;
    private Date skt;

    public Ilac() {}

    public Ilac(String barkod, String ad, String kategori, int stok, double fiyat) {
        this.barkod = barkod; this.ad = ad; this.kategori = kategori;
        this.stok = stok; this.fiyat = fiyat;
    }

    public String getBarkod() { return barkod; }
    public void setBarkod(String barkod) { this.barkod = barkod; }
    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    public double getFiyat() { return fiyat; }
    public void setFiyat(double fiyat) { this.fiyat = fiyat; }
    public Date getSkt() { return skt; }
    public void setSkt(Date skt) { this.skt = skt; }

    @Override
    public String toString() {
        return barkod + " | " + ad + " | " + kategori + " | stok:" + stok + " | " + fiyat + " TL | SKT:" + skt;
    }
}