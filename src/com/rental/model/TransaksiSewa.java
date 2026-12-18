package com.rental.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TransaksiSewa {
    private int id;
    private String kodeTransaksi;
    private int pelangganId;
    private LocalDate tglSewa;
    private LocalDate tglJatuhTempo;
    private LocalDate tglKembali;
    private String statusTransaksi;
    private BigDecimal totalBiaya;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodeTransaksi() { return kodeTransaksi; }
    public void setKodeTransaksi(String kodeTransaksi) { this.kodeTransaksi = kodeTransaksi; }
    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int pelangganId) { this.pelangganId = pelangganId; }
    public LocalDate getTglSewa() { return tglSewa; }
    public void setTglSewa(LocalDate tglSewa) { this.tglSewa = tglSewa; }
    public LocalDate getTglJatuhTempo() { return tglJatuhTempo; }
    public void setTglJatuhTempo(LocalDate tglJatuhTempo) { this.tglJatuhTempo = tglJatuhTempo; }
    public LocalDate getTglKembali() { return tglKembali; }
    public void setTglKembali(LocalDate tglKembali) { this.tglKembali = tglKembali; }
    public String getStatusTransaksi() { return statusTransaksi; }
    public void setStatusTransaksi(String statusTransaksi) { this.statusTransaksi = statusTransaksi; }
    public BigDecimal getTotalBiaya() { return totalBiaya; }
    public void setTotalBiaya(BigDecimal totalBiaya) { this.totalBiaya = totalBiaya; }
}