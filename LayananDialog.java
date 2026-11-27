package view;

import data.DataStore;
import model.Layanan;

import javax.swing.*;
import java.awt.*;

public final class LayananDialog {
    private LayananDialog() {
    }

    /** Tambah (lama == null) atau ubah layanan. Mengembalikan null jika dibatalkan. */
    public static Layanan tampil(Component parent, Layanan lama) {
        JTextField nama = new JTextField(lama == null ? "" : lama.getNamaLayanan(), 22);
        JComboBox<String> satuan = new JComboBox<>(new String[]{"kg", "item", "paket/bulan"});
        satuan.setEditable(true);
        if (lama != null) {
            satuan.setSelectedItem(lama.getSatuan());
        }
        JTextField harga = new JTextField(lama == null ? "" : String.valueOf((long) lama.getHarga()));
        JTextField durasi = new JTextField(lama == null ? "" : String.valueOf(lama.getDurasiHari()));

        JPanel p = new JPanel(new GridLayout(0, 1, 0, 6));
        p.add(new JLabel("Jenis Layanan"));
        p.add(nama);
        p.add(new JLabel("Satuan"));
        p.add(satuan);
        p.add(new JLabel("Harga (Rp)"));
        p.add(harga);
        p.add(new JLabel("Durasi pengerjaan (hari)"));
        p.add(durasi);

        while (true) {
            int r = JOptionPane.showConfirmDialog(parent, p,
                    lama == null ? "Tambah Layanan" : "Ubah Layanan",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r != JOptionPane.OK_OPTION) {
                return null;
            }
            String n = nama.getText().trim();
            String s = String.valueOf(satuan.getSelectedItem()).trim();
            if (n.isEmpty() || s.isEmpty()) {
                Tema.error(parent, "Jenis layanan dan satuan wajib diisi.");
                continue;
            }
            double h;
            int d;
            try {
                h = Double.parseDouble(harga.getText().trim());
                d = Integer.parseInt(durasi.getText().trim());
            } catch (NumberFormatException ex) {
                Tema.error(parent, "Harga dan durasi harus berupa angka.");
                continue;
            }
            if (h <= 0 || d <= 0) {
                Tema.error(parent, "Harga dan durasi harus lebih dari 0.");
                continue;
            }
            if (lama == null) {
                return DataStore.get().tambahLayanan(n, s, h, d);
            }
            lama.setNamaLayanan(n);
            lama.setSatuan(s);
            lama.setHarga(h);
            lama.setDurasiHari(d);
            return lama;
        }
    }
}
