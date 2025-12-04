create database misjueguecitos;

use misjueguecitos;

create table videojuegos (
	nombre varchar(20),
	año year,
	productora varchar(20),
	genero varchar(20),
	primary key (nombre, año)
);