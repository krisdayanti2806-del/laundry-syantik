package view;

import data.DataStore;
import model.Laporan;
import model.Pesanan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;

public class LaporanPanel extends Halaman {
    private boolean harian = true;
    private final Tema.Tombol btnHarian = Tema.utama("Harian");
    private final Tema.Tombol btnBulanan = Tema.outline("Bulanan");
    private final Tema.Kolom txtPeriode = new Tema.Kolom("");
    private final JLabel lblFormat = Tema.labelAbu("Format: DD/MM/YYYY");
    private final JLabel lblTransaksi = Tema.angkaBesar("0");
    private final JLabel lblPendapatan = Tema.angkaBesar("Rp 0");
    private final DefaultTableModel model =
            Tema.modelTabel("No", "No. Nota", "Pelanggan", "Total", "Status");

    public LaporanPanel() {
        super("Laporan Transaksi");

        JPanel atas = new JPanel();
        atas.setLayout(new BoxLayout(atas, BoxLayout.Y_AXIS));
        atas.setOpaque(false);

        Tema.Kartu periode = new Tema.Kartu(Tema.ABU_PANEL);
        periode.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 4));
        btnHarian.setPreferredSize(new Dimension(130, 42));
        btnBulanan.setPreferredSize(new Dimension(130, 42));
        btnHarian.addActionListener(e -> pilih(true));
        btnBulanan.addActionListener(e -> pilih(false));
        txtPeriode.setPreferredSize(new Dimension(150, 42));
        Tema.Tombol btnTampil = Tema.utama("Tampilkan");
        btnTampil.setPreferredSize(new Dimension(140, 42));
        btnTampil.addActionListener(e -> tampilkan(true));
        txtPeriode.addActionListener(e -> tampilkan(true));
        periode.add(Tema.labelTebal("Periode Laporan"));
        periode.add(btnHarian);
        periode.add(btnBulanan);
        periode.add(txtPeriode);
        periode.add(btnTampil);
        periode.add(lblFormat);
        atas.add(Tema.penuhLebar(periode));
        atas.add(Box.createVerticalStrut(18));

        JLabel judul = Tema.labelTebal("Ringkasan Pendapatan");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        atas.add(Tema.penuhLebar(judul));
        atas.add(Box.createVerticalStrut(10));

        JPanel statBaris = new JPanel(new GridLayout(1, 2, 20, 0));
        statBaris.setOpaque(false);
        statBaris.add(stat("Total Transaksi", lblTransaksi));
        statBaris.add(stat("Total Pendapatan", lblPendapatan));
        atas.add(Tema.penuhLebar(statBaris));
        atas.add(Box.createVerticalStrut(18));

        JPanel konten = new JPanel(new BorderLayout());
        konten.setOpaque(false);
        konten.add(atas, BorderLayout.NORTH);
        JTable tabel = Tema.tabel(model);
        Tema.lebarKolom(tabel, 0, 50);
        konten.add(Tema.scroll(tabel), BorderLayout.CENTER);
        setIsi(konten);

        pilih(true);
    }

    private Tema.Kartu stat(String judul, JLabel nilai) {
        Tema.Kartu k = new Tema.Kartu(Tema.ABU_PANEL);
        k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));
        JLabel j = Tema.labelAbu(judul);
        j.setAlignmentX(Component.LEFT_ALIGNMENT);
        nilai.setAlignmentX(Component.LEFT_ALIGNMENT);
        k.add(j);
        k.add(Box.createVerticalStrut(10));
        k.add(nilai);
        return k;
    }

    private void pilih(boolean h) {
        harian = h;
        btnHarian.setGaya(h ? Tema.Tombol.Gaya.UTAMA : Tema.Tombol.Gaya.OUTLINE);
        btnBulanan.setGaya(h ? Tema.Tombol.Gaya.OUTLINE : Tema.Tombol.Gaya.UTAMA);
        txtPeriode.setText(h ? Tema.tanggal(LocalDate.now()) : YearMonth.now().format(Tema.FORMAT_BLN));
        lblFormat.setText(h ? "Format: DD/MM/YYYY" : "Format: MM/YYYY");
        tampilkan(false);
    }

    private void tampilkan(boolean beriPesan) {
        List<Pesanan> semua = DataStore.get().getDaftarPesanan();
        Laporan lap = new Laporan();
        try {
            String teks = txtPeriode.getText().trim();
            if (harian) {
                lap.tampilHarian(semua, LocalDate.parse(teks, Tema.FORMAT_TGL));
            } else {
                lap.tampilBulanan(semua, YearMonth.parse(teks, Tema.FORMAT_BLN));
            }
        } catch (DateTimeParseException ex) {
            if (beriPesan) {
                Tema.error(this, "Format periode tidak valid. Gunakan " + (harian ? "DD/MM/YYYY" : "MM/YYYY") + ".");
            }
            return;
        }
        lblTransaksi.setText(String.valueOf(lap.getTotalTransaksi()));
        lblPendapatan.setText(Tema.rupiah(lap.getTotalPendapatan()));

        model.setRowCount(0);
        int no = 1;
        for (Pesanan p : semua) {
            LocalDate t = p.getTanggalMasuk();
            if (!t.isBefore(lap.getTanggalAwal()) && !t.isAfter(lap.getTanggalAkhir())) {
                model.addRow(new Object[]{no++, p.getNoNota(), p.getPelanggan().getNama(),
                        Tema.rupiah(p.getTotalHarga()), p.getStatus().toString()});
            }
        }
    }

    @Override
    public void segarkan() {
        tampilkan(false);
    }
}
