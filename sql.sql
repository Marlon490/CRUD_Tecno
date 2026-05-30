-- Crear base de datos
CREATE DATABASE tienda;
use tienda;

-- TABLA PRODUCTOS
create table productos(
	ID_Producto int auto_increment primary key,
    Nombre_Producto varchar(100) not null,
    Descripcion_Producto TEXT,
    Cantidad int not null default 0
);

-- TABLA ROLES
create table roles(
	ID_Rol int auto_increment primary key,
    Nombre_Rol varchar(50) not null UNIQUE
);

-- Insertar roles basicos
INSERT INTO roles (Nombre_Rol) values
('ADMIN'),
('USUARIO');

-- tabla usuarios
create table usuarios(
	ID_Usuario int auto_increment primary key,
	Nombre varchar(100) not null unique,
    Contrasena varchar(255) not null,
    ID_Rol int not null,
    FOREIGN KEY (ID_Rol) references roles(ID_Rol)
);

insert into usuarios (Nombre, Contrasena, ID_Rol)
values ('admin', '1234', 1);
