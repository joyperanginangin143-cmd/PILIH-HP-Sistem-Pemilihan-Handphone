CREATE DATABASE pilih_hp DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE pilih_hp;

CREATE TABLE IF NOT EXISTS handphone (
    kode_hp VARCHAR(10) NOT NULL PRIMARY KEY,
    nama_hp VARCHAR(80) NOT NULL,
    ram_gb INT NOT NULL,
    storage_gb INT NOT NULL,
    prosesor VARCHAR(60) NOT NULL,
    skor_prosesor INT NOT NULL,
    jenis_layar VARCHAR(30) NOT NULL,
    refresh_rate INT NOT NULL,
    baterai_mah INT NOT NULL,
    kamera_depan_mp INT NOT NULL,
    kamera_belakang VARCHAR(50) NOT NULL,
    skor_kamera INT NOT NULL,
    fast_charging_w INT NOT NULL,
    harga BIGINT NOT NULL
);