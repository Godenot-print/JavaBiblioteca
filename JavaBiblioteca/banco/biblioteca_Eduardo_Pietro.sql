CREATE DATABASE projetojavaconnectionbd;

USE projetojavaconnectionbd;

DROP TABLE IF EXISTS livro;

CREATE TABLE livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
	titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(14),
    genero VARCHAR(15),
    idioma VARCHAR(10),
    quantidade INT,
    preco VARCHAR(10)

);