package view;

import javax.swing.*;
import java.awt.*;

/** Dasar semua halaman: judul di atas + isi di tengah. */
public abstract class Halaman extends JPanel {

    protected Halaman(String judul) {
        setLayout(new BorderLayout());
        setBackground(Tema.PUTIH);
        setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        add(Tema.header(judul), BorderLayout.NORTH);
    }

    protected void setIsi(JComponent isi) {
        add(isi, BorderLayout.CENTER);
    }

    /** Dipanggil setiap halaman ditampilkan, untuk memuat ulang data. */
    public void segarkan() {
    }
}
