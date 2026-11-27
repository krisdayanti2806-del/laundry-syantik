package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Pesanan {
    private String noNota;
    private LocalDate tanggalMasuk;
    private LocalDate tanggalEstimasi;
    private double totalHarga;
    private StatusCucian status;

    private Pelanggan pelanggan;
    private Karyawan karyawan;
    private List<DetailPesanan> daftarDetail = new ArrayList<>(); // komposisi
    private Pembayaran pembayaran; // 0..1

    public Pesanan(String noNota, Pelanggan pelanggan, Karyawan karyawan) {
        this.noNota = noNota;
        this.pelanggan = pelanggan;
        this.karyawan = karyawan;
        this.tanggalMasuk = LocalDate.now();
        this.status = StatusCucian.DITERIMA;
    }

    public void tambahDetail(Layanan layanan, double beratJumlah) {
        daftarDetail.add(new DetailPesanan(layanan, beratJumlah));
        hitungTotal();
        hitungEstimasi();
    }

    public double hitungTotal() {
        totalHarga = 0;
        for (DetailPesanan d : daftarDetail) {
            totalHarga += d.hitungSubtotal();
        }
        return totalHarga;
    }

    // Estimasi = tanggalMasuk + durasi terlama dari layanan yang dipilih
    public LocalDate hitungEstimasi() {
        int durasiTerlama = 0;
        for (DetailPesanan d : daftarDetail) {
            durasiTerlama = Math.max(durasiTerlama, d.getLayanan().getDurasiHari());
        }
        tanggalEstimasi = tanggalMasuk.plusDays(durasiTerlama);
        return tanggalEstimasi;
    }

    // Validasi alur alternatif A3: data belum lengkap
    public void validasi() {
        if (pelanggan == null) {
            throw new IllegalStateException("Pelanggan belum dipilih.");
        }
        if (daftarDetail.isEmpty()) {
            throw new IllegalStateException("Jenis layanan dan berat/jumlah belum diisi.");
        }
    }

    public void ubahStatus(StatusCucian statusBaru) {
        this.status = statusBaru;
    }

    public String cetakNota() {
        validasi();
        StringBuilder sb = new StringBuilder();
        sb.append("==============================\n");
        sb.append("        NOTA LAUNDRY\n");
        sb.append("==============================\n");
        sb.append("No. Nota   : ").append(noNota).append("\n");
        sb.append("Tgl Masuk  : ").append(tanggalMasuk).append("\n");
        sb.append("Pelanggan  : ").append(pelanggan.getNama()).append("\n");
        sb.append("Karyawan   : ").append(karyawan.getNama()).append("\n");
        sb.append("------------------------------\n");
        for (DetailPesanan d : daftarDetail) {
            sb.append(String.format(Locale.forLanguageTag("id-ID"), "%s%n  %.1f %s x Rp %,.0f = Rp %,.0f%n",
                    d.getLayanan().getNamaLayanan(), d.getBeratJumlah(), d.getLayanan().getSatuan(),
                    d.getHargaSatuan(), d.getSubtotal()));
        }
        sb.append("------------------------------\n");
        sb.append(String.format(Locale.forLanguageTag("id-ID"), "TOTAL      : Rp %,.0f%n", totalHarga));
        sb.append("Estimasi   : ").append(tanggalEstimasi).append("\n");
        sb.append("Status     : ").append(status).append("\n");
        sb.append("==============================");
        return sb.toString();
    }

    public String getNoNota() { return noNota; }
    public LocalDate getTanggalMasuk() { return tanggalMasuk; }
    public LocalDate getTanggalEstimasi() { return tanggalEstimasi; }
    public double getTotalHarga() { return totalHarga; }
    public StatusCucian getStatus() { return status; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public Karyawan getKaryawan() { return karyawan; }
    public List<DetailPesanan> getDaftarDetail() { return daftarDetail; }
    public Pembayaran getPembayaran() { return pembayaran; }
    public void setPembayaran(Pembayaran pembayaran) { this.pembayaran = pembayaran; }
}
