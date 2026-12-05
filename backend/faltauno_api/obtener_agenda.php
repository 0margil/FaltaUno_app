<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$correo = $_POST['correo'] ?? '';

if (empty($correo)) {
    echo json_encode(["status" => "error", "message" => "Falta el correo del usuario."]);
    exit;
}

try {
    // 1. Buscar el id_usuario a partir del correo
    $stmtUser = $conexion->prepare("SELECT id_usuario FROM Usuarios WHERE correo = :correo LIMIT 1");
    $stmtUser->bindParam(':correo', $correo);
    $stmtUser->execute();
    $usuario = $stmtUser->fetch(PDO::FETCH_ASSOC);

    if (!$usuario) {
        echo json_encode(["status" => "error", "message" => "Usuario no encontrado."]);
        exit;
    }
    $id_usuario = (int)$usuario['id_usuario'];

    // 2. Traer las retas donde el usuario es organizador o esta registrado en Invitaciones_Asistencias
    $sql = "SELECT DISTINCT
                r.id_reta,
                r.deporte,
                r.fecha_hora,
                r.cupo_maximo,
                r.creador_id,
                u.nombre AS organizador,
                u.reputacion AS rep_organizador,
                i.estado_asistencia,
                (1 + (SELECT COUNT(*) FROM Invitaciones_Asistencias ia
                      WHERE ia.id_reta = r.id_reta
                        AND ia.estado_asistencia = 'confirmado'
                        AND ia.id_usuario != r.creador_id)) AS inscritos
            FROM Retas_Canchas r
            INNER JOIN Usuarios u ON r.creador_id = u.id_usuario
            LEFT JOIN Invitaciones_Asistencias i
                   ON i.id_reta = r.id_reta AND i.id_usuario = :id_usuario
            WHERE r.creador_id = :id_usuario OR i.id_usuario = :id_usuario
            ORDER BY r.id_reta DESC";

    $stmt = $conexion->prepare($sql);
    $stmt->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
    $stmt->execute();
    $filas = $stmt->fetchAll(PDO::FETCH_ASSOC);

    $proximos = [];
    $historial = [];

    foreach ($filas as $f) {
        $timestamp = strtotime($f['fecha_hora']);
        $horaInicio = date("g:i A", $timestamp);
        $horaFin = date("g:i A", strtotime("+1 hour", $timestamp));
        $fechaTexto = (date("Y-m-d", $timestamp) === date("Y-m-d")) ? "HOY" : date("d/m", $timestamp);

        $esCreador = ((int)$f['creador_id'] === $id_usuario);
        $estadoBD = $f['estado_asistencia'] ?? ($esCreador ? 'confirmado' : 'pendiente');

        if ($estadoBD === 'falta_sin_aviso' || $estadoBD === 'rechazado_con_excusa') {
            // Va al historial con su impacto en reputacion
            $icono = (stripos($f['deporte'], 'Fútbol') !== false) ? "⚽" : "🏀";
            $impacto = ($estadoBD === 'falta_sin_aviso') ? "Canceló / Falta ⭐ -1" : "Justificada ⭐ 0";
            $historial[] = [
                "id" => (int)$f['id_reta'],
                "titulo" => "$icono {$f['deporte']} ($fechaTexto)",
                "impacto" => $impacto
            ];
        } else {
            // Va a proximos partidos confirmados
            $etiquetaEstado = $esCreador ? "Organizador ✔️" : "Confirmado ✔️";
            $proximos[] = [
                "id" => (int)$f['id_reta'],
                "deporte" => $f['deporte'],
                "cancha" => "Cancha techada UPV",
                "fecha" => $fechaTexto,
                "horario" => "$horaInicio - $horaFin",
                "inscritos" => (int)$f['inscritos'],
                "cupo_maximo" => (int)$f['cupo_maximo'],
                "organizador" => $f['organizador'],
                "rep_organizador" => (int)$f['rep_organizador'],
                "estado" => $etiquetaEstado
            ];
        }
    }

    echo json_encode([
        "status" => "success",
        "proximos" => $proximos,
        "historial" => $historial
    ]);
} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error al obtener agenda: " . $e->getMessage()
    ]);
}
?>