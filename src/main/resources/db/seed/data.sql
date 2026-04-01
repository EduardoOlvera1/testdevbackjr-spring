INSERT INTO areas (id, nombre, status, fecha_creacion) VALUES
('1', 'Default', 1, GETDATE()),
('2', 'BBVA', 1, GETDATE()),
('3', 'Banamex', 1, GETDATE());

INSERT INTO users (id, apellido_materno, apellido_paterno, fecha_creacion, last_login_attempt, [login], nombres, password, status, tipo, area_id) VALUES
('1', 'Admin', 'Admin', GETDATE(), GETDATE(), 'admin', 'Admin', HASHBYTES('MD5', 'admin123'), 1, 1, '1'),
('2', 'User', 'User', GETDATE(), GETDATE(), 'user', 'User', HASHBYTES('MD5', 'user123'), 1, 2, '2'),
('3', 'Guest', 'Guest', GETDATE(), GETDATE(), 'guest', 'Guest', HASHBYTES('MD5', 'guest123'), 1, 3, '3');

INSERT INTO logins (id, extension, fecha, tipo_movimiento, user_id) VALUES
('1', -1, '2024-06-01T14:31:54', 1, '1'),
('1', -1, '2024-06-01T14:55:22', 0, '1'),
('2', -1, '2024-06-01T10:10:11', 1, '2'),
('2', -1, '2024-06-15T20:25:33', 0, '2'),
('3', -1, '2024-12-01T16:00:00', 1, '3');
('3', -1, '2024-12-24T12:00:00', 0, '3');