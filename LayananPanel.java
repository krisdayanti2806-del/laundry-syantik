package view;

import data.DataStore;
import model.Layanan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class LayananPanel extends Halaman {
    private final DefaultTableModel model =
            Tema.modelTabel("No", "Jenis Layanan", "Satuan", "Harga", "Durasi");
    private final JTable tabel = Tema.tabel(model);
    private final List<Layanan> tampil = new ArrayList<>();

    public LayananPanel() {
        super("Data Layanan");
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.lebarKolom(tabel, 0, 50);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        atas.setOpaque(false);
        Tema.Tombol btnTambah = Tema.utama("+ Tambah Layanan");
        btnTambah.addActionListener(e -> tambah());
        atas.add(btnTambah);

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
        tampil.clear();
        model.setRowCount(0);
        int no = 1;
        for (Layanan l : DataStore.get().getDaftarLayanan()) {
            tampil.add(l);
            model.addRow(new Object[]{no++, l.getNamaLayanan(), l.getSatuan(),
                    Tema.rupiah(l.getHarga()), l.getDurasiHari() + " hari"});
        }
    }

    private Layanan terpilih() {
        int r = tabel.getSelectedRow();
        if (r < 0 || r >= tampil.size()) {
            Tema.error(this, "Pilih layanan di tabel terlebih dahulu.");
            return null;
        }
        return tampil.get(r);
    }

    private void tambah() {
        if (LayananDialog.tampil(this, null) != null) {
            muat();
        }
    }

    private void ubah() {
        Layanan l = terpilih();
        if (l != null && LayananDialog.tampil(this, l) != null) {
            muat();
        }
    }

    private void hapus() {
        Layanan l = terpilih();
        if (l == null || !Tema.konfirmasi(this, "Hapus layanan \"" + l.getNamaLayanan() + "\"?")) {
            return;
        }
        try {
            DataStore.get().hapusLayanan(l);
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
