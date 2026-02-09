-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 14-12-2022 a las 21:47:06
-- Versión del servidor: 10.4.24-MariaDB
-- Versión de PHP: 7.4.29

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `barud`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administrador`
--

CREATE TABLE `administrador` (
  `nombreP` varchar(60) NOT NULL,
  `idP` varchar(60) NOT NULL,
  `Edad` int(11) NOT NULL,
  `Codigo` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `administrador`
--

INSERT INTO `administrador` (`nombreP`, `idP`, `Edad`, `Codigo`) VALUES
('Stiven Velasquez', '1024598166', 23, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `nombreP` varchar(60) NOT NULL,
  `idP` varchar(50) NOT NULL,
  `Edad` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`nombreP`, `idP`, `Edad`) VALUES
('Daniel Diaz', '1025147874', 23),
('Jairo Silva', '57987452', 54),
('Pepe Gomez', '1024514785', 22),
('Pedro Perez', '1025147874', 22),
('Camila Gomez', '1011258987', 23),
('Daniela Acosta', '1026589874', 22),
('David Hernandez', '1023698547', 22),
('Laura Peña', '1025147896', 21),
('Duvan Vaca', '1025147874', 33),
('a', '1', 20),
('zz', '1', 22),
('a', '1', 22);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `Producto` varchar(60) NOT NULL,
  `PrecioUnitario` int(11) NOT NULL,
  `Cantidad` int(11) NOT NULL,
  `Subtotal` decimal(30,0) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`Producto`, `PrecioUnitario`, `Cantidad`, `Subtotal`) VALUES
('Todo Rico ', 5000, 1, '5000'),
('Gomitas ', 2500, 1, '2500'),
('Todo Rico ', 5000, 2, '10000'),
('Club Colombia ', 5000, 2, '10000'),
('Todo Rico ', 5000, 1, '5000'),
('Club Colombia ', 5000, 3, '15000'),
('Whiskey ', 95000, 1, '95000'),
('Gomitas ', 2500, 3, '7500'),
('Club Colombia ', 5000, 6, '30000'),
('Todo Rico ', 5000, 3, '15000'),
('Corona ', 6000, 2, '12000'),
('Club Colombia ', 5000, 3, '15000'),
('Club Colombia ', 5000, 7, '35000');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
