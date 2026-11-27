package view;

import data.DataStore;
import model.Pelanggan;

import javax.swing.*;
import java.awt.*;

public final class PelangganDialog {
    private PelangganDialog() {
    }

    /** Tambah (lama == null) atau ubah pelanggan. Mengembalikan null jika dibatalkan. */
    public static Pelanggan tampil(Component parent, Pelanggan lama) {
        JTextField nama = new JTextField(lama == null ? "" : lama.getNama(), 22);
        JTextField hp = new JTextField(lama == null ? "" : lama.getNoHp());
        JTextField alamat = new JTextField(lama == null ? "" : lama.getAlamat());

        JPanel p = new JPanel(new GridLayout(0, 1, 0, 6));
        p.add(new JLabel("Nama Pelanggan"));
        p.add(nama);
        p.add(new JLabel("No. HP"));
        p.add(hp);
        p.add(new JLabel("Alamat"));
        p.add(alamat);

        while (true) {
            int r = JOptionPane.showConfirmDialog(parent, p,
                    lama == null ? "Tambah Pelanggan" : "Ubah Pelanggan",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r != JOptionPane.OK_OPTION) {
                return null;
            }
            String n = nama.getText().trim();
            String h = hp.getText().trim();
            String a = alamat.getText().trim();
            if (n.isEmpty() || h.isEmpty()) {
                Tema.error(parent, "Nama dan No. HP wajib diisi.");
                continue;
            }
            if (!h.matches("\\d{8,15}")) {
                Tema.error(parent, "No. HP harus berupa angka (8-15 digit).");
                continue;
            }
            if (lama == null) {
                return DataStore.get().tambahPelanggan(n, h, a);
            }
            lama.setNama(n);
            lama.setNoHp(h);
            lama.setAlamat(a);
            return lama;
        }
    }
}
