package view;

import data.DataStore;
import model.Pengguna;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AkunPanel extends Halaman {
    private final Pengguna saya;
    private final DefaultTableModel model = Tema.modelTabel("No", "Nama", "Username", "Peran");
    private final JTable tabel = Tema.tabel(model);
    private final List<Pengguna> tampil = new ArrayList<>();

    public AkunPanel(Pengguna saya) {
        super("Kelola Akun");
        this.saya = saya;
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Tema.lebarKolom(tabel, 0, 50);

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        atas.setOpaque(false);
        Tema.Tombol btnTambah = Tema.utama("+ Tambah Akun");
        btnTambah.addActionListener(e -> tambah());
        atas.add(btnTambah);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        bawah.setOpaque(false);
        Tema.Tombol btnHapus = Tema.outline("Hapus");
        btnHapus.addActionListener(e -> hapus());
        bawah.add(btnHapus);

        JPanel konten = new JPanel(new BorderLayout(0, 16));
        konten.setOpaque(false);
        konten.add(atas, BorderLayout.NORTH);
        konten.add(Tema.scroll(tabel), BorderLayout.CENTER);
        konten.add(bawah, BorderLayout.SOUTH);
        setIsi(konten);
    }

    private void muat() {
        tampil.clear();
        model.setRowCount(0);
        int no = 1;
        for (Pengguna p : DataStore.get().getDaftarPengguna()) {
            tampil.add(p);
            model.addRow(new Object[]{no++, p.getNama(), p.getUsername(), p.getPeran()});
        }
    }

    private void tambah() {
        JTextField nama = new JTextField(22);
        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JComboBox<String> peran = new JComboBox<>(new String[]{"Karyawan", "Admin"});

        JPanel p = new JPanel(new GridLayout(0, 1, 0, 6));
        p.add(new JLabel("Nama"));
        p.add(nama);
        p.add(new JLabel("Username"));
        p.add(user);
        p.add(new JLabel("Password"));
        p.add(pass);
        p.add(new JLabel("Peran"));
        p.add(peran);

        while (true) {
            int r = JOptionPane.showConfirmDialog(this, p, "Tambah Akun",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (r != JOptionPane.OK_OPTION) {
                return;
            }
            String n = nama.getText().trim();
            String u = user.getText().trim();
            String pw = new String(pass.getPassword());
            if (n.isEmpty() || u.isEmpty() || pw.isEmpty()) {
                Tema.error(this, "Nama, username, dan password wajib diisi.");
                continue;
            }
            if (pw.length() < 4) {
                Tema.error(this, "Password minimal 4 karakter.");
                continue;
            }
            try {
                DataStore.get().tambahPengguna(n, u, pw, (String) peran.getSelectedItem());
            } catch (IllegalArgumentException ex) {
                Tema.error(this, ex.getMessage());
                continue;
            }
            break;
        }
        muat();
    }

    private void hapus() {
        int r = tabel.getSelectedRow();
        if (r < 0 || r >= tampil.size()) {
            Tema.error(this, "Pilih akun di tabel terlebih dahulu.");
            return;
        }
        Pengguna p = tampil.get(r);
        if (p.getIdPengguna() == saya.getIdPengguna()) {
            Tema.error(this, "Akun yang sedang dipakai tidak dapat dihapus.");
            return;
        }
        if (Tema.konfirmasi(this, "Hapus akun \"" + p.getUsername() + "\"?")) {
            DataStore.get().hapusPengguna(p);
            muat();
        }
    }

    @Override
    public void segarkan() {
        muat();
    }
}
