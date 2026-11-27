package view;

import model.Pesanan;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.print.PrinterException;

public final class NotaDialog {
    private NotaDialog() {
    }

    public static void tampil(Component parent, Pesanan pesanan) {
        Window pemilik = SwingUtilities.getWindowAncestor(parent);
        JDialog dlg = new JDialog(pemilik, "Nota " + pesanan.getNoNota(), Dialog.ModalityType.APPLICATION_MODAL);

        JTextArea area = new JTextArea(pesanan.cetakNota());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        area.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        tombol.setBackground(Tema.PUTIH);
        Tema.Tombol cetak = Tema.utama("Cetak");
        cetak.addActionListener(e -> {
            try {
                area.print();
            } catch (PrinterException ex) {
                Tema.error(dlg, "Gagal mencetak: " + ex.getMessage());
            }
        });
        Tema.Tombol tutup = Tema.outline("Tutup");
        tutup.addActionListener(e -> dlg.dispose());
        tombol.add(cetak);
        tombol.add(tutup);

        dlg.getContentPane().add(new JScrollPane(area), BorderLayout.CENTER);
        dlg.getContentPane().add(tombol, BorderLayout.SOUTH);
        dlg.setSize(420, 540);
        dlg.setLocationRelativeTo(parent);
        dlg.setVisible(true);
    }
}
