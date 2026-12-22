insert into paquete (nombre, origen, destino, num_personas, precio, precio_min, precio_max) values ('riviera maya 7d', 'madrid', 'cancún', 2, 1899.00, 1499.00, 2199.00);
insert into paquete (nombre, origen, destino, num_personas, precio, precio_min, precio_max) values ('londres express', 'barcelona', 'londres', 1, 499.00, 399.00, 699.00);
insert into paquete (nombre, origen, destino, num_personas, precio, precio_min, precio_max) values ('fiordos noruegos', 'madrid', 'bergen', 4, 2599.00, 2199.00, 2999.00);

insert into oferta (paquete, precio, fecha_inicio, fecha_fin, cantidad) values (1, 1699.00, '2025-05-01 00:00:00', '2025-05-31 23:59:59', 15);
insert into oferta (paquete, precio, fecha_inicio, fecha_fin, cantidad) values (2, 449.00, '2025-04-28 00:00:00', '2025-05-05 23:59:59', 30);
insert into oferta (paquete, precio, fecha_inicio, fecha_fin, cantidad) values (3, 2399.00, '2025-06-10 00:00:00', '2025-06-30 23:59:59', 10);

insert into empresa (cif, nombre, ubicacion, telefono, correo, iban, aerolinea, tipoaerolinea, hotel, estrellas, operador_transporte, medio_transporte, restaurante, tipo_comida, actividad) values ('a1234567b', 'aeroiberia', 'madrid‑barajas', '912345678', 'info@aeroiberia.es', 'es7620770024003102575766', true, 'regular', false, null, false, null, false, null, false);
insert into empresa (cif, nombre, ubicacion, telefono, correo, iban, aerolinea, tipoaerolinea, hotel, estrellas, operador_transporte, medio_transporte, restaurante, tipo_comida, actividad) values ('b7654321c', 'hotel fjord', 'bergen', '+4755555555', 'reservas@fjord.no', 'no9386011117937', false, null, true, 4, false, null, false, null, false);
insert into empresa (cif, nombre, ubicacion, telefono, correo, iban, aerolinea, tipoaerolinea, hotel, estrellas, operador_transporte, medio_transporte, restaurante, tipo_comida, actividad) values ('c1112223d', 'tours viking', 'oslo', '+4744444444', 'hola@viking.no', 'no9386011117938', false, null, false, null, true, 'autobús', false, null, true);

insert into conformar (empresa, paquete) values ('a1234567b', 1);
insert into conformar (empresa, paquete) values ('b7654321c', 3);
insert into conformar (empresa, paquete) values ('c1112223d', 3);

insert into cliente (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: pass123
('00000000a', 'eMNnf84+w5gcJkLWuW1MOw==', 'laura gómez', 'laura@gmail.com', '600111222', 'c/ gran vía 12, madrid', 'es91 2100 0418 4502 0005 1332');
insert into cliente (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: clave456
('11111111b', 'V024dUAZSJizZsJ9Rk5dAg==', 'pedro ruiz', 'pedro@yahoo.es', '600333444', 'av. américa 7, sevilla', 'es91 2100 0418 4502 0005 1332');
insert into cliente (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: isa
('53973968c', 'TXpTjYwDAR6TM69+Dww7Xg==', 'isabel gude', 'isa@gmail.com', '674579556', 'av. américa 7, vigo', 'es91 2100 0418 4502 0005 1332');
insert into cliente (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: hola789
('22222222c', 'SFhtrenIoiFin0SQT/MPAw==', 'ana lópez', 'ana@hotmail.com', '600555666', 'rambla 20, barcelona', 'es91 2100 0418 4502 0005 1332');

insert into trabajador (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: trab1
('33333333d', 'cb6YOHJmSVwfi10ngNTtmQ==', 'marta serra', 'marta@agencia.es', '911223344', 'c/ alcalá 45, madrid', 'es91 2100 0418 4502 0005 1332');
insert into trabajador (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: isa
('53973968t', 'TXpTjYwDAR6TM69+Dww7Xg==', 'isabel gude', 'isa@gmail.com', '674579556', 'av. américa 7, vigo', 'es91 2100 0418 4502 0005 1332');
insert into trabajador (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: trab2
('44444444e', 'RrSpRCygzfdNj1gkeYhjDw==', 'carlos peña', 'carlos@agencia.es', '911556677', 'c/ goya 18, madrid', 'es91 2100 0418 4502 0005 1332');

insert into jefe (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: isa
('53973968j', 'TXpTjYwDAR6TM69+Dww7Xg==', 'isabel gude', 'isa@gmail.com', '674579556', 'av. américa 7, vigo', 'es91 2100 0418 4502 0005 1332');
insert into jefe (dni, clave, nombre, correo, telefono, direccion, iban) values -- CONTRASEÑA PARA INTRODUCIR: boss1
('55555555f', 'M9MdUf8BF4LYwkPkLeNKUw==', 'sofía ortega', 'sofia@agencia.es', '911889900', 'pº castellana 100, madrid', 'es91 2100 0418 4502 0005 1332');

insert into reservar (fecha_consulta, cliente, paquete) values (now(), '00000000a', 1);
insert into reservar (fecha_consulta, cliente, paquete) values (now(), '11111111b', 2);

insert into contrato_trabajador (dni_trabajador, dni_jefe, importe, fecha_ini, fecha_fin) values ('33333333d', '55555555f', 1800.00, '2025-01-01 23:59:59', '2025-12-31 23:59:59');
insert into contrato_trabajador (dni_trabajador, dni_jefe, importe, fecha_ini, fecha_fin) values ('44444444e', '55555555f', 1700.00, '2025-02-01 23:59:59', '2025-12-31 23:59:59');

insert into contrato_empresa (cif, dni_jefe, importe, fecha_ini, fecha_fin) values ('a1234567b', '55555555f', 25000.00, '2025-03-15 23:59:59', '2026-03-14 23:59:59');
insert into contrato_empresa (cif, dni_jefe, importe, fecha_ini, fecha_fin) values ('b7654321c', '55555555f', 12000.00, '2025-04-01 23:59:59', '2026-03-31 23:59:59');
