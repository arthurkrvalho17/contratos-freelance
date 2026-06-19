CREATE TABLE emissor (
    id          UUID PRIMARY KEY,
    nome        VARCHAR(150) NOT NULL,
    cpf_cnpj    VARCHAR(20),
    endereco    VARCHAR(250),
    email       VARCHAR(150) NOT NULL,
    telefone    VARCHAR(20),
    criado_em   TIMESTAMPTZ NOT NULL
);
