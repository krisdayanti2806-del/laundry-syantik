package data;

import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Penyimpanan data sementara (di memori). Nanti diganti dengan database + class DAO.
 */
public class DataStore {
    private static final DataStore INSTANCE = new DataStore();

    public static DataStore get() {
        return INSTANCE;
    }

    private final List<Pengguna> daftarPengguna = new ArrayList<>();
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();
    private final List<Layanan> daftarLayanan = new ArrayList<>();
    private final List<Pesanan> daftarPesanan = new ArrayList<>();

    private int idPenggunaBerikut = 1;
    private int idPelangganBerikut = 1;
    private int idLayananBerikut = 1;
    private int idPembayaranBerikut = 1;
    private int noNotaBerikut = 1;

    private DataStore() {
        // Akun awal
        daftarPengguna.add(new Admin(idPenggunaBerikut++, "Admin Laundry", "admin", "admin123"));
        daftarPengguna.add(new Karyawan(idPenggunaBerikut++, "Sari", "sari", "sari123"));

        // Daftar layanan (sesuai tabel contoh data layanan di dokumen)
        tambahLayanan("Cuci Kering", "kg", 6000, 3);
        tambahLayanan("Cuci Setrika", "kg", 8000, 2);
        tambahLayanan("Setrika Saja", "kg", 4000, 1);
        tambahLayanan("Cuci Express", "kg", 10000, 1);
        tambahLayanan("Cuci Bed Cover", "item", 25000, 3);
        tambahLayanan("Cuci Selimut", "item", 20000, 3);
        tambahLayanan("Cuci Boneka", "item", 20000, 3);
        tambahLayanan("Cuci Jas/Gaun", "item", 25000, 5);
        tambahLayanan("Paket Bulanan", "paket/bulan", 200000, 30);

        // Contoh pelanggan
        Pelanggan ani = tambahPelanggan("Ani Rahma", "081234567890", "Jl. Melati");
        Pelanggan budi = tambahPelanggan("Budi Santoso", "081298765432", "Jl. Kenanga");
        Pelanggan siti = tambahPelanggan("Siti Aminah", "081277665544", "Jl. Anggrek");

        // Contoh pesanan (hapus bagian ini kalau mau mulai dari data kosong)
        Karyawan sari = (Karyawan) daftarPengguna.get(1);
        buatContoh(sari, ani, daftarLayanan.get(1), 3, StatusCucian.DITERIMA);
        buatContoh(sari, budi, daftarLayanan.get(0), 5, StatusCucian.DIPROSES);
        buatContoh(sari, siti, daftarLayanan.get(2), 2, StatusCucian.SELESAI);
    }

    private void buatContoh(Karyawan k, Pelanggan p, Layanan l, double jumlah, StatusCucian status) {
        Pesanan ps = k.inputPesanan(nomorNotaBaru(), p);
        ps.tambahDetail(l, jumlah);
        ps.ubahStatus(status);
        daftarPesanan.add(ps);
    }

    // ---------- Pengguna ----------
    public Pengguna login(String username, String password) {
        for (Pengguna p : daftarPengguna) {
            if (p.login(username, password)) {
                return p;
            }
        }
        return null;
    }

    public List<Pengguna> getDaftarPengguna() {
        return new ArrayList<>(daftarPengguna);
    }

    public Pengguna tambahPengguna(String nama, String username, String password, String peran) {
        for (Pengguna p : daftarPengguna) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                throw new IllegalArgumentException("Username sudah dipakai.");
            }
        }
        Pengguna baru;
        if ("Admin".equals(peran)) {
            baru = new Admin(idPenggunaBerikut++, nama, username, password);
        } else {
            baru = new Karyawan(idPenggunaBerikut++, nama, username, password);
        }
        daftarPengguna.add(baru);
        return baru;
    }

    public void hapusPengguna(Pengguna p) {
        daftarPengguna.remove(p);
    }

    // ---------- Pelanggan ----------
    public List<Pelanggan> getDaftarPelanggan() {
        return new ArrayList<>(daftarPelanggan);
    }

    public Pelanggan tambahPelanggan(String nama, String noHp, String alamat) {
        Pelanggan p = new Pelanggan(idPelangganBerikut++, nama, noHp, alamat);
        daftarPelanggan.add(p);
        return p;
    }

    public void hapusPelanggan(Pelanggan p) {
        for (Pesanan ps : daftarPesanan) {
            if (ps.getPelanggan() == p) {
                throw new IllegalStateException("Pelanggan tidak dapat dihapus karena sudah memiliki pesanan.");
            }
        }
        daftarPelanggan.remove(p);
    }

    // ---------- Layanan ----------
    public List<Layanan> getDaftarLayanan() {
        return new ArrayList<>(daftarLayanan);
    }

    public Layanan tambahLayanan(String nama, String satuan, double harga, int durasiHari) {
        Layanan l = new Layanan(idLayananBerikut++, nama, satuan, harga, durasiHari);
        daftarLayanan.add(l);
        return l;
    }

    public void hapusLayanan(Layanan l) {
        for (Pesanan ps : daftarPesanan) {
            for (DetailPesanan d : ps.getDaftarDetail()) {
                if (d.getLayanan() == l) {
                    throw new IllegalStateException("Layanan tidak dapat dihapus karena sudah dipakai pada pesanan.");
                }
            }
        }
        daftarLayanan.remove(l);
    }

    // ---------- Pesanan ----------
    public List<Pesanan> getDaftarPesanan() {
        return new ArrayList<>(daftarPesanan);
    }

    public void tambahPesanan(Pesanan p) {
        daftarPesanan.add(p);
    }

    public String nomorNotaBaru() {
        return String.format("L%03d", noNotaBerikut++);
    }

    public int idPembayaranBaru() {
        return idPembayaranBerikut++;
    }
}
