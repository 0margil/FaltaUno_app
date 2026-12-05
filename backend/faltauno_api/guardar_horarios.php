<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$correo = $_POST['correo'] ?? '';
$horarios = $_POST['horarios'] ?? '';

if (empty($correo) || empty($horarios)) {
    echo json_encode([
        "status" => "error",
        "message" => "Faltan datos (correo u horarios)."
    ]);
    exit;
}

if (json_decode($horarios) === null) {
    echo json_encode([
        "status" => "error",
        "message" => "El formato de horarios no es válido."
    ]);
    exit;
}

try {
    $stmt = $conexion->prepare("UPDATE Usuarios SET horarios_disponibles = :horarios WHERE correo = :correo");
    $stmt->bindParam(':horarios', $horarios);
    $stmt->bindParam(':correo', $correo);

    if ($stmt->execute()) {
        echo json_encode([
            "status" => "success",
            "message" => "Horarios guardados correctamente."
        ]);
    }
} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error al guardar horarios: " . $e->getMessage()
    ]);
}
?>