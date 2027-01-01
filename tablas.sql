CREATE TABLE `usuario` (
   `id_usuario` int NOT NULL AUTO_INCREMENT,
   `altura` double DEFAULT NULL,
   `peso` double DEFAULT NULL,
   `objetivo` varchar(30) NOT NULL,
   `fecha_inicio` date DEFAULT NULL,
   PRIMARY KEY (`id_usuario`)
 ) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


  CREATE TABLE `recomendacion` (
     `id_recomendacion` int NOT NULL AUTO_INCREMENT,
     `id_usuario` int DEFAULT NULL,
     `objetivo` varchar(30) DEFAULT NULL,
     `nombre` varchar(30) DEFAULT NULL,
     PRIMARY KEY (`id_recomendacion`),
     KEY `id_usuario` (`id_usuario`),
     CONSTRAINT `recomendacion_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario` (`id_usuario`)
   ) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


CREATE TABLE `ejercicio` (
   `id_ejercicio` int NOT NULL AUTO_INCREMENT,
   `id_recomendacion` int DEFAULT NULL,
   `nombre` varchar(30) DEFAULT NULL,
   `posicion` int DEFAULT NULL,
   PRIMARY KEY (`id_ejercicio`),
   KEY `id_recomendacion` (`id_recomendacion`),
   CONSTRAINT `ejercicio_ibfk_1` FOREIGN KEY (`id_recomendacion`) REFERENCES `recomendacion` (`id_recomendacion`)
 ) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci


 CREATE TABLE `alimentacion` (
    `id_alimentacion` int NOT NULL AUTO_INCREMENT,
    `id_recomendacion` int DEFAULT NULL,
    `nombre_alimento` varchar(50) DEFAULT NULL,
    `calorias` double DEFAULT NULL,
    `posicion` int DEFAULT NULL,
    PRIMARY KEY (`id_alimentacion`),
    KEY `id_recomendacion` (`id_recomendacion`),
    CONSTRAINT `alimentacion_ibfk_1` FOREIGN KEY (`id_recomendacion`) REFERENCES `recomendacion` (`id_recomendacion`)
  ) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci
