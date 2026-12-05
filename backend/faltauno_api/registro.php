<?php
require 'conexion.php';
header('Content-Type: application/json');

$nombre = $_POST['nombre'] ?? '';
$correo = $_POST['correo'] ?? '';

if (empty($nombre) || empty($correo)) {
    echo json_encode(["status" => "error", "message" => "Faltan datos por llenar."]);
    exit;
}

$dominio_requerido = "@upv.edu.mx";
if (substr($correo, -strlen($dominio_requerido)) !== $dominio_requerido) {
    echo json_encode(["status" => "error", "message" => "Solo se permite el acceso con correo institucional (@upv.edu.mx)."]);
    exit;
}

try {
    $stmt = $conexion->prepare("INSERT INTO Usuarios (nombre, correo) VALUES (:nombre, :correo)");
    $stmt->bindParam(':nombre', $nombre);
    $stmt->bindParam(':correo', $correo);
    if ($stmt->execute()) {
        echo json_encode(["status" => "success", "message" => "Usuario registrado exitosamente."]);
    }
} catch(PDOException $e) {
    echo json_encode(["status" => "error", "message" => "Error al registrar. Es posible que el correo ya exista."]);
}
?>