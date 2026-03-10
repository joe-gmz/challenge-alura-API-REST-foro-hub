CREATE TABLE topicos (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(100) NOT NULL,
    mensaje VARCHAR(700) NOT NULL UNIQUE,
    fecha_creacion VARCHAR(12) NOT NULL UNIQUE,
    status VARCHAR(20) NOT NULL,
    autor VARCHAR(50) NOT NULL,
    nombre_curso VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
);