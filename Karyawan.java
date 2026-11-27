package model;

import java.util.List;

public class Karyawan extends Pengguna {

    public Karyawan(int idPengguna, String nama, String username, String password) {
        super(idPengguna, nama, username, password, "Karyawan");
    }

    // Membuat pesanan baru (status awal "Diterima"), dicatat oleh karyawan ini
    public Pesanan inputPesanan(String noNota, Pelanggan pelanggan) {
        return new Pesanan(noNota, pelanggan, this);
    }

    public Pesanan cariPesanan(String noNota, List<Pesanan> daftarPesanan) {
        for (Pesanan p : daftarPesanan) {
            if (p.getNoNota().equalsIgnoreCase(noNota)) {
                return p;
            }
        }
        return null;
    }

    public void perbaruiStatus(Pesanan pesanan, StatusCucian statusBaru) {
        pesanan.ubahStatus(statusBaru);
    }

    public Pembayaran catatPembayaran(int idPembayaran, Pesanan pesanan, double jumlahBayar, String metode) {
        Pembayaran pembayaran = new Pembayaran(idPembayaran, jumlahBayar, metode);
        pembayaran.catat();
        pesanan.setPembayaran(pembayaran);
        return pembayaran;
    }
}
