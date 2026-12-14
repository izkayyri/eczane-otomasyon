package com.eczane;

import javafx.beans.property.*;

public class Ilac {
    private final StringProperty barkod = new SimpleStringProperty();
    private final StringProperty ad = new SimpleStringProperty();
    private final StringProperty kategori = new SimpleStringProperty();
    private final IntegerProperty stok = new SimpleIntegerProperty();
    private final DoubleProperty fiyat = new SimpleDoubleProperty();

    public Ilac(String barkod, String ad, String kategori, int stok, double fiyat) {
        this.barkod.set(barkod);
        this.ad.set(ad);
        this.kategori.set(kategori);
        this.stok.set(stok);
        this.fiyat.set(fiyat);
    }

    public StringProperty barkodProperty() {
        return barkod;
    }

    public StringProperty adProperty() {
        return ad;
    }

    public StringProperty kategoriProperty() {
        return kategori;
    }

    public IntegerProperty stokProperty() {
        return stok;
    }

    public DoubleProperty fiyatProperty() {
        return fiyat;
    }
}
