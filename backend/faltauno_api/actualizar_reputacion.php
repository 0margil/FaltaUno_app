<?php
// 1. Conectar con la base de datos
require 'conexion.php';

// 2. Indicar que la respuesta será en formato JSON
header('Content-Type: application/json; charset=utf-8');

// 3. Recibir los datos por POST desde la app
$id_usuario = $_POST['id_usuario'] ?? '';               // El jugador al que se le evalúa la asistencia
$estado_asistencia = $_POST['estado_asistencia'] ?? ''; // 'confirmado', 'cancelacion_tardia', 'falta_sin_aviso', 'rechazado_con_excusa'
$id_reta = $_POST['id_reta'] ?? '';                     // ID del partido (opcional para pruebas simples, obligatorio para validar creador)
$id_creador = $_POST['id_creador'] ?? '';               // ID de quien está tomando la decisión
$motivo_rechazo = $_POST['motivo_rechazo'] ?? '';       // Texto de la excusa del jugador
$decision_creador = $_POST['decision_creador'] ?? '';   // 'aprobar' (justificada) o 'rechazar' (no justificada)

$correo = $_POST['correo'] ?? '';

// Si la app envia el correo en lugar del id_usuario, lo buscamos automaticamente
if (empty($id_usuario) && !empty($correo)) {
    $stmt_id = $conexion->prepare("SELECT id_usuario FROM Usuarios WHERE correo = :correo LIMIT 1");
    $stmt_id->bindParam(':correo', $correo);
    $stmt_id->execute();
    $fila = $stmt_id->fetch(PDO::FETCH_ASSOC);
    if ($fila) {
        $id_usuario = $fila['id_usuario'];
    }
}

if (empty($id_usuario) || empty($estado_asistencia)) {
    echo json_encode([
        "status" => "error",
        "message" => "Faltan datos obligatorios (id_usuario o estado_asistencia)."
    ]);
    exit;
}

try {
    // 4. Si se envía id_reta e id_creador, verificar que realmente sea el organizador de esa reta
    if (!empty($id_reta) && !empty($id_creador)) {
        $stmt_creador = $conexion->prepare("SELECT creador_id FROM Retas_Canchas WHERE id_reta = :id_reta");
        $stmt_creador->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
        $stmt_creador->execute();
        $reta = $stmt_creador->fetch(PDO::FETCH_ASSOC);

        if (!$reta || (int)$reta['creador_id'] !== (int)$id_creador) {
            echo json_encode([
                "status" => "error",
                "message" => "Acceso denegado: Solo el creador de la reta puede decidir si la inasistencia es justificable o calificar asistencias."
            ]);
            exit;
        }
    }

    // 5. Lógica matemática de reputación y decisión del creador
    $cambio_puntos = 0;
    $estado_final_bd = $estado_asistencia;
    $explicacion = "";

    if ($estado_asistencia === 'confirmado') {
        $cambio_puntos = 1;
        $explicacion = "¡Asistencia confirmada! El jugador ganó +1 estrella (⭐).";

    } elseif ($estado_asistencia === 'cancelacion_tardia' || $estado_asistencia === 'falta_sin_aviso') {
        $cambio_puntos = -1;
        $estado_final_bd = 'falta_sin_aviso';
        $explicacion = "Penalización aplicada: se restó 1 estrella (⭐) de la reputación.";

    } elseif ($estado_asistencia === 'rechazado_con_excusa') {
        // Validar que exista un motivo escrito
        if (empty($motivo_rechazo)) {
            echo json_encode([
                "status" => "error",
                "message" => "Debes escribir el motivo_rechazo para solicitar una inasistencia justificada."
            ]);
            exit;
        }

        // Evaluar qué decidió el creador de la reta sobre la excusa
        if ($decision_creador === 'aprobar') {
            $cambio_puntos = 0; // No quita estrellas
            $estado_final_bd = 'rechazado_con_excusa';
            $explicacion = "El creador de la reta aprobó tu justificación ('$motivo_rechazo'). No perdiste estrellas (0 puntos).";
            
        } elseif ($decision_creador === 'rechazar') {
            $cambio_puntos = -1; // El creador decidió que NO es justificable -> quita 1 estrella
            $estado_final_bd = 'falta_sin_aviso';
            $explicacion = "El creador de la reta rechazó la justificación. Se aplicó la penalización de -1 estrella (⭐).";
            
        } else {
            // Si el jugador apenas envió la excusa y el creador aún no decide
            $cambio_puntos = 0;
            $estado_final_bd = 'rechazado_con_excusa';
            $explicacion = "Excusa enviada ('$motivo_rechazo'). En espera de que el creador de la reta decida si es justificable.";
        }
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "Estado de asistencia no válido."
        ]);
        exit;
    }

    // 6. Si se indicó id_reta, actualizar también el registro en la tabla Invitaciones_Asistencias
    if (!empty($id_reta)) {
        $sql_inv = "UPDATE Invitaciones_Asistencias 
                    SET estado_asistencia = :estado, motivo_rechazo = :motivo 
                    WHERE id_reta = :id_reta AND id_usuario = :id_usuario";
        $stmt_inv = $conexion->prepare($sql_inv);
        $stmt_inv->bindParam(':estado', $estado_final_bd);
        $stmt_inv->bindParam(':motivo', $motivo_rechazo);
        $stmt_inv->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
        $stmt_inv->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
        $stmt_inv->execute();
    }

    // 7. Actualizar las estrellas del jugador en la tabla Usuarios (sin bajar de 0)
    $sql_user = "UPDATE Usuarios 
                 SET reputacion = GREATEST(0, reputacion + :puntos) 
                 WHERE id_usuario = :id_usuario";
    $stmt_user = $conexion->prepare($sql_user);
    $stmt_user->bindParam(':puntos', $cambio_puntos, PDO::PARAM_INT);
    $stmt_user->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
    $stmt_user->execute();

    // 8. Consultar cómo quedó el jugador
    $stmt_consulta = $conexion->prepare("SELECT id_usuario, nombre, reputacion FROM Usuarios WHERE id_usuario = :id_usuario");
    $stmt_consulta->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
    $stmt_consulta->execute();
    $usuario_actualizado = $stmt_consulta->fetch(PDO::FETCH_ASSOC);

    echo json_encode([
        "status" => "success",
        "message" => $explicacion,
        "cambio_estrellas" => $cambio_puntos,
        "estado_registrado" => $estado_final_bd,
        "usuario" => $usuario_actualizado
    ]);

} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error en la base de datos: " . $e->getMessage()
    ]);
}
?>