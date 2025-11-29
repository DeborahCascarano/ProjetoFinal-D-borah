-- V1__create_tables_categoria_produto.sql

-- Cria a tabela de Categoria
CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE
);

-- Cria a tabela de Produto
CREATE TABLE produto (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    descricao TEXT,
    preco NUMERIC(10, 2) NOT NULL,
    categoria_id BIGINT,
    CONSTRAINT fk_categoria FOREIGN KEY(categoria_id) REFERENCES categoria(id)
);

-- (Opcional) Inserir algumas categorias e produtos iniciais para teste
INSERT INTO categoria (nome) VALUES ('Lembrancinhas'), ('Decoração'), ('Acessórios');

INSERT INTO produto (nome, descricao, preco, categoria_id) VALUES
('Chaveiro de Coração', 'Chaveiro de crochê em formato de coração', 15.00, (SELECT id FROM categoria WHERE nome = 'Acessórios')),
('Centro de Mesa', 'Centro de mesa floral para festas', 45.50, (SELECT id FROM categoria WHERE nome = 'Decoração'));
