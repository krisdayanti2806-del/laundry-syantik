package view;

import data.DataStore;
import model.Pesanan;
import model.StatusCucian;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class DashboardPanel extends Halaman {
    private final JLabel lblTotal = Tema.angkaBesar("0");
    private final JLabel lblPendapatan = Tema.angkaBesar("Rp 0");
    private final JLabel lblDiproses = Tema.angkaBesar("0");
    private final JLabel lblSelesai = Tema.angkaBesar("0");
    private final DefaultTableModel model =
            Tema.modelTabel("No. Nota", "Pelanggan", "Layanan", "Status", "Tanggal");

    public DashboardPanel() {
        super("Dashboard");

        JPanel konten = new JPanel(new BorderLayout(0, 18));
        konten.setOpaque(false);

        JPanel baris = new JPanel(new GridLayout(1, 4, 20, 0));
        baris.setOpaque(false);
        baris.add(stat("Total Pesanan", lblTotal));
        baris.add(stat("Pendapatan Hari Ini", lblPendapatan));
        baris.add(stat("Diproses", lblDiproses));
        baris.add(stat("Selesai", lblSelesai));
        konten.add(baris, BorderLayout.NORTH);

        JPanel bawah = new JPanel(new BorderLayout(0, 10));
        bawah.setOpaque(false);
        JLabel judul = Tema.labelTebal("Pesanan Terbaru");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bawah.add(judul, BorderLayout.NORTH);
        bawah.add(Tema.scroll(Tema.tabel(model)), BorderLayout.CENTER);
        konten.add(bawah, BorderLayout.CENTER);

        setIsi(konten);
    }

    private Tema.Kartu stat(String judul, JLabel nilai) {
        Tema.Kartu k = new Tema.Kartu(Tema.ABU_PANEL);
        k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));
        JLabel j = Tema.labelAbu(judul);
        j.setAlignmentX(Component.LEFT_ALIGNMENT);
        nilai.setAlignmentX(Component.LEFT_ALIGNMENT);
        k.add(j);
        k.add(Box.createVerticalStrut(14));
        k.add(nilai);
        return k;
    }

    @Override
    public void segarkan() {
        List<Pesanan> semua = DataStore.get().getDaftarPesanan();
        LocalDate hariIni = LocalDate.now();
        double pendapatan = 0;
        int diproses = 0;
        int selesai = 0;
        for (Pesanan p : semua) {
            if (p.getTanggalMasuk().equals(hariIni)) {
                pendapatan += p.getTotalHarga();
            }
            if (p.getStatus() == StatusCucian.DIPROSES) {
                diproses++;
            }
            if (p.getStatus() == StatusCucian.SELESAI) {
                selesai++;
            }
        }
        lblTotal.setText(String.valueOf(semua.size()));
        lblPendapatan.setText(Tema.rupiah(pendapatan));
        lblDiproses.setText(String.valueOf(diproses));
        lblSelesai.setText(String.valueOf(selesai));

        model.setRowCount(0);
        int batas = Math.max(0, semua.size() - 10);
        for (int i = semua.size() - 1; i >= batas; i--) {
            Pesanan p = semua.get(i);
            model.addRow(new Object[]{
                    p.getNoNota(), p.getPelanggan().getNama(), Tema.namaLayanan(p),
                    p.getStatus().toString(), Tema.tanggal(p.getTanggalMasuk())});
        }
    }
}
