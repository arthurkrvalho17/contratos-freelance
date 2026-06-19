CREATE TABLE contrato_clausula (
    id          UUID PRIMARY KEY,
    contrato_id UUID NOT NULL REFERENCES contrato(id) ON DELETE CASCADE,
    ordem       INTEGER NOT NULL,
    titulo      VARCHAR(150) NOT NULL,
    texto       TEXT NOT NULL
);

CREATE INDEX idx_clausula_contrato ON contrato_clausula(contrato_id);
