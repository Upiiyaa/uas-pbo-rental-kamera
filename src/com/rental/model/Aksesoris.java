package com.rental.model;

import java.math.BigDecimal;

public class Aksesoris {
    private int id;
    private String kodeItem;
    private String namaItem;
    private BigDecimal tarifHarian;
    private int stok;

    public Aksesoris() {
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodeItem() { return kodeItem; }
    public void setKodeItem(String kodeItem) { this.kodeItem = kodeItem; }
    public String getNamaItem() { return namaItem; }
    public void setNamaItem(String namaItem) { this.namaItem = namaItem; }
    public BigDecimal getTarifHarian() { return tarifHarian; }
    public void setTarifHarian(BigDecimal tarifHarian) { this.tarifHarian = tarifHarian; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
}