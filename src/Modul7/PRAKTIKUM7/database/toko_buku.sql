CREATE DATABASE IF NOT EXISTS toko_buku;
USE toko_buku;

CREATE TABLE pelanggan (
    pelanggan_id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    telepon VARCHAR(20) NOT NULL
);

CREATE TABLE buku (
    buku_id INT AUTO_INCREMENT PRIMARY KEY,
    judul VARCHAR(150) NOT NULL,
    penulis VARCHAR(100) NOT NULL,
    harga DOUBLE NOT NULL,
    stok INT NOT NULL
);

CREATE TABLE penjualan (
    penjualan_id INT AUTO_INCREMENT PRIMARY KEY,
    jumlah INT NOT NULL,
    total_harga DOUBLE NOT NULL,
    tanggal DATE NOT NULL,
    pelanggan_id INT NOT NULL,
    buku_id INT NOT NULL,
    FOREIGN KEY (pelanggan_id) REFERENCES pelanggan(pelanggan_id) ON DELETE CASCADE,
    FOREIGN KEY (buku_id) REFERENCES buku(buku_id) ON DELETE CASCADE
);