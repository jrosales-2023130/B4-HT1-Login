drop database if exists auditoria_usuario_producto_in4am;
create database auditoria_usuario_producto_in4am;
use auditoria_usuario_producto_in4am;

create table Users(
    name varchar(50) not null check( length (name)<= 50),
    lastname varchar(50) not null check (length(lastname)<=50),
    email varchar(25) not null check (length (email)<=25),
    user varchar (25) not null check (length (user) <= 25),
    password varchar (255) not null check ( length(password)<= 255),
    id_user varchar(36) not null,
    constraint pk_users primary key (id_user)
);

#uso de constraint para validar estructura e informacion
Delimiter $$
create procedure sp_create_users(in name_p varchar(50),
                                in lastname_p varchar(50),
                                in email_p varchar(25),
                                in user_p varchar (25),
                                in password_p varchar (255))
                                
	begin 
    insert into Users(name, lastname, email, user, password, id_user)
		values(name_p, lastname_p, email_p, user_p, password_p, uuid());
    end$$

Delimiter ;


select * from Users;

#Procedimiento faltante: usado por AuthenticationRepository (login) y UserRepository (validar existencia)
Delimiter $$
create procedure sp_find_user_by_email(in email_p varchar(25))
begin
    select id_user, name, lastname, email, user, password
    from Users
    where email = email_p
    limit 1;
end$$

Delimiter ;

 


