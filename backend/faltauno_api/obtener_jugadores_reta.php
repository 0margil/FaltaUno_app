<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$id_reta = intval($_POST['id_reta'] ?? 0);

if ($id_reta <= 0) {
    echo json_encode(["status" => "error", "message" => "ID de reta no válido."]);
    exit;
}

try {
    // 1. Obtener primero al organizador (creador_id) de la reta
    $stmtOrg = $conexion->prepare("
        SELECT u.id_usuario, u.nombre, u.correo, u.reputacion
        FROM Retas_Canchas r
        INNER JOIN Usuarios u ON r.creador_id = u.id_usuario
        WHERE r.id_reta = :id_reta
        LIMIT 1
    ");
    $stmtOrg->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
    $stmtOrg->execute();
    $organizador = $stmtOrg->fetch(PDO::FETCH_ASSOC);

    $jugadores = [];
    $creador_id = 0;

    if ($organizador) {
        $creador_id = (int)$organizador['id_usuario'];
        $jugadores[] = [
            "nombre" => $organizador['nombre'],
            "correo" => $organizador['correo'],
            "reputacion" => (int)$organizador['reputacion']
        ];
    }

    // 2. Obtener a los demas jugadores confirmados en Invitaciones_Asistencias
    $stmtInv = $conexion->prepare("
        SELECT u.nombre, u.correo, u.reputacion
        FROM Invitaciones_Asistencias i
        INNER JOIN Usuarios u ON i.id_usuario = u.id_usuario
        WHERE i.id_reta = :id_reta
          AND i.estado_asistencia = 'confirmado'
          AND i.id_usuario != :creador_id
    ");
    $stmtInv->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
    $stmtInv->bindParam(':creador_id', $creador_id, PDO::PARAM_INT);
    $stmtInv->execute();
    $invitados = $stmtInv->fetchAll(PDO::FETCH_ASSOC);

    foreach ($invitados as $inv) {
        $jugadores[] = [
            "nombre" => $inv['nombre'],
            "correo" => $inv['correo'],
            "reputacion" => (int)$inv['reputacion']
        ];
    }

    echo json_encode([
        "status" => "success",
        "jugadores" => $jugadores
    ]);
} catch (PDOException $e) {
    echo json_encode(["status" => "error", "message" => "Error al cargar jugadores: " . $e->getMessage()]);
}
?>