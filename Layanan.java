package model;

public class Layanan {
    private int idLayanan;
    private String namaLayanan;
    private String satuan;
    private double harga;
    private int durasiHari;

    public Layanan(int idLayanan, String namaLayanan, String satuan, double harga, int durasiHari) {
        this.idLayanan = idLayanan;
        this.namaLayanan = namaLayanan;
        this.satuan = satuan;
        this.harga = harga;
        this.durasiHari = durasiHari;
    }

    // Method tambah(), ubah(), hapus() akan dibuat di LayananDAO saat tahap database.

    public int getIdLayanan() { return idLayanan; }
    public void setIdLayanan(int idLayanan) { this.idLayanan = idLayanan; }
    public String getNamaLayanan() { return namaLayanan; }
    public void setNamaLayanan(String namaLayanan) { this.namaLayanan = namaLayanan; }
    public String getSatuan() { return satuan; }
    public void setSatuan(String satuan) { this.satuan = satuan; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public int getDurasiHari() { return durasiHari; }
    public void setDurasiHari(int durasiHari) { this.durasiHari = durasiHari; }

    @Override
    public String toString() {
        return namaLayanan + " - Rp " + (long) harga + "/" + satuan;
    }
}
