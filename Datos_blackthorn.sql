-- Precaución: Drops para borrar las tablas (Descomentar para ejecutar)

-- DROP TABLE BODEGA_GRANDE CASCADE CONSTRAINTS;
-- DROP TABLE BODEGA_MEDIANA CASCADE CONSTRAINTS;
-- DROP TABLE CASILLERO CASCADE CONSTRAINTS;
-- DROP TABLE CLIENTE CASCADE CONSTRAINTS;

CREATE TABLE CLIENTE (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    rut VARCHAR2(15) NOT NULL UNIQUE,
    nombre VARCHAR2(50) NOT NULL,
    apellido VARCHAR2(50) NOT NULL,
    telefono VARCHAR2(20) NOT NULL,
    correo_electronico VARCHAR2(100) NOT NULL UNIQUE
);

CREATE TABLE CASILLERO (
    id VARCHAR2(10) PRIMARY KEY,
    estado VARCHAR2(20) NOT NULL CHECK (estado IN ('Disponible', 'Arrendado', 'En Mantenimiento')),
    precio_base_mensual NUMBER(10, 2) NOT NULL CHECK (precio_base_mensual >= 0),
    metros_cuadrados NUMBER(6, 2) NOT NULL CHECK (metros_cuadrados > 0),
    arrendatario_id NUMBER REFERENCES CLIENTE(id),
    tipo_seguridad VARCHAR2(10) NOT NULL CHECK (tipo_seguridad IN ('Basico', 'Medio', 'Alto'))
);

CREATE TABLE BODEGA_MEDIANA (
    id VARCHAR2(10) PRIMARY KEY,
    estado VARCHAR2(20) NOT NULL CHECK (estado IN ('Disponible', 'Arrendado', 'En Mantenimiento')),
    precio_base_mensual NUMBER(10 ,2) NOT NULL CHECK (precio_base_mensual >= 0),
    metros_cuadrados NUMBER(6, 2) NOT NULL CHECK (metros_cuadrados > 0),
    arrendatario_id NUMBER REFERENCES CLIENTE(id),
    altura_metros NUMBER(5, 2) NOT NULL CHECK (altura_metros > 0),
    capacidad_maxima_kg NUMBER(8, 2) NOT NULL CHECK (capacidad_maxima_kg > 0)
);

CREATE TABLE BODEGA_GRANDE (
    id VARCHAR2(10) PRIMARY KEY,
    estado VARCHAR2(20) NOT NULL CHECK (estado IN ('Disponible', 'Arrendado', 'En Mantenimiento')),
    precio_base_mensual NUMBER(10, 2) NOT NULL CHECK (precio_base_mensual >= 0),
    metros_cuadrados NUMBER(6, 2) NOT NULL CHECK (metros_cuadrados > 0),
    arrendatario_id NUMBER REFERENCES CLIENTE(id),
    altura_metros NUMBER(5, 2) NOT NULL CHECK (altura_metros > 0),
    capacidad_maxima_kg NUMBER(8, 2) NOT NULL CHECK (capacidad_maxima_kg > 0),
    acceso_vehicular NUMBER(1) NOT NULL CHECK (acceso_vehicular IN (0, 1))
);

INSERT INTO CLIENTE (rut, nombre, apellido, telefono, correo_electronico) VALUES ('16.482.910-3', 'Camila', 'Rojas', '+56984123091', 'camila.rojas@correo.cl');
INSERT INTO CLIENTE (rut, nombre, apellido, telefono, correo_electronico) VALUES ('18.239.471-8', 'Matias', 'Contreras', '+56976543218', 'm.contreras@correo.cl');
INSERT INTO CLIENTE (rut, nombre, apellido, telefono, correo_electronico) VALUES ('15.904.312-K', 'Valentina', 'Sepulveda', '+56991287450', 'val.sepulveda@correo.cl');
INSERT INTO CLIENTE (rut, nombre, apellido, telefono, correo_electronico) VALUES ('19.765.104-2', 'Javier', 'Morales', '+56965419823', 'javier.morales@correo.cl');

INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES ('BT-001', 'Disponible', 12000.00, 1.50, NULL, 'Basico');
INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES ('BT-002', 'Arrendado', 15000.00, 2.00, 1, 'Medio');
INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES ('BT-003', 'En Mantenimiento', 18000.00, 2.00, NULL, 'Alto');
INSERT INTO CASILLERO (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, tipo_seguridad) VALUES ('BT-004', 'Arrendado', 12000.00, 1.50, 1, 'Basico');

INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg) VALUES ('BT-005', 'Arrendado', 45000.00, 12.00, 1, 3.00, 1500.00);
INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg) VALUES ('BT-006', 'Disponible', 50000.00, 15.00, NULL, 3.20, 2000.00);
INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg) VALUES ('BT-007', 'Arrendado', 48000.00, 10.00, 2, 2.80, 1200.00);
INSERT INTO BODEGA_MEDIANA (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg) VALUES ('BT-008', 'En Mantenimiento', 52000.00, 18.00, NULL, 3.50, 2500.00);

INSERT INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES ('BT-009', 'Arrendado', 90000.00, 35.00, 3, 4.50, 6000.00, 1);
INSERT INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES ('BT-010', 'Disponible', 85000.00, 30.00, NULL, 4.00, 5000.00, 0);
INSERT INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES ('BT-011', 'Arrendado', 95000.00, 40.00, 4, 5.00, 8000.00, 1);
INSERT INTO BODEGA_GRANDE (id, estado, precio_base_mensual, metros_cuadrados, arrendatario_id, altura_metros, capacidad_maxima_kg, acceso_vehicular) VALUES ('BT-012', 'En Mantenimiento', 88000.00, 32.00, NULL, 4.20, 5500.00, 0);

COMMIT;