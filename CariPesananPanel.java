package view;

import data.DataStore;
import model.Karyawan;
import model.Pesanan;
import model.StatusCucian;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CariPesananPanel extends Halaman {
    private final Karyawan karyawan;
    private final Tema.Kolom txtNota = new Tema.Kolom("Masukkan nomor nota...");
    private final DefaultTableModel model =
            Tema.modelTabel("No. Nota", "Pelanggan", "Layanan", "Status Cucian");
    private final JTable tabel = Tema.tabel(model);
    private final JComboBox<StatusCucian> cbStatus = Tema.combo();
    private final List<Pesanan> tampil = new ArrayList<>();

    public CariPesananPanel(Karyawan karyawan, Consumer<String> pindah) {
        super("Cari Pesanan & Ubah Status");
        this.karyawan = karyawan;
        for (StatusCucian s : StatusCucian.values()) {
            cbStatus.addItem(s);
        }

        // baris pencarian
        JPanel atas = new JPanel(new GridBagLayout());
        atas.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(0, 0, 6, 0);
        atas.add(Tema.labelTebal("Nomor Nota"), c);

        Tema.Tombol btnCari = Tema.utama("Cari Pesanan");
        btnCari.addActionListener(e -> cari(true));
        txtNota.addActionListener(e -> cari(true));
        Tema.Tombol btnBaru = Tema.outline("Pesanan Baru");
        btnBaru.addActionListener(e -> pindah.accept("Pesanan"));

        c.gridy = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 0, 0, 12);
        atas.add(txtNota, c);
        c.gridx = 1;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        atas.add(btnCari, c);
        c.gridx = 2;
        c.insets = new Insets(0, 0, 0, 0);
        atas.add(btnBaru, c);

        // kartu ubah status
        Tema.Kartu info = new Tema.Kartu(Tema.ABU_PANEL);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel alur = Tema.labelTebal("Status:   Diterima  \u2192  Diproses  \u2192  Selesai  \u2192  Diambil");
        alur.setFont(new Font("Segoe UI", Font.BOLD, 15));
        JLabel hint = Tema.labelAbu("Pilih pesanan di tabel, pilih status terbaru, lalu tekan Perbarui.");
        JPanel aksi = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        aksi.setOpaque(false);
        Tema.Tombol btnPerbarui = Tema.utama("Perbarui");
        btnPerbarui.addActionListener(e -> perbarui());
        aksi.add(cbStatus);
        aksi.add(btnPerbarui);
        info.add(Tema.penuhLebar(alur));
        info.add(Box.createVerticalStrut(10));
        info.add(Tema.penuhLebar(hint));
        info.add(Box.createVerticalStrut(12));
        info.add(Tema.penuhLebar(aksi));

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) {
                return;
            }
            int r = tabel.getSelectedRow();
            if (r >= 0 && r < tampil.size()) {
                cbStatus.setSelectedItem(tampil.get(r).getStatus());
            }
        });

        JPanel konten = new JPanel(new BorderLayout(0, 16));
        konten.setOpaque(false);
        konten.add(atas, BorderLayout.NORTH);
        konten.add(Tema.scroll(tabel), BorderLayout.CENTER);
        konten.add(info, BorderLayout.SOUTH);
        setIsi(konten);
    }

    private void cari(boolean beriPesan) {
        String kunci = txtNota.getText().trim().toLowerCase();
        tampil.clear();
        model.setRowCount(0);
        List<Pesanan> semua = DataStore.get().getDaftarPesanan();
        for (int i = semua.size() - 1; i >= 0; i--) {
            Pesanan p = semua.get(i);
            if (kunci.isEmpty() || p.getNoNota().toLowerCase().contains(kunci)) {
                tampil.add(p);
            }
        }
        for (Pesanan p : tampil) {
            model.addRow(new Object[]{
                    p.getNoNota(), p.getPelanggan().getNama(), Tema.namaLayanan(p), p.getStatus().toString()});
        }
        if (beriPesan && tampil.isEmpty() && !kunci.isEmpty()) {
            Tema.info(this, "Pesanan dengan nomor nota \"" + txtNota.getText().trim() + "\" tidak ditemukan.");
        }
    }

    private void perbarui() {
        int r = tabel.getSelectedRow();
        if (r < 0 || r >= tampil.size()) {
            Tema.error(this, "Pilih pesanan di tabel terlebih dahulu.");
            return;
        }
        Pesanan ps = tampil.get(r);
        StatusCucian baru = (StatusCucian) cbStatus.getSelectedItem();
        if (baru == null) {
            return;
        }
        if (baru == ps.getStatus()) {
            Tema.info(this, "Status pesanan " + ps.getNoNota() + " sudah " + baru + ".");
            return;
        }
        if (baru.ordinal() < ps.getStatus().ordinal()) {
            Tema.error(this, "Status tidak boleh mundur dari " + ps.getStatus() + ".");
            return;
        }
        karyawan.perbaruiStatus(ps, baru);
        cari(false);
        Tema.info(this, "Status pesanan " + ps.getNoNota() + " diperbarui menjadi " + baru + ".");
    }

    @Override
    public void segarkan() {
        cari(false);
    }
}
