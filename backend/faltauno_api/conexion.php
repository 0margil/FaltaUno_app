<?php
// Configuración de las credenciales de XAMPP
$host = "localhost";
$usuario = "root";       // Usuario por defecto en XAMPP
$password = "";          // Contraseña por defecto en XAMPP (vacía)
$base_datos = "faltauno_db"; // Base de datos del proyecto FaltaUno

try {
    // Establecer conexión usando PDO
    $conexion = new PDO("mysql:host=$host;dbname=$base_datos;charset=utf8", $usuario, $password);
    
    // Configurar PDO para que lance excepciones en caso de error
    $conexion->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    
    //echo "¡Conexión exitosa a la base de datos de FaltaUno!";

} catch(PDOException $e) {
    echo "Error de conexión: " . $e->getMessage();
}
?>