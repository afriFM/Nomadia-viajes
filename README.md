NOMADÍA

Sistema de información de escritorio para la gestión de la agencia de turismo Nomadía, desarrollado en Java (Swing) con PostgreSQL.

Este proyecto fue realizado para la asignatura Bases de Datos II del Grado en Ingeniería Informática en la Escuela Técnica Superior de Ingeniería (ETSE) de la Universidad de Santiago de Compostela (USC).

------------------------Alcance del proyecto------------------------

El diseño global del sistema Nomadía contempla una agencia de turismo con tres tipos de usuario (Jefe, Trabajador y Cliente) y los siguientes módulos:
    - Gestión de empresas subcontratadas (aerolíneas, actividades, hoteles, operadores de transporte y restaurantes) y sus contratos.
    - Gestión de paquetes turísticos (agrupaciones de empresas con precios mínimo, máximo y final calculado).
    - Gestión de reservas de paquetes por parte de los clientes.
    - Gestión de ofertas temporales asociadas a los paquetes.
    - Gestión de personal (contratación, edición y despido).
    - Autenticación y control de acceso diferenciado por rol de usuario.

------------------------Modelo de Datos (Resumen Relacional)------------------------

La base de datos está diseñada en PostgreSQL con las siguientes tablas principales:
    - Usuario (jerarquía total y disjunta): Cliente, Trabajador y Jefe (PK: DNI).
    - Empresa (jerarquía total y solapada): Aerolínea, Actividad, Hotel, Operador de Transporte y Restaurante (PK: CIF).
    - Paquete (PK: ID) y Oferta (PK: ID, paquete).
    - Tablas de relación y contratos: Conformar (empresa, paquete), Reservar (fechaConsulta, cliente, paquete), Contrato_Trabajador y Contrato_Empresa.

------------------------Arquitectura y Tecnologías------------------------

El proyecto sigue una arquitectura en capas aplicando los patrones de diseño Fachada (Facade) y DAO (Data Access Object):
    - src/gui/: Capa de presentación (Java Swing + formularios .form de NetBeans).
    - src/aplicacion/: Capa de lógica de negocio y modelos de dominio (FachadaAplicacion, clases Gestion* y entidades).
    - src/baseDatos/: Capa de acceso a datos (FachadaBaseDatos, AbstractDAO y clases DAO* para consultas SQL).

------------------------Tecnologías utilizadas------------------------
Lenguaje: Java (Swing)
Base de datos: PostgreSQL (driver postgresql.jar incluido)
Entorno / Build: Apache NetBeans / Apache Ant

------------------------Configuración y ejecución------------------------

1. Requisitos previos
    Tener instalado JDK (Java) y Apache NetBeans.
    Tener un servidor PostgreSQL activo con la base de datos y las tablas del modelo relacional creadas.

2. Configurar la conexión a la base de datos
    Por seguridad, el archivo con las credenciales reales (baseDatos.properties) está excluido del repositorio mediante .gitignore.
    Crea un archivo llamado baseDatos.properties en la raíz del proyecto (o copia baseDatos.properties.example).
    Añade tus credenciales locales de PostgreSQL:
        gestor=postgresql
        servidor=localhost
        puerto=5432
        baseDatos=nombre_de_tu_bd
        usuario=tu_usuario
        clave=tu_contraseña
        (Ajusta los nombres de las claves si tu proyecto utiliza otros en FachadaBaseDatos.java).

3. Ejecutar el proyecto
    Abre NetBeans.
    Selecciona File → Open Project... y elige la carpeta del proyecto.
    Asegúrate de que el archivo postgresql.jar esté cargado en las librerías del proyecto.
    Ejecuta el proyecto (F6 o botón Run).

------------------------Autores------------------------

Equipo completo de Análisis y Diseño:
    - Isabel Gude Gómez
    - Antón Expósito Campo
    - África Franco Montero
    - Helena Franco López
    - Lucas López Caaveiro
    - Miguel García Gómez

Bases de Datos II    Grado en Ingeniería Informática (ETSE, USC)     Marzo-Mayo de 2025