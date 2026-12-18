package com.rental.model;

import java.math.BigDecimal;

public class DetailSewa {
    private int id;
    private int transaksiId;
    private int kameraId;
    private Integer aksesorisId;
    private int jumlahHari;
    private BigDecimal subtotal;
    private BigDecimal denda;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTransaksiId() { return transaksiId; }
    public void setTransaksiId(int transaksiId) { this.transaksiId = transaksiId; }
    public int getKameraId() { return kameraId; }
    public void setKameraId(int kameraId) { this.kameraId = kameraId; }
    public Integer getAksesorisId() { return aksesorisId; }
    public void setAksesorisId(Integer aksesorisId) { this.aksesorisId = aksesorisId; }
    public int getJumlahHari() { return jumlahHari; }
    public void setJumlahHari(int jumlahHari) { this.jumlahHari = jumlahHari; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    public BigDecimal getDenda() { return denda; }
    public void setDenda(BigDecimal denda) { this.denda = denda; }
}