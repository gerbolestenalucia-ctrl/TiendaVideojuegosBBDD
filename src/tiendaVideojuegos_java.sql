create database if not exists tiendaVideojuegos;
--
use tiendaVideojuegos;
--
create table if not exists videojuegos (
idvideojuego int auto_increment primary key,
titulo varchar(100) not null,
genero varchar(50) not null,
plataforma varchar(50) not null,
precio float not null,
fechalanzamiento date,
disponibilidad varchar(30) not null);
--
create table if not exists clientes (
idcliente int auto_increment primary key,
nombre varchar(50) not null,
apellidos varchar(100) not null,
telefono varchar(9),
email varchar(100) not null);
--
create table if not exists ventas (
idventa int auto_increment primary key,
idcliente int not null,
idvideojuego int not null,
fechaventa date not null,
cantidad int not null,
total float not null,
metodopago varchar(30) not null);
--
alter table ventas
add foreign key (idcliente) references clientes(idcliente),
add foreign key (idvideojuego) references videojuegos(idvideojuego);
--
create function existeVideojuego(f_titulo varchar(100))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idvideojuego) from videojuegos)) do
	if ((select titulo from videojuegos 
		 where idvideojuego=(i+1)) like f_titulo) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;
--
create function existeCliente (f_email varchar(100))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idcliente) from clientes)) do
	if ((select email from clientes 
	     where idcliente = (i+1)) like f_email) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;
--
create function existeVenta (f_idventa int)
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idventa) from ventas)) do
	if ((select idventa from ventas
		where idventa = (i+1)) = f_idventa)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;