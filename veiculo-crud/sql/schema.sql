-- ==========================================================
-- Script de criação do banco de dados e da tabela "veiculo"
-- Usado pela ETAPA 2 (Integração com o Banco de Dados)
-- ==========================================================

CREATE DATABASE IF NOT EXISTS cadastro_veiculos;
USE cadastro_veiculos;

CREATE TABLE IF NOT EXISTS veiculo (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    placa   VARCHAR(8)  NOT NULL UNIQUE,
    marca   VARCHAR(50) NOT NULL,
    modelo  VARCHAR(50) NOT NULL,
    ano     INT         NOT NULL,
    cor     VARCHAR(30),
    ativo   BOOLEAN     NOT NULL DEFAULT TRUE
);
