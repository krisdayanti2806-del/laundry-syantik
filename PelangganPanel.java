package view;

import data.DataStore;
import model.Pelanggan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PelangganPanel extends Halaman {
    private final Tema.Kolom txtCari = new Tema.Kolom("Cari nama atau nomor HP...");
    private final DefaultTableModel model =
            Tema.modelTabel("No", "Nama Pelanggan", "No. HP", "Alamat");
    private final JTable tabel = Tema.tabel(model);
    private final List<Pelanggan> tampil = new ArrayList<>();

    public PelangganPanel() {
        super("Data Pelanggan");
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.lebarKolom(tabel, 0, 50);

        JPanel atas = new JPanel(new GridBagLayout());
        atas.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(0, 0, 6, 0);
        atas.add(Tema.labelTebal("Cari Pelanggan"), c);
        c.gridy = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 0, 0, 16);
        atas.add(txtCari, c);
        Tema.Tombol btnTambah = Tema.utama("+ Tambah Pelanggan");
        btnTambah.addActionListener(e -> tambah());
        c.gridx = 1;
        c.weightx = 0;
        c.fill = GridBagConstraints.NONE;
        c.insets = new Insets(0, 0, 0, 0);
        atas.add(btnTambah, c);

        Tema.onUbah(txtCari, this::muat);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bawah.setOpaque(false);
        Tema.Tombol btnUbah = Tema.outline("Ubah");
        btnUbah.addActionListener(e -> ubah());
        Tema.Tombol btnHapus = Tema.outline("Hapus");
        btnHapus.addActionListener(e -> hapus());
        bawah.add(btnUbah);
        bawah.add(btnHapus);

        JPanel konten = new JPanel(new BorderLayout(0, 16));
        konten.setOpaque(false);
        konten.add(atas, BorderLayout.NORTH);
        konten.add(Tema.scroll(tabel), BorderLayout.CENTER);
        konten.add(bawah, BorderLayout.SOUTH);
        setIsi(konten);
    }

    private void muat() {
        String kunci = txtCari.getText().trim().toLowerCase();
        tampil.clear();
        model.setRowCount(0);
        int no = 1;
        for (Pelanggan p : DataStore.get().getDaftarPelanggan()) {
            if (kunci.isEmpty() || p.getNama().toLowerCase().contains(kunci) || p.getNoHp().contains(kunci)) {
                tampil.add(p);
                model.addRow(new Object[]{no++, p.getNama(), p.getNoHp(), p.getAlamat()});
            }
        }
    }

    private Pelanggan terpilih() {
        int r = tabel.getSelectedRow();
        if (r < 0 || r >= tampil.size()) {
            Tema.error(this, "Pilih pelanggan di tabel terlebih dahulu.");
            return null;
        }
        return tampil.get(r);
    }

    private void tambah() {
        if (PelangganDialog.tampil(this, null) != null) {
            muat();
        }
    }

    private void ubah() {
        Pelanggan p = terpilih();
        if (p != null && PelangganDialog.tampil(this, p) != null) {
            muat();
        }
    }

    private void hapus() {
        Pelanggan p = terpilih();
        if (p == null || !Tema.konfirmasi(this, "Hapus pelanggan \"" + p.getNama() + "\"?")) {
            return;
        }
        try {
            DataStore.get().hapusPelanggan(p);
        } catch (IllegalStateException ex) {
            Tema.error(this, ex.getMessage());
        }
        muat();
    }

    @Override
    public void segarkan() {
        muat();
    }
}
