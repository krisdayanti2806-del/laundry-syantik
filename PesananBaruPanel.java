package view;

import data.DataStore;
import model.DetailPesanan;
import model.Karyawan;
import model.Layanan;
import model.Pelanggan;
import model.Pesanan;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.function.Consumer;

/** Use case "Input Pesanan" (alur normal + alur alternatif A1-A4). */
public class PesananBaruPanel extends Halaman {
    private final Karyawan karyawan;
    private final JComboBox<Pelanggan> cbPelanggan = Tema.combo();
    private final JComboBox<Layanan> cbLayanan = Tema.combo();
    private final Tema.Kolom txtJumlah = new Tema.Kolom("Masukkan berat atau jumlah");
    private final JLabel lblHarga = new JLabel("Rp 0");
    private final JLabel lblTotal = new JLabel("Rp 0");
    private final JLabel lblEstimasi = new JLabel("-");
    private Pesanan pesananTerakhir;

    public PesananBaruPanel(Karyawan karyawan, Consumer<String> pindah) {
        super("Form Pesanan Baru");
        this.karyawan = karyawan;
        Tema.setPrompt(cbPelanggan, "Pilih pelanggan");
        Tema.setPrompt(cbLayanan, "Pilih layanan");

        JPanel konten = new JPanel(new BorderLayout(0, 14));
        konten.setOpaque(false);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        atas.setOpaque(false);
        Tema.Tombol btnCari = Tema.outline("Cari Pesanan / Ubah Status");
        btnCari.addActionListener(e -> pindah.accept("Pesanan:cari"));
        atas.add(btnCari);
        konten.add(atas, BorderLayout.NORTH);

        JPanel dua = new JPanel(new GridLayout(1, 2, 32, 0));
        dua.setOpaque(false);
        dua.add(buatFormKiri());
        dua.add(buatRincian());
        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setOpaque(false);
        pembungkus.add(dua, BorderLayout.NORTH);
        konten.add(pembungkus, BorderLayout.CENTER);

        setIsi(konten);
    }

