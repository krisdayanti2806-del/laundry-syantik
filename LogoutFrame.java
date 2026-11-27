package view;

import javax.swing.*;
import java.awt.*;

public class LogoutFrame extends JFrame {

    public LogoutFrame() {
        super("Laundry App");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 620);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Tema.PUTIH);

        JPanel bar = new JPanel();
        bar.setLayout(new BoxLayout(bar, BoxLayout.Y_AXIS));
        bar.setBackground(Tema.ABU_MUDA);
        bar.setBorder(BorderFactory.createEmptyBorder(14, 40, 14, 40));
        JLabel t = new JLabel("Laundry App");
        t.setFont(new Font("Segoe UI", Font.BOLD, 24));
        t.setForeground(Tema.GELAP);
        JLabel s = Tema.labelAbu("Aplikasi Manajemen Laundry");
        s.setFont(Tema.FONT_KECIL);
        bar.add(t);
        bar.add(s);
        root.add(bar, BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(Tema.PUTIH);

        Tema.Kartu kartu = new Tema.Kartu(Tema.PUTIH);
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setBorder(BorderFactory.createEmptyBorder(30, 50, 34, 50));
        kartu.setPreferredSize(new Dimension(480, 430));

        Centang centang = new Centang();
        centang.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel judul = new JLabel("Anda telah keluar dari sistem");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        judul.setForeground(Tema.GELAP);
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel l1 = Tema.labelAbu("Terima kasih telah menggunakan");
        l1.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel l2 = Tema.labelAbu("Aplikasi Manajemen Laundry");
        l2.setAlignmentX(Component.CENTER_ALIGNMENT);

        Tema.Tombol btn = Tema.utama("Login Kembali");
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btn.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

        kartu.add(centang);
        kartu.add(Box.createVerticalStrut(22));
        kartu.add(judul);
        kartu.add(Box.createVerticalStrut(12));
        kartu.add(l1);
        kartu.add(l2);
        kartu.add(Box.createVerticalStrut(26));
        kartu.add(btn);

        tengah.add(kartu);
        root.add(tengah, BorderLayout.CENTER);
        setContentPane(root);
    }

    private static class Centang extends JComponent {
        Centang() {
            setPreferredSize(new Dimension(120, 120));
            setMaximumSize(new Dimension(120, 120));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            g2.setColor(Tema.ABU_MUDA);
            g2.fillOval(4, 4, w - 8, h - 8);
            g2.setStroke(new BasicStroke(4f));
            g2.setColor(Tema.GELAP);
            g2.drawOval(4, 4, w - 8, h - 8);
            g2.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine((int) (w * 0.30), (int) (h * 0.52), (int) (w * 0.44), (int) (h * 0.67));
            g2.drawLine((int) (w * 0.44), (int) (h * 0.67), (int) (w * 0.72), (int) (h * 0.35));
            g2.dispose();
        }
    }
}
