CREATE TABLE contrato (
    id                  UUID PRIMARY KEY,
    numero              VARCHAR(30) NOT NULL UNIQUE,
    emissor_id          UUID NOT NULL REFERENCES emissor(id),
    cliente_id          UUID NOT NULL REFERENCES cliente(id),
    status              VARCHAR(30) NOT NULL DEFAULT 'RASCUNHO',
    objeto              TEXT NOT NULL,
    valor_total         NUMERIC(12,2) NOT NULL,
    forma_pagamento     VARCHAR(100),
    prazo_entrega       DATE,
    multa_atraso_pct    NUMERIC(5,2),
    data_assinatura     DATE,
    pago_em             TIMESTAMPTZ,
    pdf_url             VARCHAR(300),
    criado_em           TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_contrato_status   ON contrato(status);
CREATE INDEX idx_contrato_cliente  ON contrato(cliente_id);
CREATE INDEX idx_contrato_emissor  ON contrato(emissor_id);
