<?php
include_once "koneks.php";

header('Access-Control-Allow-Origin: *');
header('Content-Type: application/json');

$json = file_get_contents('php://input');
$data = json_decode($json, true);

$nama   = trim($data['nama'] ?? '');
$alamat = trim($data['alamat'] ?? '');
$telpon = trim($data['telpon'] ?? '');

if (empty($nama) || empty($alamat) || empty($telpon)) {
    header('HTTP/1.1 400 Bad Request');
    die(json_encode(['error' => 'Data tidak boleh kosong']));
} else {
    $query = mysqli_query(
        $conn,
        "INSERT INTO teman (nama, alamat, telpon) VALUES ('$nama', '$alamat', '$telpon')"
    );

    if ($query && mysqli_affected_rows($conn) > 0) {
        echo json_encode(['message' => 'Data berhasil ditambahkan']);
    } else {
        header('HTTP/1.1 500 Internal Server Error');
        echo json_encode(['error' => 'Gagal menambahkan data']);
    }
}
?>