CREATE TABLE cliente (
    id          UUID PRIMARY KEY,
    nome        VARCHAR(150) NOT NULL,
    cpf_cnpj    VARCHAR(20) NOT NULL,
    endereco    VARCHAR(250),
    email       VARCHAR(150),
    telefone    VARCHAR(20),
    criado_em   TIMESTAMPTZ NOT NULL
);
