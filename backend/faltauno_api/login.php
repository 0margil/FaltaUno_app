<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$correo = $_POST['correo'] ?? '';

if (empty($correo)) {
    echo json_encode([
        "status" => "error",
        "message" => "Ingresa tu correo institucional."
    ]);
    exit;
}

try {
    $stmt = $conexion->prepare("SELECT id_usuario, nombre, correo, reputacion, horarios_disponibles FROM Usuarios WHERE correo = :correo LIMIT 1");
    $stmt->bindParam(':correo', $correo);
    $stmt->execute();
    $usuario = $stmt->fetch(PDO::FETCH_ASSOC);

    if (!$usuario) {
        echo json_encode([
            "status" => "error",
            "message" => "No existe una cuenta registrada con ese correo."
        ]);
        exit;
    }

    $horarios = json_decode($usuario['horarios_disponibles'] ?? '[]', true);
    if (!is_array($horarios)) {
        $horarios = [];
    }

    echo json_encode([
        "status" => "success",
        "nombre" => $usuario['nombre'],
        "correo" => $usuario['correo'],
        "reputacion" => intval($usuario['reputacion']),
        "horarios" => $horarios
    ]);
} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error en el servidor: " . $e->getMessage()
    ]);
}
?>