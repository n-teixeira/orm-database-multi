CREATE TABLE IF NOT EXISTS apartamento (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(10) NOT NULL,
    bloco VARCHAR(5) NOT NULL,
    andar INT,
    metragem DOUBLE
);

CREATE TABLE IF NOT EXISTS morador (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE,
    telefone VARCHAR(20),
    apartamento_id BIGINT,
    FOREIGN KEY (apartamento_id) REFERENCES apartamento(id)
);

