package model;

public class Ilac {
    public int ilacId;
    public String barkod;
    public String ad;
    public int kategoriId;
    public double birimFiyat;
    public int minStok;

    public Ilac() {}

    public Ilac(String barkod, String ad, int kategoriId, double birimFiyat, int minStok) {
        this.barkod = barkod;
        this.ad = ad;
        this.kategoriId = kategoriId;
        this.birimFiyat = birimFiyat;
        this.minStok = minStok;
    }

    @Override
    public String toString() {
        return ilacId + " | " + barkod + " | " + ad + " | " + birimFiyat + " TL | min:" + minStok;
    }
}
