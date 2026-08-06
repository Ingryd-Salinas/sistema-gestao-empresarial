create database gestao_empresarial;
use gestao_empresarial;

create table funcionario(
id int auto_increment primary key,
nome varchar(100) not null,
cargo varchar(50),
salario_base decimal(10, 2)
);

select * from funcionario;

create table cliente (
	id int auto_increment primary key,
    nome varchar(100) not null,
    cnpj varchar(20) not null,
    endereco varchar(100) not null,
    volume_vendas float,
    ramo varchar(30) not null
);

select * from cliente;

create table documento (
	id int auto_increment primary key,
    tipo varchar(50) not null,
    numero varchar(50) not null,
    funcionario_id int not null,
    cliente_id int not null,
    foreign key (funcionario_id) references funcionario(id) on delete cascade,
    foreign key (cliente_id) references cliente(id) on delete cascade
);

select * from documento;

-- instâncias

INSERT INTO cliente (nome, cnpj, endereco, volume_vendas, ramo) VALUES 
('Monster High', '54.558.002/0001-20', '54.558.002/0001-20', 5600000000.00, 'Entretenimento'),
('Barbie', '54.558.002/0001-20', '54.558.002/0001-20', 6000000000.00, 'Entretenimento'),
('Ambev S.A.', '07.526.557/0001-00', 'Rua Dr. Renato Paes de Barros, 1017, Itaim Bibi, 04530-001 - São Paulo - SP, Brasil', 583000000000.00, 'Alimentício'),
('Coca-Cola Indústrias Ltda.', '45.997.418/0001-53', 'Praia de Botafogo, 374 - Rio de Janeiro - RJ', 84000000000.00, 'Alimentício'),
('Nestlé Brasil Ltda.', '60.409.075/0001-52', 'Avenida Chucri Zaidan, 246 - São Paulo - SP', 52000000000.00, 'Alimentício'),
('JBS S.A.', '02.916.265/0001-60', 'Avenida Marginal Direita do Tietê, 500 - São Paulo - SP', 340000000000.00, 'Alimentício'),
('Hasbro do Brasil Ltda.', '08.743.754/0001-11', 'Avenida das Nações Unidas, 12901 - São Paulo - SP', 4100000000.00, 'Entretenimento'),
('Estrela S.A. Brinquedos', '61.082.004/0001-90', 'Distrito Industrial, s/n - Itapira - SP', 15000000.00, 'Bonecas'),
('LEGO do Brasil Ltda.', '18.234.567/0001-88', 'Alameda Rio Negro, 500 - Barueri - SP', 2800000000.00, 'Entretenimento'),
('Netflix Entretenimento Brasil Ltda.', '13.590.585/0001-99', 'Alameda Xingu, 350 - Barueri - SP', 11000000000.00, 'Entretenimento'),
('Google Brasil Internet Ltda.', '06.947.283/0001-60', 'Avenida Brigadeiro Faria Lima, 3477 - São Paulo - SP', 150000000000.00, 'Tecnologia'),
('Microsoft Informática Ltda.', '60.316.817/0001-03', 'Avenida Presidente Juscelino Kubitschek, 1909 - São Paulo - SP', 98000000000.00, 'Tecnologia'),
('Totvs S.A.', '53.113.791/0001-22', 'Avenida Braz Leme, 1000 - São Paulo - SP', 4600000000.00, 'Tecnologia');