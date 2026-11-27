package model;

import java.time.LocalDate;

public class Pembayaran {
    private int idPembayaran;
    private LocalDate tanggalBayar;
    private double jumlahBayar;
    private String metode;

    public Pembayaran(int idPembayaran, double jumlahBayar, String metode) {
        if (jumlahBayar <= 0) {
            throw new IllegalArgumentException("Jumlah bayar harus lebih dari 0.");
        }
        this.idPembayaran = idPembayaran;
        this.jumlahBayar = jumlahBayar;
        this.metode = metode;
    }

    public void catat() {
        this.tanggalBayar = LocalDate.now();
        System.out.println("Pembayaran Rp " + (long) jumlahBayar + " (" + metode + ") dicatat pada " + tanggalBayar);
    }

    public int getIdPembayaran() { return idPembayaran; }
    public LocalDate getTanggalBayar() { return tanggalBayar; }
    public double getJumlahBayar() { return jumlahBayar; }
    public String getMetode() { return metode; }
}
