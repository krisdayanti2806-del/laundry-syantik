package model;

public class DetailPesanan {
    private Layanan layanan;
    private double beratJumlah;
    private double hargaSatuan;
    private double subtotal;

    public DetailPesanan(Layanan layanan, double beratJumlah) {
        // Validasi alur alternatif A2: berat/jumlah tidak boleh nol atau negatif
        if (layanan == null) {
            throw new IllegalArgumentException("Jenis layanan harus dipilih.");
        }
        if (beratJumlah <= 0) {
            throw new IllegalArgumentException("Berat atau jumlah harus lebih dari 0.");
        }
        this.layanan = layanan;
        this.beratJumlah = beratJumlah;
        this.hargaSatuan = layanan.getHarga(); // harga diambil dari layanan
        hitungSubtotal();
    }

    public double hitungSubtotal() {
        subtotal = beratJumlah * hargaSatuan;
        return subtotal;
    }

    public Layanan getLayanan() { return layanan; }
    public double getBeratJumlah() { return beratJumlah; }
    public double getHargaSatuan() { return hargaSatuan; }
    public double getSubtotal() { return subtotal; }
}
