-- ============================================
--  SISTEMA VETERINÁRIA - Script do Banco MySQL
-- ============================================

CREATE DATABASE IF NOT EXISTS veterinaria
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE veterinaria;

CREATE TABLE IF NOT EXISTS animais (
    id            INT          NOT NULL AUTO_INCREMENT,
    nome          VARCHAR(100) NOT NULL,
    raca          VARCHAR(100) NOT NULL,
    cor           VARCHAR(80)  NOT NULL,
    tamanho       VARCHAR(50)  NOT NULL,   -- ex: pequeno, médio, grande
    peso          DECIMAL(6,2) NOT NULL,   -- em kg
    porte         VARCHAR(50)  NOT NULL,   -- ex: toy, miniatura, padrão, gigante
    tem_enfermidade  TINYINT(1) NOT NULL DEFAULT 0,   -- 0 = não, 1 = sim
    enfermidade   VARCHAR(255)            DEFAULT NULL,
    remedio       VARCHAR(255)            DEFAULT NULL,
    data_cadastro TIMESTAMP    NOT NULL   DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

-- Dados de exemplo para testes
INSERT INTO animais (nome, raca, cor, tamanho, peso, porte, tem_enfermidade, enfermidade, remedio)
VALUES
    ('Rex',     'Labrador',        'Amarelo',        'Grande',  32.50, 'Padrão',    0,  NULL,           NULL),
    ('Mimi',    'Persa',           'Branco',         'Pequeno',  4.20, 'Miniatura', 1, 'Conjuntivite', 'Colírio Tobramicina 3x ao dia'),
    ('Bolinha', 'Bulldog Francês', 'Tigrado',        'Pequeno',  9.80, 'Padrão',    0,  NULL,           NULL),
    ('Nina',    'Poodle',          'Bege',           'Pequeno',  5.10, 'Toy',       1, 'Otite',        'Otomax 7 dias');

SELECT 'Banco de dados criado com sucesso!' AS status;
SELECT CONCAT('Total de animais cadastrados: ', COUNT(*)) AS info FROM animais;
