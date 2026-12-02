-- ============================================================================
-- SCRIPT DE ESTRUCTURA DE BASE DE DATOS - VECINAPP (SQLite / Room)
-- ============================================================================

PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS publicaciones (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    titulo TEXT NOT NULL,
    descripcion TEXT,
    categoria TEXT NOT NULL,
    tipoOperacion TEXT NOT NULL,
    precio REAL NOT NULL DEFAULT 0.0,
    distrito TEXT NOT NULL,
    distanciaKm REAL NOT NULL DEFAULT 0.0,
    disponible INTEGER NOT NULL DEFAULT 1,
    ratingPromedio REAL NOT NULL DEFAULT 0.0,
    totalValoraciones INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS solicitudes (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    publicacionId INTEGER NOT NULL,
    solicitante TEXT NOT NULL,
    estado TEXT NOT NULL DEFAULT 'Pendiente',
    fechaHora INTEGER NOT NULL,
    FOREIGN KEY (publicacionId) REFERENCES publicaciones(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS mensajes (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    publicacionId INTEGER NOT NULL,
    emisor TEXT NOT NULL,
    contenido TEXT NOT NULL,
    timestamp INTEGER NOT NULL,
    FOREIGN KEY (publicacionId) REFERENCES publicaciones(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS valoraciones (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    publicacionId INTEGER NOT NULL,
    autor TEXT NOT NULL,
    puntuacion INTEGER NOT NULL CHECK (puntuacion BETWEEN 1 AND 5),
    comentario TEXT,
    FOREIGN KEY (publicacionId) REFERENCES publicaciones(id) ON DELETE CASCADE
);