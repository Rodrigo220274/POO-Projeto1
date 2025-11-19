/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 * Author:  Rodrigo de Sousa Lisboa Santos
 * Created: 12/11/2025
 */

drop database if exists papelaria;
create database if not exists papelaria;
use papelaria1;

create table modelo(
codigo int auto_increment primary key,
descricao varchar(50)
);

create table caneta(
codigo int auto_increment primary key,
codigo_modelo int,
cor varchar(50),
ponta decimal(2,1),
carga int,
tampada boolean,
foreign key (codigo_modelo) references modelo(codigo)
);