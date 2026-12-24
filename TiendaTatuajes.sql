CREATE DATABASE IF NOT EXISTS tienda_tatuajes;
--
USE tienda_tatuajes;
--
CREATE TABLE IF NOT EXISTS clientes (
    idCliente int auto_increment primary key,
    nombre varchar(50) not null,
    apellidos varchar(100) not null,
    telefono varchar(15),
    email varchar(50),
    fechaNacimiento date
);
--
CREATE TABLE IF NOT EXISTS empleados (
    idEmpleado int auto_increment primary key,
    nombre varchar(50) not null,
    apellidos varchar(100) not null,
    telefono varchar(15),
    email varchar(50),
    especialidad varchar(50) not null,
    fechaContratacion date
);
--
CREATE TABLE IF NOT EXISTS servicios (
    idServicio int auto_increment primary key,
    idCliente int not null,
    idEmpleado int not null,
    tipoServicio varchar(50) not null,
    estiloTatuaje varchar(50),
    precio float not null,
    fechaCita date not null,
    foreign key (idCliente) references clientes(idCliente),
	foreign key (idEmpleado) references empleados(idEmpleado)
);
--
delimiter ||
create function existeCliente(f_name varchar(100))
returns bit
begin
declare i int;
	set i=0;
	while (i<(select max(idCliente) from clientes)) do
	if ((select concat(apellidos,', ',nombre) from clientes 
		 where idCliente=(i+1)) like f_name) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeTelefonoEmpleado(f_telefono varchar(15))
returns bit
begin
	declare i int;
	set i=0;
	while (i<(select max(idEmpleado) from empleados)) do
	if ((select telefono from empleados 
		 where idEmpleado=(i+1)) like f_telefono) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeServicio(f_fechaCita date)
returns bit
begin
declare i int;
	set i=0;
	while (i<(select max(idServicio) from servicios)) do
	if ((select fechaCita from servicios
		where idServicio = (i+1)) = f_fechaCita)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; ||
delimiter ;

