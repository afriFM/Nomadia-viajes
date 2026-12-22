-- SCRIPT DE DATOS DE PRUEBA PARA EL PROYECTO DE BASES DE DATOS 2

-- DATOS DE PRUEBA PARA CREAR EMPRESAS

insert into Empresa(CIF,Nombre,Ubicacion,Telefono,Correo,Hotel,Estrellas) values('123456789','SOGAMA','CALLE DESENGAÑO 21','987654321','sogama@gmail.com',true,5);

-- DATOS DE PRUEBA PARA CREAR PAQUETES Y QUE SE GENEREN CLAVES AUTOMÁTICAS

insert into Paquete(Nombre,Origen,Destino,Num_Personas,Precio,Precio_Min,Precio_Max) values('PAQUETON','MADRID','BARCELONA',30,99.80,89.99,100);
insert into Paquete(Nombre,Origen,Destino,Num_Personas,Precio,Precio_Min,Precio_Max) values('PAQUETILLO','CACERES','HUELVA',10,33.33,30.05,40.65);

select *
from paquete p 

-- DATOS DE PRUEBA PARA CREAR OFERTAS Y QUE SE GENEREN CLAVES AUTOMATICAS, INDEPENDIENTES ENTRE PAQUETES

insert into Oferta(Paquete,Precio,Fecha_Inicio,Fecha_Fin,Cantidad) values(1,91.99,'2025-04-23','2025-06-27',20);
insert into Oferta(Paquete,Precio,Fecha_Inicio,Fecha_Fin,Cantidad) values(1,93.99,'2025-05-23','2025-08-27',30);

insert into Oferta(Paquete,Precio,Fecha_Inicio,Fecha_Fin,Cantidad) values(2,73.99,'2025-03-23','2025-05-27',40);

select *
from oferta o

-- DATOS DE PRUEBA PARA CREAR CONTRATOS Y QUE SE GENEREN CLAVES AUTOMATICAS

insert into Contrato(Importe,Fecha_Fin) values(90.65,'2026-01-01');
insert into Contrato(Importe,Fecha_Fin) values(89.99,'2025-05-01');

select *
from contrato c 