-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 26-11-2026 a las 15:29:14
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `faltauno_db`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `invitaciones_asistencias`
--

CREATE TABLE `invitaciones_asistencias` (
  `id_invitacion` int(11) NOT NULL,
  `id_reta` int(11) NOT NULL,
  `id_usuario` int(11) NOT NULL,
  `estado_asistencia` enum('pendiente','confirmado','rechazado_con_excusa','falta_sin_aviso') DEFAULT 'pendiente',
  `motivo_rechazo` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `retas_canchas`
--

CREATE TABLE `retas_canchas` (
  `id_reta` int(11) NOT NULL,
  `creador_id` int(11) NOT NULL,
  `deporte` enum('Fútbol','Básquetbol') NOT NULL,
  `fecha_hora` datetime NOT NULL,
  `cupo_maximo` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id_usuario` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) NOT NULL,
  `reputacion` int(11) DEFAULT 0,
  `horarios_disponibles` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL CHECK (json_valid(`horarios_disponibles`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `invitaciones_asistencias`
--
ALTER TABLE `invitaciones_asistencias`
  ADD PRIMARY KEY (`id_invitacion`),
  ADD KEY `id_reta` (`id_reta`),
  ADD KEY `id_usuario` (`id_usuario`);

--
-- Indices de la tabla `retas_canchas`
--
ALTER TABLE `retas_canchas`
  ADD PRIMARY KEY (`id_reta`),
  ADD KEY `creador_id` (`creador_id`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id_usuario`),
  ADD UNIQUE KEY `correo` (`correo`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `invitaciones_asistencias`
--
ALTER TABLE `invitaciones_asistencias`
  MODIFY `id_invitacion` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `retas_canchas`
--
ALTER TABLE `retas_canchas`
  MODIFY `id_reta` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id_usuario` int(11) NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `invitaciones_asistencias`
--
ALTER TABLE `invitaciones_asistencias`
  ADD CONSTRAINT `invitaciones_asistencias_ibfk_1` FOREIGN KEY (`id_reta`) REFERENCES `retas_canchas` (`id_reta`) ON DELETE CASCADE,
  ADD CONSTRAINT `invitaciones_asistencias_ibfk_2` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`) ON DELETE CASCADE;

--
-- Filtros para la tabla `retas_canchas`
--
ALTER TABLE `retas_canchas`
  ADD CONSTRAINT `retas_canchas_ibfk_1` FOREIGN KEY (`creador_id`) REFERENCES `usuarios` (`id_usuario`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
