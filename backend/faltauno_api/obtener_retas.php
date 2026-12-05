<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

try {
    $sql = "SELECT 
                r.id_reta,
                r.deporte,
                r.fecha_hora,
                r.cupo_maximo,
                u.nombre AS organizador,
                u.reputacion AS rep_organizador,
                (1 + (SELECT COUNT(*) FROM Invitaciones_Asistencias i 
                      WHERE i.id_reta = r.id_reta 
                        AND i.estado_asistencia = 'confirmado' 
                        AND i.id_usuario != r.creador_id)) AS inscritos
            FROM Retas_Canchas r
            INNER JOIN Usuarios u ON r.creador_id = u.id_usuario
            ORDER BY r.id_reta DESC";

    $stmt =$conexion->prepare($sql);$stmt->execute();
    $filas =$stmt->fetchAll(PDO::FETCH_ASSOC);

    $retas = [];
    foreach ($filas as $f) {$timestamp = strtotime($f['fecha_hora']);$horaInicio = date("g:i A", $timestamp);$horaFin = date("g:i A", strtotime("+1 hour", $timestamp));$fechaTexto = (date("Y-m-d", $timestamp) === date("Y-m-d")) ? "HOY" : date("d/m", $timestamp);

        $retas[] = [
            "id" => (int)$f['id_reta'],
            "deporte" => $f['deporte'],
            "cancha" => "Cancha techada UPV",
            "fecha" => $fechaTexto,
            "horario" => "$horaInicio -$horaFin",
            "inscritos" => (int)$f['inscritos'],
            "cupo_maximo" => (int)$f['cupo_maximo'],
            "organizador" => $f['organizador'],
            "rep_organizador" => (int)$f['rep_organizador']
        ];
    }

    echo json_encode([
        "status" => "success",
        "retas" => $retas
    ]);
} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error al obtener retas: " . $e->getMessage()
    ]);
}
?>