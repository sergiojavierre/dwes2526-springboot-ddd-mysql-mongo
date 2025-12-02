create database misjueguecitos;

use misjueguecitos;

create table generos (
	nombre varchar(20) primary key
);

create table videojuegos (
	nombre varchar(20),
	año year,
	productora varchar(20),
	genero varchar(20),
	primary key (nombre, año),
	foreign key (genero) references generos(nombre)
);