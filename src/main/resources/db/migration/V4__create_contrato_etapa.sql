CREATE TABLE contrato_etapa (
    id          UUID PRIMARY KEY,
    contrato_id UUID NOT NULL REFERENCES contrato(id) ON DELETE CASCADE,
    ordem       INTEGER NOT NULL,
    descricao   VARCHAR(250) NOT NULL,
    valor       NUMERIC(12,2) NOT NULL,
    prazo_dias  INTEGER,
    CONSTRAINT uq_etapa_contrato_ordem UNIQUE (contrato_id, ordem)
);

CREATE INDEX idx_etapa_contrato ON contrato_etapa(contrato_id);
