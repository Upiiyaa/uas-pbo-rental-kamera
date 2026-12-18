package com.rental.model;

public class Pelanggan {
    private int id;
    private String kodePelanggan;
    private String nama;
    private String noHp;
    private String alamat;
    private String noIdentitas;

    public Pelanggan() {
    }

    public Pelanggan(int id, String kodePelanggan, String nama, String noHp, String alamat, String noIdentitas) {
        this.id = id;
        this.kodePelanggan = kodePelanggan;
        this.nama = nama;
        this.noHp = noHp;
        this.alamat = alamat;
        this.noIdentitas = noIdentitas;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getKodePelanggan() { return kodePelanggan; }
    public void setKodePelanggan(String kodePelanggan) { this.kodePelanggan = kodePelanggan; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getNoIdentitas() { return noIdentitas; }
    public void setNoIdentitas(String noIdentitas) { this.noIdentitas = noIdentitas; }
}