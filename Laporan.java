package model;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Locale;

public class Laporan {
    private String periode;
    private LocalDate tanggalAwal;
    private LocalDate tanggalAkhir;
    private int totalTransaksi;
    private double totalPendapatan;

    public void tampilHarian(List<Pesanan> semuaPesanan, LocalDate tanggal) {
        periode = "Harian";
        hitung(semuaPesanan, tanggal, tanggal);
        cetak();
    }

    public void tampilBulanan(List<Pesanan> semuaPesanan, YearMonth bulan) {
        periode = "Bulanan";
        hitung(semuaPesanan, bulan.atDay(1), bulan.atEndOfMonth());
        cetak();
    }

    private void hitung(List<Pesanan> semuaPesanan, LocalDate awal, LocalDate akhir) {
        tanggalAwal = awal;
        tanggalAkhir = akhir;
        totalTransaksi = 0;
        totalPendapatan = 0;
        for (Pesanan p : semuaPesanan) {
            LocalDate tgl = p.getTanggalMasuk();
            if (!tgl.isBefore(awal) && !tgl.isAfter(akhir)) {
                totalTransaksi++;
                totalPendapatan += p.getTotalHarga();
            }
        }
    }

    private void cetak() {
        System.out.println("===== LAPORAN " + periode.toUpperCase() + " =====");
        System.out.println("Periode          : " + tanggalAwal + " s/d " + tanggalAkhir);
        System.out.println("Total transaksi  : " + totalTransaksi);
        System.out.println(String.format(Locale.forLanguageTag("id-ID"),
                "Total pendapatan : Rp %,.0f", totalPendapatan));
    }

    public String getPeriode() { return periode; }
    public LocalDate getTanggalAwal() { return tanggalAwal; }
    public LocalDate getTanggalAkhir() { return tanggalAkhir; }
    public int getTotalTransaksi() { return totalTransaksi; }
    public double getTotalPendapatan() { return totalPendapatan; }
}
