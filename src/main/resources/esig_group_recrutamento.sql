create database if not exists esig_group_recrutamento;

use esig_group_recrutamento;

select * from pessoa limit 10 offset 920;


create table if not exists cargo(
	id int not null auto_increment,
    nome varchar(255) not null,
    primary key (id));

create table pessoa(
	id int not null auto_increment,
	nome varchar(255) not null,
	cidade varchar(255) not null,
	email varchar(255) not null,
	cep char(9) not null,
	endereco varchar(255) not null,
	pais varchar(255) not null,
	usuario varchar(255) not null,
	telefone varchar(255) not null,
	data_nascimento date not null,
	cargo_id int not null,
	primary key (id),
	foreign key (cargo_id) references cargo (id));
	
create table vencimentos(    
	id int not null auto_increment,
    descricao varchar(255) not null,
    valor int not null,
    tipo enum("DEBITO", "CREDITO"),
    primary key (id));	
	
create table cargo_vencimentos(
	id int not null auto_increment,
	cargo_id int not null,
	vencimento_id int not null,
    primary key (id),
    foreign key (cargo_id) references cargo (id),
    foreign key (vencimento_id) references vencimentos (id));
	
create table pessoa_salario_consolidado(
	id int not null auto_increment,
    pessoa_id int not null,
    nome_pessoa varchar(255) not null,
    nome_cargo varchar(255) not null,
    salario int not null,
    primary key (id),
    foreign key (pessoa_id) references pessoa(id));
    
drop table cargo;

drop table pessoa;

drop table vencimentos;

drop table cargo_vencimentos;

drop table pessoa_salario_consolidado;

