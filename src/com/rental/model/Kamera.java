package com.rental.model;

import java.math.BigDecimal;

public class Kamera {
    private int id;
    private String kodeUnit;
    private String merekModel;
    private String kategori;
    private BigDecimal tarifHarian;
    private String status;

    public Kamera() {
    }

    public Kamera(int id, String kodeUnit, String merekModel, String kategori, BigDecimal tarifHarian, String status) {
        this.id = id;
        this.kodeUnit = kodeUnit;
        this.merekModel = merekModel;
        this.kategori = kategori;
        this.tarifHarian = tarifHarian;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodeUnit() { return kodeUnit; }
    public void setKodeUnit(String kodeUnit) { this.kodeUnit = kodeUnit; }
    public String getMerekModel() { return merekModel; }
    public void setMerekModel(String merekModel) { this.merekModel = merekModel; }
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public BigDecimal getTarifHarian() { return tarifHarian; }
    public void setTarifHarian(BigDecimal tarifHarian) { this.tarifHarian = tarifHarian; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}