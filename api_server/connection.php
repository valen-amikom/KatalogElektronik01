<?php
header('Content-Type: application/json');

$servername = "localhost";
$username = "root"; // Default username XAMPP
$password = "";     // Default password XAMPP
$dbname = "project_bp2_db";

// Buat koneksi
$conn = new mysqli($servername, $username, $password, $dbname);

// Cek koneksi
if ($conn->connect_error) {
    die(json_encode(['status' => 'error', 'message' => 'Koneksi database gagal: ' . $conn->connect_error]));
}
?>