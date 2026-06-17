-- =====================================================================
-- Dump do banco de dados: agenda_telefonica
-- SGBD: MySQL 8.x
-- Para importar:  mysql -u root -p < agenda_telefonica.sql
-- =====================================================================

DROP DATABASE IF EXISTS agenda_telefonica;
CREATE DATABASE agenda_telefonica
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE agenda_telefonica;

-- ---------------------------------------------------------------------
-- Estrutura da tabela `contato`
-- ---------------------------------------------------------------------
DROP TABLE IF EXISTS contato;

CREATE TABLE contato (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(150) NOT NULL,
    telefone  VARCHAR(30)  NOT NULL,
    email     VARCHAR(150)
);

-- ---------------------------------------------------------------------
-- Dados iniciais (banco populado)
-- ---------------------------------------------------------------------
INSERT INTO contato (nome, telefone, email) VALUES
('Ana Souza',        '(62) 99999-1001', 'ana.souza@email.com'),
('Bruno Carvalho',   '(11) 98888-2002', 'bruno.carvalho@email.com'),
('Carla Mendes',     '(21) 97777-3003', 'carla.mendes@email.com'),
('Diego Oliveira',   '(31) 96666-4004', 'diego.oliveira@email.com'),
('Eduarda Lima',     '(62) 95555-5005', 'eduarda.lima@email.com'),
('Felipe Santos',    '(85) 94444-6006', 'felipe.santos@email.com');

-- Conferindo os dados inseridos
SELECT * FROM contato;
