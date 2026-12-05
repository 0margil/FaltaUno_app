<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$correo = $_POST['correo'] ?? '';
$deporte = $_POST['deporte'] ?? '';
$hora_inicio = $_POST['hora_inicio'] ?? '12:00 PM';
$cupo = intval($_POST['cupo'] ?? 8);

if (empty($correo) || empty($deporte)) {
    echo json_encode(["status" => "error", "message" => "Faltan datos para crear la reta."]);
    exit;
}

try {
    // 1. Buscar el id_usuario del creador usando su correo
    $stmtUser = $conexion->prepare("SELECT id_usuario FROM Usuarios WHERE correo = :correo LIMIT 1");
    $stmtUser->bindParam(':correo', $correo);
    $stmtUser->execute();
    $usuario = $stmtUser->fetch(PDO::FETCH_ASSOC);

    if (!$usuario) {
        echo json_encode(["status" => "error", "message" => "Usuario creador no encontrado."]);
        exit;
    }

    $creador_id = $usuario['id_usuario'];

    // 2. Convertir la hora (ej. "11:00 AM") a formato DATETIME de MariaDB (YYYY-MM-DD HH:MM:SS)
    $hora_24 = date("H:i:s", strtotime($hora_inicio));
    $fecha_hora = date("Y-m-d") . " " . $hora_24;

    // 3. Insertar en la tabla Retas_Canchas
    $stmt = $conexion->prepare("INSERT INTO Retas_Canchas (creador_id, deporte, fecha_hora, cupo_maximo) VALUES (:creador_id, :deporte, :fecha_hora, :cupo)");
    $stmt->bindParam(':creador_id', $creador_id);
    $stmt->bindParam(':deporte', $deporte);
    $stmt->bindParam(':fecha_hora', $fecha_hora);
    $stmt->bindParam(':cupo', $cupo);

    if ($stmt->execute()) {
        echo json_encode([
            "status" => "success",
            "message" => "Reta publicada correctamente.",
            "id_reta" => $conexion->lastInsertId()
        ]);
    }
} catch (PDOException $e) {
    echo json_encode(["status" => "error", "message" => "Error al crear reta: " . $e->getMessage()]);
}
?>