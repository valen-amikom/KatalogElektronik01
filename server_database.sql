-- 1. Buat Database
CREATE DATABASE IF NOT EXISTS catalog_db;
USE catalog_db;

-- 2. Buat Tabel Produk
CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price INT NOT NULL,
    image_url TEXT,
    description TEXT,
    unit INT DEFAULT 0
);

-- 3. Isi Data Dummy
INSERT INTO products (name, price, description, unit) VALUES
('Kulkas 1 Pintu', 2000000, 'Kulkas 1 pintu dengan teknologi terkini.', 10),
('Fan Cooler', 3000000, 'Pendingin ruangan yang sejuk dan hemat energi.', 5),
('Television Slim', 4000000, 'Televisi dengan layar jernih dan desain tipis.', 8);
