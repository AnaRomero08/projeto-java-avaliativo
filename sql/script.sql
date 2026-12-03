CREATE DATABASE IF NOT EXISTS catalogo_midia;
USE catalogo_midia;

-- Tabela "pai": dados comuns a toda mídia
CREATE TABLE midia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(50) NOT NULL,
    ano_lancamento INT NOT NULL,
    nota DECIMAL(3,1) CHECK (nota BETWEEN 0 AND 10),
    sinopse TEXT
);

-- Tabela "filha": atributos exclusivos de filme
CREATE TABLE filme (
    id_midia INT PRIMARY KEY,
    duracao_minutos INT NOT NULL,
    diretor VARCHAR(100),
    FOREIGN KEY (id_midia) REFERENCES midia(id) ON DELETE CASCADE
);

-- Tabela "filha": atributos exclusivos de série
CREATE TABLE serie (
    id_midia INT PRIMARY KEY,
    temporadas INT NOT NULL,
    episodios INT NOT NULL,
    status ENUM('Em andamento', 'Finalizada', 'Cancelada') NOT NULL,
    FOREIGN KEY (id_midia) REFERENCES midia(id) ON DELETE CASCADE
);

select * from serie;
select * from filme;
select * from midia;
