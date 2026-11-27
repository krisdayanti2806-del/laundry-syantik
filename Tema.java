package view;

import model.DetailPesanan;
import model.Pesanan;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/** Warna, font, dan komponen bergaya minimalis (hitam-putih-abu) untuk seluruh aplikasi. */
public final class Tema {
    public static final Color GELAP = new Color(0x2B2B2B);
    public static final Color ABU_MUDA = new Color(0xE6E6E6);
    public static final Color ABU_PANEL = new Color(0xF6F6F6);
    public static final Color GARIS = new Color(0xB4B4B4);
    public static final Color TEKS_ABU = new Color(0x666666);
    public static final Color PUTIH = Color.WHITE;

    public static final Font FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_KECIL = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_JUDUL = new Font("Segoe UI", Font.BOLD, 28);

    public static final DateTimeFormatter FORMAT_TGL = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter FORMAT_BLN = DateTimeFormatter.ofPattern("MM/yyyy");

    private Tema() {
    }

    // ---------- Format ----------
    public static String rupiah(double v) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp %,.0f", v);
    }

    public static String tanggal(LocalDate d) {
        return d == null ? "-" : d.format(FORMAT_TGL);
    }

    public static String namaLayanan(Pesanan p) {
        StringBuilder sb = new StringBuilder();
        for (DetailPesanan d : p.getDaftarDetail()) {
            if (sb.length() > 0) {
                sb.append(" + ");
            }
            sb.append(d.getLayanan().getNamaLayanan());
        }
        return sb.toString();
    }

    // ---------- Dialog ----------
    public static void info(Component parent, String pesan) {
        JOptionPane.showMessageDialog(parent, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(Component parent, String pesan) {
        JOptionPane.showMessageDialog(parent, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public static boolean konfirmasi(Component parent, String pesan) {
        return JOptionPane.showConfirmDialog(parent, pesan, "Konfirmasi", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }

    // ---------- Label ----------
    public static JLabel label(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(FONT);
        l.setForeground(GELAP);
        return l;
    }

    public static JLabel labelTebal(String teks) {
        JLabel l = label(teks);
        l.setFont(FONT_BOLD);
        return l;
    }

    public static JLabel labelAbu(String teks) {
        JLabel l = label(teks);
        l.setForeground(TEKS_ABU);
        return l;
    }

    public static JLabel angkaBesar(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font("Segoe UI", Font.BOLD, 26));
        l.setForeground(GELAP);
        return l;
    }

    public static JPanel header(String judul) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        JLabel j = new JLabel(judul);
        j.setFont(FONT_JUDUL);
        j.setForeground(GELAP);
        j.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel s = labelAbu("Aplikasi Manajemen Laundry");
        s.setFont(FONT_KECIL);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);
        JSeparator sep = new JSeparator();
        sep.setForeground(GARIS);
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 2));
        p.add(j);
        p.add(Box.createVerticalStrut(2));
        p.add(s);
        p.add(Box.createVerticalStrut(8));
        p.add(sep);
        p.add(Box.createVerticalStrut(14));
        return p;
    }

    // ---------- Util layout ----------
    public static <T extends JComponent> T penuhLebar(T c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, c.getPreferredSize().height));
        return c;
    }

    public static void onUbah(JTextComponent c, Runnable r) {
        c.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                r.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                r.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                r.run();
            }
        });
    }

    // ---------- Combo ----------
    public static <T> JComboBox<T> combo() {
        JComboBox<T> cb = new JComboBox<>();
        cb.setFont(FONT);
        cb.setBackground(PUTIH);
        cb.setPreferredSize(new Dimension(200, 40));
        return cb;
    }

    public static <T> void setPrompt(JComboBox<T> cb, String prompt) {
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean sel, boolean foc) {
                super.getListCellRendererComponent(list, value, index, sel, foc);
                setBorder(new EmptyBorder(4, 8, 4, 8));
                if (value == null) {
                    setText(prompt);
                    setForeground(TEKS_ABU);
                }
                return this;
            }
        });
    }

    public static <T> void isiCombo(JComboBox<T> cb, List<T> data) {
        Object lama = cb.getSelectedItem();
        cb.removeAllItems();
        for (T t : data) {
            cb.addItem(t);
        }
        if (lama != null && data.contains(lama)) {
            cb.setSelectedItem(lama);
        } else {
            cb.setSelectedIndex(-1);
        }
    }

    // ---------- Tabel ----------
    public static DefaultTableModel modelTabel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static JTable tabel(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setFont(FONT);
        t.setForeground(GELAP);
        t.setRowHeight(36);
        t.setGridColor(GARIS);
        t.setShowGrid(true);
        t.setSelectionBackground(new Color(0xD9D9D9));
        t.setSelectionForeground(GELAP);
        t.setFillsViewportHeight(true);

        DefaultTableCellRenderer isi = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean s, boolean f,
                                                           int r, int c) {
                super.getTableCellRendererComponent(tb, v, s, false, r, c);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return this;
            }
        };
        t.setDefaultRenderer(Object.class, isi);

        DefaultTableCellRenderer judul = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean s, boolean f,
                                                           int r, int c) {
                super.getTableCellRendererComponent(tb, v, false, false, r, c);
                setOpaque(true);
                setBackground(ABU_MUDA);
                setForeground(GELAP);
                setFont(FONT_BOLD);
                setBorder(new CompoundBorder(new MatteBorder(0, 0, 1, 1, GARIS), new EmptyBorder(0, 10, 0, 10)));
                return this;
            }
        };
        JTableHeader hd = t.getTableHeader();
        hd.setDefaultRenderer(judul);
        hd.setReorderingAllowed(false);
        hd.setPreferredSize(new Dimension(0, 38));
        return t;
    }

    public static void lebarKolom(JTable t, int indeks, int lebar) {
        t.getColumnModel().getColumn(indeks).setPreferredWidth(lebar);
        t.getColumnModel().getColumn(indeks).setMaxWidth(lebar * 3);
    }

    public static JScrollPane scroll(JTable t) {
        JScrollPane sp = new JScrollPane(t);
        sp.setBorder(new MatteBorder(1, 1, 1, 1, GARIS));
        sp.getViewport().setBackground(PUTIH);
        return sp;
    }

    // ---------- Tombol ----------
    public static Tombol utama(String teks) {
        return new Tombol(teks, Tombol.Gaya.UTAMA);
    }

    public static Tombol outline(String teks) {
        return new Tombol(teks, Tombol.Gaya.OUTLINE);
    }

    public static class Tombol extends JButton {
        public enum Gaya {UTAMA, OUTLINE, MENU, MENU_AKTIF}

        private Gaya gaya;

        public Tombol(String teks, Gaya gaya) {
            super(teks);
            this.gaya = gaya;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            terapkan();
        }

        public void setGaya(Gaya g) {
            this.gaya = g;
            terapkan();
            repaint();
        }

        private void terapkan() {
            boolean menu = gaya == Gaya.MENU || gaya == Gaya.MENU_AKTIF;
            if (menu) {
                setFont(new Font("Segoe UI", gaya == Gaya.MENU_AKTIF ? Font.BOLD : Font.PLAIN, 16));
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(new EmptyBorder(11, 20, 11, 16));
            } else {
                setFont(FONT_BOLD);
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(new EmptyBorder(10, 18, 10, 18));
            }
            setForeground((gaya == Gaya.UTAMA || gaya == Gaya.MENU_AKTIF) ? PUTIH : GELAP);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            boolean hover = getModel().isRollover();
            switch (gaya) {
                case UTAMA:
                    g2.setColor(hover ? new Color(0x474747) : GELAP);
                    g2.fillRoundRect(0, 0, w, h, 12, 12);
                    break;
                case MENU_AKTIF:
                    g2.setColor(GELAP);
                    g2.fillRoundRect(0, 0, w, h, 12, 12);
                    break;
                case OUTLINE:
                    g2.setColor(hover ? ABU_PANEL : PUTIH);
                    g2.fillRoundRect(0, 0, w, h, 12, 12);
                    g2.setColor(GELAP);
                    g2.drawRoundRect(0, 0, w - 1, h - 1, 12, 12);
                    break;
                case MENU:
                    if (hover) {
                        g2.setColor(new Color(0xD6D6D6));
                        g2.fillRoundRect(0, 0, w, h, 12, 12);
                    }
                    break;
                default:
                    break;
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ---------- Kartu & input ----------
    public static class GarisBulat extends AbstractBorder {
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(GARIS);
            g2.drawRoundRect(x, y, w - 1, h - 1, 10, 10);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }
    }

    public static class Kartu extends JPanel {
        private final Color warna;

        public Kartu(Color warna) {
            this.warna = warna;
            setOpaque(false);
            setBorder(new EmptyBorder(18, 20, 18, 20));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(warna);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.setColor(GARIS);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static void gambarPlaceholder(JTextComponent c, Graphics g, String ph) {
        if (ph == null || ph.isEmpty() || !c.getText().isEmpty()) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(new Color(0x8A8A8A));
        g2.setFont(c.getFont());
        Insets in = c.getInsets();
        FontMetrics fm = g2.getFontMetrics();
        int y = (c.getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(ph, in.left, y);
        g2.dispose();
    }

    public static class Kolom extends JTextField {
        private final String placeholder;

        public Kolom(String placeholder) {
            this.placeholder = placeholder;
            setFont(FONT);
            setForeground(GELAP);
            setOpaque(false);
            setBorder(new CompoundBorder(new GarisBulat(), new EmptyBorder(9, 12, 9, 12)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(isEditable() ? PUTIH : ABU_PANEL);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            g2.dispose();
            super.paintComponent(g);
            gambarPlaceholder(this, g, placeholder);
        }
    }

    public static class KolomSandi extends JPasswordField {
        private final String placeholder;

        public KolomSandi(String placeholder) {
            this.placeholder = placeholder;
            setFont(FONT);
            setForeground(GELAP);
            setOpaque(false);
            setBorder(new CompoundBorder(new GarisBulat(), new EmptyBorder(9, 12, 9, 12)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(PUTIH);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
            g2.dispose();
            super.paintComponent(g);
            gambarPlaceholder(this, g, placeholder);
        }
    }
}
