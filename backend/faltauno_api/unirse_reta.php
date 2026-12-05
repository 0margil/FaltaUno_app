<?php
require 'conexion.php';
header('Content-Type: application/json; charset=utf-8');

$correo = $_POST['correo'] ?? '';
$id_reta = intval($_POST['id_reta'] ?? 0);

if (empty($correo) || $id_reta <= 0) {
    echo json_encode(["status" => "error", "message" => "Faltan datos para unirse a la reta."]);
    exit;
}

try {
    $stmtUser = $conexion->prepare("SELECT id_usuario FROM Usuarios WHERE correo = :correo LIMIT 1");
    $stmtUser->bindParam(':correo', $correo);
    $stmtUser->execute();
    $usuario = $stmtUser->fetch(PDO::FETCH_ASSOC);

    if (!$usuario) {
        echo json_encode(["status" => "error", "message" => "Usuario no encontrado."]);
        exit;
    }
    $id_usuario = (int)$usuario['id_usuario'];

    // Evita duplicar si el usuario toca unirse mas de una vez
    $stmtCheck = $conexion->prepare("SELECT 1 id_invitacion FROM Invitaciones_Asistencias WHERE id_reta = :id_reta AND id_usuario = :id_usuario LIMIT 1");
    $stmtCheck->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
    $stmtCheck->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
    $stmtCheck->execute();

    if ($stmtCheck->fetch()) {
        $stmtUpd = $conexion->prepare("UPDATE Invitaciones_Asistencias SET estado_asistencia = 'confirmado' WHERE id_reta = :id_reta AND id_usuario = :id_usuario");
        $stmtUpd->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
        $stmtUpd->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
        $stmtUpd->execute();
    } else {
        $stmtIns = $conexion->prepare("INSERT INTO Invitaciones_Asistencias (id_reta, id_usuario, estado_asistencia) VALUES (:id_reta, :id_usuario, 'confirmado')");
        $stmtIns->bindParam(':id_reta', $id_reta, PDO::PARAM_INT);
        $stmtIns->bindParam(':id_usuario', $id_usuario, PDO::PARAM_INT);
        $stmtIns->execute();
    }

    echo json_encode([
        "status" => "success",
        "message" => "Te uniste a la reta correctamente."
    ]);
} catch (PDOException $e) {
    echo json_encode(["status" => "error", "message" => "Error al unirse: " . $e->getMessage()]);
}
?>