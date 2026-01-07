<?php
include 'connection.php';

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    $sql = "SELECT * FROM products ORDER BY id DESC";
    $result = $conn->query($sql);

    if ($result->num_rows > 0) {
        $products = array();
        while($row = $result->fetch_assoc()) {
            $products[] = $row;
        }
        echo json_encode(['status' => 'success', 'data' => $products]);
    } else {
        echo json_encode(['status' => 'success', 'data' => []]);
    }

    $conn->close();
} else {
    echo json_encode(['status' => 'error', 'message' => 'Metode request tidak valid']);
}
?>