CREATE DATABASE taller_orm;

\c taller_orm;

CREATE TABLE producto (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);

INSERT INTO producto(nombre, precio)
SELECT
    'Producto ' || i,
    (random() * 100) + 1
FROM generate_series(1, 100) AS i;

SELECT COUNT(*) AS total_registros FROM producto;
