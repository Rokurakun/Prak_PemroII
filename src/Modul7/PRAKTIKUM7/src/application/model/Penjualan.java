package application.model;

import java.time.LocalDate;

public class Penjualan {
    private int penjualanId;
    private int jumlah;
    private double totalHarga;
    private LocalDate tanggal;
    private int pelangganId;
    private int bukuId;

    private Pelanggan pelanggan;
    private Buku buku;

    public Penjualan(int penjualanId, int jumlah, double totalHarga, LocalDate tanggal, Pelanggan pelanggan, Buku buku) {
        this.penjualanId = penjualanId;
        this.jumlah = jumlah;
        this.totalHarga = totalHarga;
        this.tanggal = tanggal;
        this.pelanggan = pelanggan;
        this.buku = buku;
        this.pelangganId = pelanggan.getPelangganId();
        this.bukuId = buku.getBukuId();
    }

    public int getPenjualanId() { return penjualanId; }
    public void setPenjualanId(int penjualanId) { this.penjualanId = penjualanId; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public double getTotalHarga() { return totalHarga; }
    public void setTotalHarga(double totalHarga) { this.totalHarga = totalHarga; }

    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }

    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int pelangganId) { this.pelangganId = pelangganId; }

    public int getBukuId() { return bukuId; }
    public void setBukuId(int bukuId) { this.bukuId = bukuId; }

    public Pelanggan getPelanggan() { return pelanggan; }
    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
        if (pelanggan != null) this.pelangganId = pelanggan.getPelangganId();
    }

    public Buku getBuku() { return buku; }
    public void setBuku(Buku buku) {
        this.buku = buku;
        if (buku != null) this.bukuId = buku.getBukuId();
    }

    public String getNamaPelanggan() {
        return pelanggan != null ? pelanggan.getNama() : "";
    }

    public String getJudulBuku() {
        return buku != null ? buku.getJudul() : "";
    }
}