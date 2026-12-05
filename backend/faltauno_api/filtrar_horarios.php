<?php
// 1. Conectar con la base de datos a través de tu archivo existente
require 'conexion.php';

// 2. Indicar que este archivo responderá en formato JSON para la app
header('Content-Type: application/json; charset=utf-8');

// 3. Recibir el día y la hora que envía la aplicación mediante POST
$dia = $_POST['dia'] ?? '';
$hora = $_POST['hora'] ?? '';

// Validar que no lleguen vacíos
if (empty($dia) || empty($hora)) {
    echo json_encode([
        "status" => "error",
        "message" => "Debes enviar el día y la hora para buscar jugadores disponibles."
    ]);
    exit;
}

// 4. Armar el bloque de texto a buscar (Ej: "Lunes_11:00" o coincidencias del día y hora)
$busqueda_combinada = "%" . $dia . "%" . $hora . "%";

try {
    // 5. Consultar en la tabla Usuarios quiénes tienen ese día y hora dentro de horarios_disponibles
    $sql = "SELECT id_usuario, nombre, correo, reputacion, horarios_disponibles 
            FROM Usuarios 
            WHERE horarios_disponibles LIKE :busqueda";
            
    $stmt = $conexion->prepare($sql);
    $stmt->bindParam(':busqueda', $busqueda_combinada);
    $stmt->execute();

    // 6. Obtener todos los estudiantes que coincidieron
    $jugadores = $stmt->fetchAll(PDO::FETCH_ASSOC);
    $total = count($jugadores);

    // 7. Responder en formato JSON con el conteo y la lista de jugadores
    echo json_encode([
        "status" => "success",
        "message" => "Según el horario elegido, hay $total compañeros disponibles en la escuela.",
        "total_disponibles" => $total,
        "jugadores" => $jugadores
    ]);

} catch (PDOException $e) {
    echo json_encode([
        "status" => "error",
        "message" => "Error al consultar horarios: " . $e->getMessage()
    ]);
}
?>