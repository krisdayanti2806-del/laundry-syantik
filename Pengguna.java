package model;

public class Pengguna {
    private int idPengguna;
    private String nama;
    private String username;
    private String password;
    private String peran;

    public Pengguna(int idPengguna, String nama, String username, String password, String peran) {
        this.idPengguna = idPengguna;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.peran = peran;
    }

    public boolean login(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }

    public void logout() {
        System.out.println(nama + " berhasil logout.");
    }

    public int getIdPengguna() { return idPengguna; }
    public void setIdPengguna(int idPengguna) { this.idPengguna = idPengguna; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPeran() { return peran; }
    public void setPeran(String peran) { this.peran = peran; }
}
