package view;

import model.Karyawan;
import model.Pengguna;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {
    private final Pengguna pengguna;
    private final CardLayout kartuLayout = new CardLayout();
    private final JPanel isi = new JPanel(kartuLayout);
    private final Map<String, Halaman> halaman = new LinkedHashMap<>();
    private final Map<String, Tema.Tombol> menu = new LinkedHashMap<>();

    public MainFrame(Pengguna pengguna) {
        super("Laundry App - " + pengguna.getNama() + " (" + pengguna.getPeran() + ")");
        this.pengguna = pengguna;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1200, 740);
        setMinimumSize(new Dimension(1000, 640));
        setLocationRelativeTo(null);

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(Tema.ABU_MUDA);
        sidebar.setBorder(BorderFactory.createEmptyBorder(28, 16, 20, 16));
        sidebar.setPreferredSize(new Dimension(240, 0));

        JLabel brand = new JLabel("LAUNDRY");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(Tema.GELAP);
        brand.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel sub = Tema.labelAbu("MANAJEMEN");
        sub.setFont(Tema.FONT_KECIL);
        sub.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel akun = Tema.labelAbu(pengguna.getNama() + " (" + pengguna.getPeran() + ")");
        akun.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        akun.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
        akun.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(brand);
        sidebar.add(sub);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(akun);
        sidebar.add(Box.createVerticalStrut(22));

        // Menu sesuai peran (mengikuti use case diagram)
        daftar("Dashboard", new DashboardPanel());
        tambahMenu(sidebar, "Dashboard");

        if (pengguna instanceof Karyawan) {
            Karyawan k = (Karyawan) pengguna;
            daftar("Pesanan", new PesananBaruPanel(k, this::tampilkan));
            daftar("Pesanan:cari", new CariPesananPanel(k, this::tampilkan));
            daftar("Pelanggan", new PelangganPanel());
            daftar("Pembayaran", new PembayaranPanel(k));
            tambahMenu(sidebar, "Pesanan");
            tambahMenu(sidebar, "Pelanggan");
            tambahMenu(sidebar, "Pembayaran");
        } else {
            daftar("Layanan", new LayananPanel());
            daftar("Laporan", new LaporanPanel());
            daftar("Akun", new AkunPanel(pengguna));
            tambahMenu(sidebar, "Layanan");
            tambahMenu(sidebar, "Laporan");
            tambahMenu(sidebar, "Akun");
        }

        Tema.Tombol btnKeluar = new Tema.Tombol("Logout", Tema.Tombol.Gaya.MENU);
        btnKeluar.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnKeluar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btnKeluar.addActionListener(e -> keluar());
        sidebar.add(btnKeluar);

        add(sidebar, BorderLayout.WEST);
        add(isi, BorderLayout.CENTER);

        tampilkan("Dashboard");
    }

    private void daftar(String kunci, Halaman h) {
        halaman.put(kunci, h);
        isi.add(h, kunci);
    }

    private void tambahMenu(JPanel sidebar, String nama) {
        Tema.Tombol b = new Tema.Tombol(nama, Tema.Tombol.Gaya.MENU);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        b.addActionListener(e -> tampilkan(nama));
        menu.put(nama, b);
        sidebar.add(b);
        sidebar.add(Box.createVerticalStrut(6));
    }

    public void tampilkan(String kunci) {
        Halaman h = halaman.get(kunci);
        if (h == null) {
            return;
        }
        h.segarkan();
        kartuLayout.show(isi, kunci);
        String menuKunci = kunci.contains(":") ? kunci.substring(0, kunci.indexOf(':')) : kunci;
        for (Map.Entry<String, Tema.Tombol> e : menu.entrySet()) {
            e.getValue().setGaya(e.getKey().equals(menuKunci)
                    ? Tema.Tombol.Gaya.MENU_AKTIF : Tema.Tombol.Gaya.MENU);
        }
    }

    private void keluar() {
        if (!Tema.konfirmasi(this, "Yakin ingin keluar dari sistem?")) {
            return;
        }
        pengguna.logout();
        dispose();
        new LogoutFrame().setVisible(true);
    }
}
