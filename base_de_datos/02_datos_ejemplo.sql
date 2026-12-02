-- ============================================================================
-- SCRIPT DE DATOS DE EJEMPLO - VECINAPP (Huánuco: Amarilis, Las Moras, Pillco Marca)
-- ============================================================================

INSERT INTO publicaciones (id, titulo, descripcion, categoria, tipoOperacion, precio, distrito, distanciaKm, disponible, ratingPromedio, totalValoraciones) VALUES
(1, 'Paseo de perros', 'Paseo responsable de mascotas por parques de Las Moras en horario de tarde.', 'Servicios', 'Intercambio', 0.00, 'Las Moras', 2.8, 1, 4.5, 2),
(2, 'Mesa plegable', 'Mesa plegable de madera resistente, ideal para reuniones familiares.', 'Hogar', 'Préstamo', 0.00, 'Amarilis', 0.6, 1, 4.0, 3),
(3, 'Bicicleta urbana', 'Bicicleta aro 26 en buen estado con frenos recién ajustados.', 'Deportes', 'Venta', 180.00, 'Pillco Marca', 2.1, 1, 4.0, 2),
(4, 'Clases de matemática', 'Reforzamiento escolar de álgebra y geometría para nivel secundaria.', 'Servicios', 'Intercambio', 0.00, 'Amarilis', 1.4, 1, 4.8, 5);

INSERT INTO solicitudes (id, publicacionId, solicitante, estado, fechaHora) VALUES
(1, 2, 'Carlos Mendoza', 'Aceptada', 1733080000000),
(2, 1, 'Lucía Vargas', 'Pendiente', 1733083600000);

INSERT INTO mensajes (id, publicacionId, emisor, contenido, timestamp) VALUES
(1, 2, 'Carlos Mendoza', 'Hola vecino, ¿podría prestarme la mesa plegable para este sábado?', 1733080500000),
(2, 2, 'Vecino Local', 'Claro que sí, puedes recogerla a partir de las 10:00 a.m. en Amarilis.', 1733080900000);

INSERT INTO valoraciones (id, publicacionId, autor, puntuacion, comentario) VALUES
(1, 2, 'Carlos Mendoza', 5, 'Excelente estado y muy amable en la coordinación.'),
(2, 1, 'Lucía Vargas', 4, 'Muy puntual con el paseo de mi mascota.');