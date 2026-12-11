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

INSERT INTO handphone VALUES
('XM-01', 'Redmi A3', 4, 128, 'MediaTek Helio G36', 35, 'IPS LCD', 90, 5000, 5, '8 MP AI', 35, 10, 1199000),
('XM-02', 'Redmi 13C', 6, 128, 'MediaTek Helio G85', 48, 'IPS LCD', 90, 5000, 8, '50 MP AI', 50, 18, 1499000),
('XM-03', 'POCO C65', 6, 128, 'MediaTek Helio G85', 48, 'IPS LCD', 90, 5000, 8, '50 MP AI', 50, 18, 1449000),
('XM-04', 'POCO C75', 8, 256, 'MediaTek Helio G81-Ultra', 50, 'IPS LCD', 120, 5160, 13, '50 MP AI', 52, 18, 1549000),
('XM-05', 'Redmi 14C', 6, 128, 'MediaTek Helio G81-Ultra', 50, 'IPS LCD', 120, 5160, 13, '50 MP AI', 52, 18, 1599000),
('XM-06', 'Redmi 12', 8, 128, 'MediaTek Helio G88', 52, 'IPS LCD', 90, 5000, 8, '50 MP + 8 MP UW', 55, 18, 1899000),
('XM-07', 'POCO M6', 8, 256, 'MediaTek Helio G91-Ultra', 54, 'IPS LCD', 90, 5030, 13, '108 MP Pro', 62, 33, 1899000),
('XM-08', 'Redmi 13', 8, 256, 'MediaTek Helio G91-Ultra', 54, 'IPS LCD', 90, 5030, 13, '108 MP Pro', 62, 33, 1999000),
('XM-09', 'POCO M5s', 6, 128, 'MediaTek Helio G95', 58, 'AMOLED', 60, 5000, 13, '64 MP + 8 MP UW', 60, 33, 2099000),
('XM-10', 'Redmi Note 12', 8, 128, 'Snapdragon 685', 56, 'AMOLED', 120, 5000, 13, '50 MP + 8 MP UW', 60, 33, 2299000),
('XM-11', 'Redmi Note 13 4G', 8, 256, 'Snapdragon 685', 57, 'AMOLED', 120, 5000, 16, '108 MP + 8 MP UW', 68, 33, 2499000),
('XM-12', 'POCO M6 Pro', 8, 256, 'MediaTek Helio G99-Ultra', 64, 'AMOLED', 120, 5000, 16, '64 MP OIS + 8 MP UW', 72, 67, 2799000),
('XM-13', 'Redmi Note 13 5G', 8, 256, 'Dimensity 6080', 65, 'AMOLED', 120, 5000, 16, '108 MP + 8 MP UW', 70, 33, 2999000),
('XM-14', 'POCO X5 5G', 8, 256, 'Snapdragon 695 5G', 63, 'AMOLED', 120, 5000, 13, '48 MP + 8 MP UW', 62, 33, 2999000),
('XM-15', 'Redmi Note 13 Pro 4G', 8, 256, 'MediaTek Helio G99-Ultra', 65, 'AMOLED', 120, 5000, 16, '200 MP OIS + 8 MP UW', 80, 67, 3499000),
('XM-16', 'Redmi Note 12 Pro 5G', 8, 256, 'Dimensity 1080', 70, 'AMOLED', 120, 5000, 16, '50 MP IMX766 OIS', 78, 67, 3699000),
('XM-17', 'POCO X5 Pro 5G', 8, 256, 'Snapdragon 778G', 74, 'AMOLED', 120, 5000, 16, '108 MP + 8 MP UW', 74, 67, 3799000),
('XM-18', 'POCO X6 5G', 12, 256, 'Snapdragon 7s Gen 2', 76, 'AMOLED 1.5K', 120, 5100, 16, '64 MP OIS + 8 MP UW', 75, 67, 3799000),
('XM-19', 'Redmi Note 13 Pro 5G', 8, 256, 'Snapdragon 7s Gen 2', 76, 'AMOLED 1.5K', 120, 5100, 16, '200 MP OIS + 8 MP UW', 84, 67, 4399000),
('XM-20', 'POCO X6 Pro 5G', 12, 512, 'Dimensity 8300-Ultra', 90, 'AMOLED 1.5K', 120, 5000, 16, '64 MP OIS + 8 MP UW', 76, 67, 4799000),
('XM-21', 'POCO F5', 12, 256, 'Snapdragon 7+ Gen 2', 88, 'AMOLED', 120, 5000, 16, '64 MP OIS + 8 MP UW', 75, 67, 4999000),
('XM-22', 'POCO F6', 12, 512, 'Snapdragon 8s Gen 3', 93, 'AMOLED 1.5K', 120, 5000, 20, '50 MP OIS + 8 MP UW', 80, 90, 5499000),
('XM-23', 'Redmi Note 13 Pro+ 5G', 12, 512, 'Dimensity 7200-Ultra', 78, 'AMOLED Curved', 120, 5000, 16, '200 MP OIS + 8 MP UW', 86, 120, 5799000),
('XM-24', 'Xiaomi 13T', 12, 256, 'Dimensity 8200-Ultra', 86, 'AMOLED 1.5K', 144, 5000, 20, '50 MP Leica OIS + Tele', 92, 67, 6499000),
('XM-25', 'Xiaomi 14T', 12, 512, 'Dimensity 8300-Ultra', 90, 'AMOLED 1.5K', 144, 5000, 32, '50 MP Leica OIS + Tele', 94, 67, 6999000),
('XM-26', 'POCO F6 Pro', 12, 512, 'Snapdragon 8 Gen 2', 95, 'AMOLED WQHD+', 120, 5000, 16, '50 MP OIS + 8 MP UW', 84, 120, 7499000),
('XM-27', 'Xiaomi 14T Pro', 12, 512, 'Dimensity 9300+', 97, 'AMOLED 1.5K', 144, 5000, 32, '50 MP Leica Light Fusion', 96, 120, 8999000),
('XM-28', 'Xiaomi 13', 12, 256, 'Snapdragon 8 Gen 2', 94, 'AMOLED LTPO', 120, 4500, 32, '50 MP Leica OIS + Tele', 93, 67, 9999000),
('XM-29', 'Xiaomi 14', 12, 256, 'Snapdragon 8 Gen 3', 98, 'AMOLED LTPO', 120, 4610, 32, '50 MP Leica Summilux', 97, 90, 11999000),
('XM-30', 'Xiaomi 14 Ultra', 16, 512, 'Snapdragon 8 Gen 3', 100, 'AMOLED LTPO', 120, 5000, 32, '50 MP Quad Leica 1-inch', 100, 90, 16999000);
