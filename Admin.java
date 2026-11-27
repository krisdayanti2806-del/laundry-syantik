package model;

import java.time.LocalDate;
import java.util.List;

public class Admin extends Pengguna {

    public Admin(int idPengguna, String nama, String username, String password) {
        super(idPengguna, nama, username, password, "Admin");
    }

    public void kelolaAkun() {
        System.out.println("[Admin] Membuka menu kelola akun pengguna.");
    }

    public void kelolaLayanan() {
        System.out.println("[Admin] Membuka menu kelola layanan dan harga.");
    }

    public void lihatLaporan(List<Pesanan> semuaPesanan, LocalDate tanggal) {
        new Laporan().tampilHarian(semuaPesanan, tanggal);
    }
}
