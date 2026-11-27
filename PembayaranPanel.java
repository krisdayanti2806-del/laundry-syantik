package view;

import data.DataStore;
import model.Karyawan;
import model.Pesanan;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PembayaranPanel extends Halaman {
    private final Karyawan karyawan;
    private final JComboBox<Pesanan> cbNota = Tema.combo();
    private final Tema.Kolom txtTanggal = new Tema.Kolom("DD/MM/YYYY");
    private final Tema.Kolom txtJumlah = new Tema.Kolom("Rp 0");
    private final JComboBox<String> cbMetode = Tema.combo();
    private final JLabel lblTagihan = new JLabel("Rp 0");

    public PembayaranPanel(Karyawan karyawan) {
        super("Pembayaran");
        this.karyawan = karyawan;

        cbNota.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean sel, boolean foc) {
                super.getListCellRendererComponent(list, value, index, sel, foc);
                if (value instanceof Pesanan) {
                    Pesanan p = (Pesanan) value;
                    setText(p.getNoNota() + " - " + p.getPelanggan().getNama());
                } else {
                    setText("Pilih nomor nota");
                    setForeground(Tema.TEKS_ABU);
                }
                return this;
            }
        });
        cbNota.addActionListener(e -> {
            Pesanan p = (Pesanan) cbNota.getSelectedItem();
            if (p == null) {
                lblTagihan.setText("Rp 0");
            } else {
                lblTagihan.setText(Tema.rupiah(p.getTotalHarga()));
                txtJumlah.setText(String.valueOf((long) p.getTotalHarga()));
            }
        });

        cbMetode.addItem("Tunai");
        cbMetode.addItem("Transfer");
        Tema.setPrompt(cbMetode, "Tunai / Transfer");
        cbMetode.setSelectedIndex(-1);

        txtTanggal.setEditable(false);

        Tema.Kartu kartu = new Tema.Kartu(Tema.PUTIH);
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        JPanel grid = new JPanel(new GridLayout(2, 2, 36, 18));
        grid.setOpaque(false);
        grid.add(kolom("Nomor Nota", cbNota));
        grid.add(kolom("Tanggal Bayar", txtTanggal));
        grid.add(kolom("Jumlah Pembayaran", txtJumlah));
        grid.add(kolom("Metode Pembayaran", cbMetode));
        kartu.add(Tema.penuhLebar(grid));
        kartu.add(Box.createVerticalStrut(26));

        Tema.Kartu total = new Tema.Kartu(Tema.ABU_PANEL);
        total.setLayout(new BorderLayout());
        total.add(Tema.labelAbu("Total Tagihan"), BorderLayout.WEST);
        lblTagihan.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTagihan.setForeground(Tema.GELAP);
        total.add(lblTagihan, BorderLayout.EAST);
        kartu.add(Tema.penuhLebar(total));
        kartu.add(Box.createVerticalStrut(26));

        Tema.Tombol btnSimpan = Tema.utama("Simpan Pembayaran");
        btnSimpan.setPreferredSize(new Dimension(300, 44));
        btnSimpan.addActionListener(e -> simpan());
        JPanel tengah = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        tengah.setOpaque(false);
        tengah.add(btnSimpan);
        kartu.add(Tema.penuhLebar(tengah));

        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setOpaque(false);
        pembungkus.add(kartu, BorderLayout.NORTH);
        setIsi(pembungkus);
    }

    private JPanel kolom(String judul, JComponent isi) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.add(Tema.penuhLebar(Tema.labelTebal(judul)));
        p.add(Box.createVerticalStrut(6));
        isi.setPreferredSize(new Dimension(200, 42));
        p.add(Tema.penuhLebar(isi));
        return p;
    }

    private void simpan() {
        Pesanan ps = (Pesanan) cbNota.getSelectedItem();
        if (ps == null) {
            Tema.error(this, "Nomor nota belum dipilih.");
            return;
        }
        String metode = (String) cbMetode.getSelectedItem();
        if (metode == null) {
            Tema.error(this, "Metode pembayaran belum dipilih.");
            return;
        }
        String angka = txtJumlah.getText().replaceAll("[^0-9]", "");
        if (angka.isEmpty()) {
            Tema.error(this, "Jumlah pembayaran belum diisi.");
            return;
        }
        double jumlah;
        try {
            jumlah = Double.parseDouble(angka);
        } catch (NumberFormatException ex) {
            Tema.error(this, "Jumlah pembayaran tidak valid.");
            return;
        }
        if (jumlah <= 0) {
            Tema.error(this, "Jumlah pembayaran harus lebih dari 0.");
            return;
        }
        if (jumlah < ps.getTotalHarga()) {
            Tema.error(this, "Jumlah pembayaran kurang dari total tagihan (" + Tema.rupiah(ps.getTotalHarga()) + ").");
            return;
        }
        karyawan.catatPembayaran(DataStore.get().idPembayaranBaru(), ps, jumlah, metode);
        String pesan = "Pembayaran nota " + ps.getNoNota() + " berhasil dicatat.";
        if (jumlah > ps.getTotalHarga()) {
            pesan += "\nKembalian: " + Tema.rupiah(jumlah - ps.getTotalHarga());
        }
        Tema.info(this, pesan);

        txtJumlah.setText("");
        segarkan();
        cbMetode.setSelectedIndex(-1);
    }

    @Override
    public void segarkan() {
        List<Pesanan> belumBayar = new ArrayList<>();
        for (Pesanan p : DataStore.get().getDaftarPesanan()) {
            if (p.getPembayaran() == null) {
                belumBayar.add(p);
            }
        }
        Tema.isiCombo(cbNota, belumBayar);
        txtTanggal.setText(Tema.tanggal(LocalDate.now()));
    }
}
