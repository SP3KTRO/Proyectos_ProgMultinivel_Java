-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 09-12-2022 a las 07:04:15
-- Versión del servidor: 10.4.27-MariaDB
-- Versión de PHP: 7.4.33

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `vehiculosud`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `auto`
--

CREATE TABLE `auto` (
  `placaA` varchar(60) NOT NULL,
  `modeloA` int(11) NOT NULL,
  `marcaA` varchar(60) NOT NULL,
  `valorA` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `auto`
--

INSERT INTO `auto` (`placaA`, `modeloA`, `marcaA`, `valorA`) VALUES
('ABS123', 2016, 'Honda', 5500000),
('RTY456', 2000, 'Hyundai', 2500000),
('SSD231', 2004, 'Renault', 1200000),
('WER666', 1999, 'KIA', 4500000);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `formulario`
--

CREATE TABLE `formulario` (
  `nroF` varchar(60) NOT NULL,
  `tipo` varchar(10) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `id` varchar(25) NOT NULL,
  `email` varchar(50) NOT NULL,
  `telefono` varchar(25) NOT NULL,
  `marca` varchar(25) NOT NULL,
  `placa` varchar(10) NOT NULL,
  `modelo` int(10) NOT NULL,
  `valor` decimal(30,0) NOT NULL,
  `impuesto` decimal(30,0) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `formulario`
--

INSERT INTO `formulario` (`nroF`, `tipo`, `nombre`, `id`, `email`, `telefono`, `marca`, `placa`, `modelo`, `valor`, `impuesto`) VALUES
('FMR-106', 'Auto', 'Pedro Perez', '1010582159', 'pepesre@gmail.com', '3002569874', 'Honda', 'ABS123', 2016, '5500000', '550000'),
('FMR-113', 'Moto', 'Al-Bahad Mahed', '1025639785', 'qatar_2022@hotmail.com', '3002587469', 'Ducati', 'DFG123', 2019, '6000000', '600000'),
('FMR-268', 'Moto', 'Carlos Martinez', '1025963258', 'carlomag25@gmail.com', '3002145698', 'AKT', 'DSA12E', 2017, '3000000', '0'),
('FMR-317', 'Auto', 'Gloria Diaz', '51986478', 'glory345@gmail.com', '321456987', 'Hyundai', 'RTY456', 2010, '2500000', '250000'),
('FMR-423', 'Auto', 'Stefan Medina', '98365214', 'tronco35@hotmail.com', '321456987', 'KIA', 'WER666', 1999, '1500000', '750000'),
('FMR-431', 'Moto', 'Jessi Quintero', '1011369745', 'blablabla12@gmail.com', '3216547458', 'Kawasaki', 'QWE32R', 2020, '9600000', '960000'),
('FMR-647', 'Auto', 'Danilo Cortes', '1025418759', 'dnicort@yahoo.es', '3110259874', 'Renault', 'SSD231', 2004, '1200000', '120000');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `moto`
--

CREATE TABLE `moto` (
  `placaM` varchar(60) NOT NULL,
  `modeloM` int(11) NOT NULL,
  `marcaM` varchar(60) NOT NULL,
  `valorM` double NOT NULL,
  `cilindrajeM` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `moto`
--

INSERT INTO `moto` (`placaM`, `modeloM`, `marcaM`, `valorM`, `cilindrajeM`) VALUES
('DFG123', 2019, 'Ducati', 6000000, 350),
('DSA12E', 2017, 'AKT', 3000000, 110),
('QWE32R', 2020, 'Kawasaki', 9600000, 400);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `persona`
--

CREATE TABLE `persona` (
  `nombreP` varchar(60) NOT NULL,
  `emailP` varchar(60) NOT NULL,
  `idP` varchar(10) NOT NULL,
  `telefonoP` varchar(10) NOT NULL,
  `fNacP` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `persona`
--

INSERT INTO `persona` (`nombreP`, `emailP`, `idP`, `telefonoP`, `fNacP`) VALUES
('Pedro Perez', 'pepesre@gmail.com', '1010582159', '3002569874', 23),
('Jessi Quintero', 'blablabla12@gmail.com', '1011369745', '3216547458', 25),
('Danilo Cortes', 'dnicort@yahoo.es', '1025418759', '3110259874', 19),
('Al-Bahad Mahed', 'qatar_2022@hotmail.com', '1025639785', '3002587469', 21),
('Carlos Martinez', 'carlomagno123123@gmail.com', '1025963258', '3002145698', 21),
('Gloria Diaz', 'glory345@gmail.com', '51986478', '321456987', 53),
('Stefan Medina', 'tronco35@hotmail.com', '98365214', '321456987', 34);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `auto`
--
ALTER TABLE `auto`
  ADD PRIMARY KEY (`placaA`);

--
-- Indices de la tabla `formulario`
--
ALTER TABLE `formulario`
  ADD PRIMARY KEY (`nroF`);

--
-- Indices de la tabla `moto`
--
ALTER TABLE `moto`
  ADD PRIMARY KEY (`placaM`);

--
-- Indices de la tabla `persona`
--
ALTER TABLE `persona`
  ADD PRIMARY KEY (`idP`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
