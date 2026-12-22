-- CREACION DE LAS TABLAS PARA EL PROYECTO DE BASES DE DATOS 2

create table auditoria 
(
    id serial primary key,
    fecha timestamp default current_timestamp,
    usuario text,
    accion text,
    tabla_afectada text,
    datos_anteriores jsonb,
    datos_nuevos jsonb
);

create sequence seq_paquete_id_paquete;

create table Paquete
(
    ID integer default nextval('seq_paquete_id_paquete') not null primary key,
    Nombre varchar(25) not null,
    Origen varchar(25) not null,
    Destino varchar(25) not null,
    Num_Personas integer not null,
    Precio decimal(7,2) not null,
    Precio_Min decimal(7,2) not null,
    Precio_Max decimal(7,2) not null
);

create or replace function controla_secuencias_oferta() returns trigger as $csl$
declare
	Oferta integer;
begin
  case TG_OP
    when 'INSERT' then
      execute 'create sequence seq_ofertas_paquete'||cast(NEW.ID as text);
      return new;
    when 'UPDATE' then
      IF OLD.ID <> NEW.ID THEN
	     Oferta:=nextval('seq_ofertas_paquete'||cast(OLD.ID as text));
	     execute 'drop sequence seq_ofertas_paquete'||cast(OLD.ID as text);
	     execute 'create sequence seq_ofertas_paquete'||cast(NEW.ID as text)|| ' start '||cast(ejemplar as text);
      END IF;
      return new;
    when 'DELETE' then 
      execute 'drop sequence seq_ofertas_paquete'||cast(OLD.ID as text);
      return old;
    else null;
  end case;
end;
$csl$ Language plpgsql;


create trigger afterPaquete after insert or update or delete on Paquete
for each row execute procedure controla_secuencias_oferta();

create table Oferta
(
    ID integer not null,
    Paquete integer default currval('seq_paquete_id_paquete') not null,
    Precio decimal(7,2) not null,
    Fecha_Inicio timestamp not null,
    Fecha_Fin timestamp not null,
    Cantidad integer not null,

    primary key (ID,Paquete),
    foreign key(Paquete) references Paquete(ID)
    on delete cascade on update cascade
);

create or replace function introduce_num_oferta() returns trigger as $csl$
begin
  new.ID:=nextval('seq_ofertas_paquete'||cast(new.Paquete as text));
  return new;
end;
$csl$ Language plpgsql;


create trigger beforeInsertOfertas before insert on Oferta
for each row execute procedure introduce_num_oferta();

create table Empresa
(
    CIF char(9) not null primary key,
    Nombre varchar(25) not null,
    Ubicacion varchar(35) not null,
    Telefono varchar(15) not null,
    Correo varchar(25) not null,
    IBAN varchar(35) not null,
    Aerolinea boolean default false not null,
    tipoAerolinea varchar(25),
    Actividad boolean default false not null,
    tipoActividad varchar(25),
    Hotel boolean default false not null,
    Estrellas integer,
    Operador_Transporte boolean default false not null,
    Medio_Transporte varchar(25),
    Restaurante boolean default false not null,
    Tipo_Comida varchar(25)
);

create table Conformar
(
    Empresa char(9) not null,
    Paquete integer default currval('seq_paquete_id_paquete') not null,
    
    primary key (Empresa,Paquete),
    foreign key(Empresa) references Empresa(CIF)
    on delete cascade on update cascade,
    foreign key(Paquete) references Paquete(ID)
    on delete no action on update cascade
);

create table Cliente
(
    DNI char(9) not null primary key,
    Clave varchar(15) not null,
    Nombre varchar(35) not null,
    Correo varchar(35) not null,
    Telefono char(9) not null,
    Direccion varchar(50),
    IBAN varchar(34) not null
);


create table Trabajador
(
    DNI char(9) not null primary key,
    Clave varchar(15) not null,
    Nombre varchar(35) not null,
    Correo varchar(35) not null,
    Telefono char(9) not null,
    Direccion varchar(50),
    IBAN varchar(34) not null
); 

create table Jefe
(
    DNI char(9) not null primary key,
    Clave varchar(15) not null,
    Nombre varchar(35) not null,
    Correo varchar(35) not null,
    Telefono char(9) not null,
    Direccion varchar(50),
    IBAN varchar(34) not null
);

create table Reservar
(
    Fecha_Consulta timestamp not null,
    Cliente char(9) not null,
    Paquete integer default currval('seq_paquete_id_paquete') not null,

    primary key (Fecha_Consulta,Cliente,Paquete),
    foreign key(Cliente) references Cliente(DNI)
    on delete no action on update cascade,
    foreign key(Paquete) references Paquete(ID)
    on delete no action on update cascade
);


create sequence seq_contratoTrabajador_id_contratoTrabajador;


create table Contrato_Trabajador (
    DNI_trabajador char(9) not null,
    DNI_jefe char(9) not null,
    ID integer default nextval('seq_contratoTrabajador_id_contratoTrabajador') not null,
    Importe decimal(7,2) not null,
    Fecha_Ini timestamp not null,
    Fecha_Fin timestamp not null,
    primary key (DNI_trabajador, DNI_jefe, ID),
    foreign key(DNI_trabajador) references Trabajador(DNI)
        on delete set null on update cascade,
    foreign key(DNI_jefe) references Jefe(DNI)
        on delete set null on update cascade
);


create or replace function auditar_generico() returns trigger as $$
begin
    if tg_op = 'INSERT' then
        insert into auditoria (usuario, accion, tabla_afectada, datos_anteriores, datos_nuevos)
        values (current_user, tg_op, tg_table_name, null, row_to_json(new));
        
    elsif tg_op = 'UPDATE' then
        insert into auditoria (usuario, accion, tabla_afectada, datos_anteriores, datos_nuevos)
        values (current_user, tg_op, tg_table_name, row_to_json(old), row_to_json(new));
        
    elsif tg_op = 'DELETE' then
        insert into auditoria (usuario, accion, tabla_afectada, datos_anteriores, datos_nuevos)
        values (current_user, tg_op, tg_table_name, row_to_json(old), null);
    end if;

    return null;
end;
$$ language plpgsql;


create trigger trigger_auditoria_contrato_trabajador
after insert or update or delete on Contrato_Trabajador
for each row
execute procedure auditar_generico();



create sequence seq_contratoEmpresa_id_contratoEmpresa;


create table Contrato_Empresa (
    CIF char(9),
    DNI_jefe char(9),
    ID integer default nextval('seq_contratoEmpresa_id_contratoEmpresa') not null,
    Importe decimal(7,2) not null,
    Fecha_Ini timestamp not null,
    Fecha_Fin timestamp not null,
    primary key(CIF, ID),
    foreign key(CIF) references Empresa(CIF)
        on delete set null on update cascade,
    foreign key(DNI_jefe) references Jefe(DNI)
        on delete set null on update cascade
);

create trigger trigger_auditoria_contrato_empresa
after insert or update or delete on Contrato_Empresa
for each row
execute procedure auditar_generico();

