# Catálogo de Filmes e Séries 🎬

Aplicação desktop em **Java (Swing)** com banco de dados **MySQL** para cadastrar, listar e buscar filmes e séries. O projeto foi desenvolvido para praticar **Programação Orientada a Objetos** (herança, polimorfismo, abstração e encapsulamento) integrada a um banco de dados relacional.


## Funcionalidades

- Cadastro de **filmes** (duração e diretor) e **séries** (temporadas, episódios e status)
- Listagem de todas as mídias em uma tabela
- Busca por **título** ou **gênero**
- Exclusão de mídias
- Campos do formulário que mudam conforme o tipo escolhido (Filme ou Série)
- Validação dos dados (campos obrigatórios, números válidos e nota entre 0 e 10)
- Persistência em MySQL com transação (se uma inserção falhar, nada é salvo)


## Diagrama de classes

![Diagrama de classes](docs/diagrama-classes.png)

## Script SQL

A herança foi representada com **tabelas separadas**: `midia` guarda os dados comuns, e `filme` e `serie` guardam os atributos exclusivos. Nas tabelas filhas, `id_midia` é chave primária e estrangeira ao mesmo tempo.

O script também está em [`sql/script.sql`](sql/script.sql).

```sql
CREATE DATABASE IF NOT EXISTS catalogo_midia;
USE catalogo_midia;

CREATE TABLE midia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    genero VARCHAR(50) NOT NULL,
    ano_lancamento INT NOT NULL,
    nota DECIMAL(3,1) CHECK (nota BETWEEN 0 AND 10),
    sinopse TEXT
);

CREATE TABLE filme (
    id_midia INT PRIMARY KEY,
    duracao_minutos INT NOT NULL,
    diretor VARCHAR(100),
    FOREIGN KEY (id_midia) REFERENCES midia(id) ON DELETE CASCADE
);

CREATE TABLE serie (
    id_midia INT PRIMARY KEY,
    temporadas INT NOT NULL,
    episodios INT NOT NULL,
    status ENUM('Em andamento', 'Finalizada', 'Cancelada') NOT NULL,
    FOREIGN KEY (id_midia) REFERENCES midia(id) ON DELETE CASCADE
);
```

## Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Herança** | `Filme` e `Serie` estendem `Midia` |
| **Abstração** | `Midia` é abstrata e declara o método `getTipo()` |
| **Polimorfismo** | `getTipo()` retorna "Filme" ou "Série" conforme a subclasse; a tabela e o DAO tratam `Midia` de forma genérica |
| **Encapsulamento** | Atributos privados com getters e setters; uso de tipos *wrapper* (`Integer`, `Double`) |
| **Enumeração** | `StatusSerie` com descrição amigável, convertida de e para o banco |
| **Composição** | `Catalogo` contém a lista de `Midia` |
| **Separação em camadas** | `model` (domínio), `dao` (persistência), `util` (conexão) e `view` (interface) |

## Autora:

**ANA CLARA ROMERO**

**RA: 03261047**

- GitHub: [AnaRomero08](https://github.com/SEU-USUARIO)

