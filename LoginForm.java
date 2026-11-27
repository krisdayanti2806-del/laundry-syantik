package view;

import data.DataStore;
import model.Pengguna;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class LoginForm extends JFrame {
    private final Tema.Kolom txtUser = new Tema.Kolom("Username");
    private final Tema.KolomSandi txtPass = new Tema.KolomSandi("Password");
    private final JLabel lblError = new JLabel(" ");

    public LoginForm() {
        super("Laundry App - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new GridLayout(1, 2));
        root.add(new Ilustrasi());
        root.add(buatPanelLogin());
        setContentPane(root);
    }

    private JPanel buatPanelLogin() {
        JPanel luar = new JPanel(new GridBagLayout());
        luar.setBackground(Tema.PUTIH);

        Tema.Kartu kartu = new Tema.Kartu(Tema.PUTIH);
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBorder(BorderFactory.createEmptyBorder(24, 36, 28, 36));
        kartu.setPreferredSize(new Dimension(400, 450));

        IkonKaos ikon = new IkonKaos();
        ikon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel judul = new JLabel("Login");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 34));
        judul.setForeground(Tema.GELAP);
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = Tema.label("Silakan masuk untuk melanjutkan");
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtUser.setPreferredSize(new Dimension(200, 42));
        txtUser.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        txtUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPass.setPreferredSize(new Dimension(200, 42));
        txtPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        txtPass.setAlignmentX(Component.CENTER_ALIGNMENT);

        JCheckBox chk = new JCheckBox("Tampilkan password");
        chk.setOpaque(false);
        chk.setFont(Tema.FONT_KECIL);
        chk.setAlignmentX(Component.CENTER_ALIGNMENT);
        chk.addActionListener(e -> txtPass.setEchoChar(chk.isSelected() ? (char) 0 : '\u2022'));

        lblError.setFont(Tema.FONT_KECIL);
        lblError.setForeground(new Color(0xB00020));
        lblError.setAlignmentX(Component.CENTER_ALIGNMENT);

        Tema.Tombol btnMasuk = Tema.utama("Masuk");
        btnMasuk.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMasuk.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btnMasuk.addActionListener(e -> masuk());
        getRootPane().setDefaultButton(btnMasuk);

        JLabel petunjuk = Tema.labelAbu("Contoh: admin / admin123  atau  sari / sari123");
        petunjuk.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        petunjuk.setAlignmentX(Component.CENTER_ALIGNMENT);

        kartu.add(ikon);
        kartu.add(judul);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(sub);
        kartu.add(Box.createVerticalStrut(20));
        kartu.add(txtUser);
        kartu.add(Box.createVerticalStrut(12));
        kartu.add(txtPass);
        kartu.add(Box.createVerticalStrut(6));
        kartu.add(chk);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(lblError);
        kartu.add(Box.createVerticalStrut(6));
        kartu.add(btnMasuk);
        kartu.add(Box.createVerticalStrut(12));
        kartu.add(petunjuk);

        luar.add(kartu);
        return luar;
    }

    private void masuk() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword());
        if (u.isEmpty() || p.isEmpty()) {
            lblError.setText("Username dan password harus diisi.");
            return;
        }
        Pengguna pengguna = DataStore.get().login(u, p);
        if (pengguna == null) {
            lblError.setText("Username atau password salah.");
            txtPass.setText("");
            return;
        }
        dispose();
        new MainFrame(pengguna).setVisible(true);
    }

    /** Gambar mesin cuci + keranjang di sisi kiri. */
    private static class Ilustrasi extends JPanel {
        Ilustrasi() {
            setBackground(Tema.PUTIH);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int cx = getWidth() / 2;
            int y0 = Math.max(20, (getHeight() - 420) / 2);

            g2.setColor(new Color(0xEDEDED));
            g2.fillOval(cx - 200, y0 + 20, 400, 300);

            // badan mesin cuci
            int mx = cx - 120;
            int my = y0 + 20;
            int mw = 200;
            int mh = 250;
            g2.setColor(Tema.PUTIH);
            g2.fillRoundRect(mx, my, mw, mh, 18, 18);
            g2.setStroke(new BasicStroke(4f));
            g2.setColor(Tema.GELAP);
            g2.drawRoundRect(mx, my, mw, mh, 18, 18);
            g2.drawLine(mx, my + 52, mx + mw, my + 52);
            g2.drawRoundRect(mx + 16, my + 18, 60, 16, 6, 6);
            g2.drawOval(mx + 100, my + 16, 20, 20);
            g2.drawRoundRect(mx + 150, my + 18, 32, 16, 8, 8);

            // tabung
            int dcx = mx + mw / 2;
            int dcy = my + 52 + (mh - 52) / 2;
            g2.setColor(Tema.ABU_MUDA);
            g2.fillOval(dcx - 66, dcy - 66, 132, 132);
            g2.setColor(Tema.GELAP);
            g2.drawOval(dcx - 66, dcy - 66, 132, 132);
            g2.setColor(new Color(0x6E6E6E));
            g2.fillOval(dcx - 50, dcy - 50, 100, 100);
            g2.setColor(new Color(0xCFCFCF));
            g2.fillArc(dcx - 50, dcy - 50, 100, 100, 180, 180);

            // keranjang + cucian
            int bx = cx + 50;
            int by = my + 170;
            int bw = 110;
            int bh = 80;
            g2.setColor(Tema.PUTIH);
            g2.fillRoundRect(bx + 6, by - 26, bw - 12, 16, 10, 10);
            g2.fillRoundRect(bx + 2, by - 12, bw - 4, 16, 10, 10);
            g2.setColor(Tema.GELAP);
            g2.setStroke(new BasicStroke(3f));
            g2.drawRoundRect(bx + 6, by - 26, bw - 12, 16, 10, 10);
            g2.drawRoundRect(bx + 2, by - 12, bw - 4, 16, 10, 10);
            g2.setColor(Tema.PUTIH);
            g2.fillRoundRect(bx, by, bw, bh, 10, 10);
            g2.setColor(Tema.GELAP);
            g2.setStroke(new BasicStroke(4f));
            g2.drawRoundRect(bx, by, bw, bh, 10, 10);
            g2.setStroke(new BasicStroke(3f));
            for (int i = 1; i < 5; i++) {
                int x = bx + i * bw / 5;
                g2.drawLine(x, by + 6, x, by + bh - 6);
            }
            g2.drawLine(bx + 6, by + 30, bx + bw - 6, by + 30);

            // kilau
            bintang(g2, cx + 130, y0 + 30, 22);
            bintang(g2, cx + 165, y0 + 72, 11);

            // teks
            g2.setColor(Tema.GELAP);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 40));
            FontMetrics fm = g2.getFontMetrics();
            String judul = "Laundry App";
            g2.drawString(judul, cx - fm.stringWidth(judul) / 2, y0 + 355);

            g2.setFont(new Font("Segoe UI", Font.ITALIC, 18));
            fm = g2.getFontMetrics();
            String tag = "Mudah, Cepat dan Terpercaya";
            int tw = fm.stringWidth(tag);
            int ty = y0 + 395;
            g2.drawString(tag, cx - tw / 2, ty);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawLine(cx - tw / 2 - 60, ty - 6, cx - tw / 2 - 16, ty - 6);
            g2.drawLine(cx + tw / 2 + 16, ty - 6, cx + tw / 2 + 60, ty - 6);
            g2.dispose();
        }

        private void bintang(Graphics2D g2, int x, int y, int r) {
            int k = r / 4;
            Polygon p = new Polygon();
            p.addPoint(x, y - r);
            p.addPoint(x + k, y - k);
            p.addPoint(x + r, y);
            p.addPoint(x + k, y + k);
            p.addPoint(x, y + r);
            p.addPoint(x - k, y + k);
            p.addPoint(x - r, y);
            p.addPoint(x - k, y - k);
            g2.setColor(Tema.GELAP);
            g2.fillPolygon(p);
        }
    }

    /** Ikon kaos kecil di atas tulisan Login. */
    private static class IkonKaos extends JComponent {
        IkonKaos() {
            setPreferredSize(new Dimension(80, 64));
            setMaximumSize(new Dimension(80, 64));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int cx = getWidth() / 2;
            Path2D.Float p = new Path2D.Float();
            p.moveTo(cx - 14, 6);
            p.lineTo(cx - 34, 16);
            p.lineTo(cx - 28, 32);
            p.lineTo(cx - 20, 28);
            p.lineTo(cx - 20, 58);
            p.lineTo(cx + 20, 58);
            p.lineTo(cx + 20, 28);
            p.lineTo(cx + 28, 32);
            p.lineTo(cx + 34, 16);
            p.lineTo(cx + 14, 6);
            p.quadTo(cx, 20, cx - 14, 6);
            p.closePath();
            g2.setColor(Tema.PUTIH);
            g2.fill(p);
            g2.setStroke(new BasicStroke(3.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(Tema.GELAP);
            g2.draw(p);
            g2.dispose();
        }
    }
}
