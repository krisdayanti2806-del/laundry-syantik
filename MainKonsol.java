import model.*;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class MainKonsol {
    public static void main(String[] args) {
        // Data awal
        Admin admin = new Admin(1, "Admin Laundry", "admin", "admin123");
        Karyawan karyawan = new Karyawan(2, "Sari", "sari", "sari123");

        Layanan cuciSetrika = new Layanan(1, "Cuci Setrika", "kg", 8000, 2);
        Layanan bedCover = new Layanan(2, "Cuci Bed Cover", "item", 25000, 3);

        Pelanggan pelanggan = new Pelanggan(1, "Budi", "081234567890", "Palembang");

        List<Pesanan> daftarPesanan = new ArrayList<>();

        // Tes login
        System.out.println("Login karyawan: " + karyawan.login("sari", "sari123"));
        System.out.println("Login salah   : " + karyawan.login("sari", "salah"));

        // Input pesanan (alur normal)
        Pesanan pesanan = karyawan.inputPesanan("NOTA-001", pelanggan);
        pesanan.tambahDetail(cuciSetrika, 3.5);
        pesanan.tambahDetail(bedCover, 1);
        daftarPesanan.add(pesanan);
        System.out.println(pesanan.cetakNota());

        // Tes validasi A2: berat negatif
        try {
            pesanan.tambahDetail(cuciSetrika, -2);
        } catch (IllegalArgumentException e) {
            System.out.println("\nError A2: " + e.getMessage());
        }

        // Tes validasi A3: pesanan kosong
        try {
            karyawan.inputPesanan("NOTA-002", pelanggan).cetakNota();
        } catch (IllegalStateException e) {
            System.out.println("Error A3: " + e.getMessage());
        }

        // Update status
        System.out.println();
        karyawan.perbaruiStatus(pesanan, StatusCucian.DIPROSES);
        karyawan.perbaruiStatus(pesanan, StatusCucian.SELESAI);

        // Cari pesanan lewat nomor nota, lalu tandai diambil
        Pesanan ditemukan = karyawan.cariPesanan("NOTA-001", daftarPesanan);
        if (ditemukan != null) {
            karyawan.perbaruiStatus(ditemukan, StatusCucian.DIAMBIL);
            System.out.println("Status " + ditemukan.getNoNota() + ": " + ditemukan.getStatus());
            karyawan.catatPembayaran(1, ditemukan, ditemukan.getTotalHarga(), "Tunai");
        }

        // Laporan
        System.out.println();
        admin.lihatLaporan(daftarPesanan, LocalDate.now());
        new Laporan().tampilBulanan(daftarPesanan, YearMonth.now());
    }
}
