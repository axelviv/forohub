create table topicos (

id bigint not null auto_increment,
titulo varchar(100) not null unique,
mensaje varchar(100) not null,
fechaCreacion datetime not null,
status tinyint not null default 1,
autor varchar(100) not null,
curso varchar(100) not null,


primary key(id)

);