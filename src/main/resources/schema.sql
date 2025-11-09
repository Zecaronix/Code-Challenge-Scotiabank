CREATE TABLE IF NOT EXISTS alumno (
    id SERIAL PRIMARY KEY,  -- Autogenerado
    nombre VARCHAR(255) NOT NULL,
    apellido VARCHAR(255) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    edad INT NOT NULL
    );