    private JPanel buatFormKiri() {
        Tema.Kartu k = new Tema.Kartu(Tema.PUTIH);
        k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));

        k.add(Tema.penuhLebar(Tema.labelTebal("Pelanggan")));
        k.add(Box.createVerticalStrut(6));
        JPanel barisPel = new JPanel(new BorderLayout(8, 0));
        barisPel.setOpaque(false);
        barisPel.add(cbPelanggan, BorderLayout.CENTER);
        Tema.Tombol btnBaru = Tema.outline("+ Baru");
        btnBaru.addActionListener(e -> tambahPelangganBaru());
        barisPel.add(btnBaru, BorderLayout.EAST);
        k.add(Tema.penuhLebar(barisPel));
        k.add(Box.createVerticalStrut(14));

        k.add(Tema.penuhLebar(Tema.labelTebal("Layanan")));
        k.add(Box.createVerticalStrut(6));
        k.add(Tema.penuhLebar(cbLayanan));
        k.add(Box.createVerticalStrut(14));

        k.add(Tema.penuhLebar(Tema.labelTebal("Berat / Jumlah")));
        k.add(Box.createVerticalStrut(6));
        k.add(Tema.penuhLebar(txtJumlah));
        k.add(Box.createVerticalStrut(24));

        Tema.Tombol btnHitung = Tema.utama("Hitung Total");
        btnHitung.addActionListener(e -> hitungTampil());
        k.add(Tema.penuhLebar(btnHitung));
        k.add(Box.createVerticalStrut(10));

        Tema.Tombol btnBatal = Tema.outline("Batal");
        btnBatal.addActionListener(e -> bersihkan());
        k.add(Tema.penuhLebar(btnBatal));
        return k;
    }

    private JPanel buatRincian() {
        Tema.Kartu k = new Tema.Kartu(Tema.ABU_PANEL);
        k.setLayout(new BoxLayout(k, BoxLayout.Y_AXIS));

        JLabel judul = Tema.labelTebal("Rincian Pesanan");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        k.add(Tema.penuhLebar(judul));
        k.add(Box.createVerticalStrut(24));
        k.add(baris("Harga Layanan", lblHarga));
        k.add(Box.createVerticalStrut(22));
        k.add(baris("Total Harga", lblTotal));
        k.add(Box.createVerticalStrut(22));
        k.add(baris("Estimasi Selesai", lblEstimasi));
        k.add(Box.createVerticalStrut(22));

        JSeparator sep = new JSeparator();
        sep.setForeground(Tema.GARIS);
        k.add(Tema.penuhLebar(sep));
        k.add(Box.createVerticalStrut(20));

        Tema.Tombol btnSimpan = Tema.utama("Simpan Pesanan");
        btnSimpan.addActionListener(e -> simpan());
        k.add(Tema.penuhLebar(btnSimpan));
        k.add(Box.createVerticalStrut(10));

        Tema.Tombol btnCetak = Tema.outline("Cetak Nota");
        btnCetak.addActionListener(e -> cetakNota());
        k.add(Tema.penuhLebar(btnCetak));
        return k;
    }

    private JPanel baris(String kiri, JLabel kanan) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.add(Tema.labelAbu(kiri), BorderLayout.WEST);
        kanan.setFont(Tema.FONT_BOLD);
        kanan.setForeground(Tema.GELAP);
        p.add(kanan, BorderLayout.EAST);
        return Tema.penuhLebar(p);
    }

    /** Membaca layanan + berat/jumlah. Alur alternatif A2: nilai kosong, nol, atau negatif. */
    private DetailPesanan bacaDetail() {
        Layanan l = (Layanan) cbLayanan.getSelectedItem();
        if (l == null) {
            Tema.error(this, "Jenis layanan harus dipilih.");
            return null;
        }
        String teks = txtJumlah.getText().trim().replace(',', '.');
        if (teks.isEmpty()) {
            Tema.error(this, "Berat atau jumlah belum diisi.");
            return null;
        }
        double jumlah;
        try {
            jumlah = Double.parseDouble(teks);
        } catch (NumberFormatException ex) {
            Tema.error(this, "Berat atau jumlah harus berupa angka.");
            return null;
        }
        if (Double.isNaN(jumlah) || Double.isInfinite(jumlah)) {
            Tema.error(this, "Berat atau jumlah harus berupa angka.");
            return null;
        }
        try {
            return new DetailPesanan(l, jumlah);
        } catch (IllegalArgumentException ex) {
            Tema.error(this, ex.getMessage());
            return null;
        }
    }

    private void hitungTampil() {
        DetailPesanan d = bacaDetail();
        if (d == null) {
            return;
        }
        Layanan l = d.getLayanan();
        lblHarga.setText(Tema.rupiah(l.getHarga()) + " / " + l.getSatuan());
        lblTotal.setText(Tema.rupiah(d.getSubtotal()));
        lblEstimasi.setText(Tema.tanggal(LocalDate.now().plusDays(l.getDurasiHari())));
    }

    private void simpan() {
        Pelanggan p = (Pelanggan) cbPelanggan.getSelectedItem();
        Layanan l = (Layanan) cbLayanan.getSelectedItem();
        // Alur alternatif A3: data belum lengkap
        if (p == null || l == null || txtJumlah.getText().trim().isEmpty()) {
            Tema.error(this, "Data belum lengkap. Pilih pelanggan, jenis layanan, dan isi berat/jumlah.");
            return;
        }
        DetailPesanan d = bacaDetail();
        if (d == null) {
            return;
        }
        Pesanan ps = karyawan.inputPesanan(DataStore.get().nomorNotaBaru(), p);
        ps.tambahDetail(l, d.getBeratJumlah());
        DataStore.get().tambahPesanan(ps);
        pesananTerakhir = ps;

        lblHarga.setText(Tema.rupiah(l.getHarga()) + " / " + l.getSatuan());
        lblTotal.setText(Tema.rupiah(ps.getTotalHarga()));
        lblEstimasi.setText(Tema.tanggal(ps.getTanggalEstimasi()));

        cbPelanggan.setSelectedIndex(-1);
        cbLayanan.setSelectedIndex(-1);
        txtJumlah.setText("");

        NotaDialog.tampil(this, ps);
    }

    private void cetakNota() {
        if (pesananTerakhir == null) {
            Tema.error(this, "Simpan pesanan terlebih dahulu sebelum mencetak nota.");
            return;
        }
        NotaDialog.tampil(this, pesananTerakhir);
    }

    /** Alur alternatif A4: batal, form dikosongkan tanpa menyimpan. */
    private void bersihkan() {
        cbPelanggan.setSelectedIndex(-1);
        cbLayanan.setSelectedIndex(-1);
        txtJumlah.setText("");
        lblHarga.setText("Rp 0");
        lblTotal.setText("Rp 0");
        lblEstimasi.setText("-");
    }

    /** Alur alternatif A1: pelanggan belum terdaftar. */
    private void tambahPelangganBaru() {
        Pelanggan baru = PelangganDialog.tampil(this, null);
        if (baru != null) {
            segarkan();
            cbPelanggan.setSelectedItem(baru);
        }
    }

    @Override
    public void segarkan() {
        Tema.isiCombo(cbPelanggan, DataStore.get().getDaftarPelanggan());
        Tema.isiCombo(cbLayanan, DataStore.get().getDaftarLayanan());
    }
}
