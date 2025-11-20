CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE legal_cases (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    numero_processo VARCHAR(25) NOT NULL UNIQUE,
    tribunal VARCHAR(100),
    orgao_julgador VARCHAR(150),
    classe_processual VARCHAR(150),
    assunto VARCHAR(200),
    situacao VARCHAR(100),
    data_ajuizamento TIMESTAMP,
    movimentacoes INTEGER DEFAULT 0,
    ultima_movimentacao TIMESTAMP,
    ultima_movimentacao_descricao VARCHAR(255),
    prioridade VARCHAR(50) NOT NULL DEFAULT 'BAIXA',
    status VARCHAR(50),
    last_synced_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE INDEX ix_legal_cases_numero_processo ON legal_cases(numero_processo);
CREATE INDEX ix_legal_cases_last_synced_at ON legal_cases(last_synced_at);

CREATE TABLE legal_case_movements (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    legal_case_id UUID NOT NULL,
    movement_date TIMESTAMP NOT NULL,
    description TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT NOW(),
    CONSTRAINT fk_legal_case FOREIGN KEY (legal_case_id) REFERENCES legal_cases(id) ON DELETE CASCADE,
    CONSTRAINT uq_legal_case_movement UNIQUE (legal_case_id, movement_date, description)
);

CREATE INDEX ix_legal_case_movements_movement_date ON legal_case_movements(movement_date);

CREATE TABLE solicitacoes (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDENTE',
    prioridade VARCHAR(50) NOT NULL DEFAULT 'BAIXA',
    pescador JSONB,
    municipio VARCHAR(120),
    estado VARCHAR(2),
    analysis JSONB,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE documentos (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    solicitacao_id UUID NOT NULL,
    nome_arquivo VARCHAR(255) NOT NULL,
    mimetype VARCHAR(100) NOT NULL,
    s3_key VARCHAR(512) NOT NULL UNIQUE,
    uploaded_by VARCHAR(100) NOT NULL,
    uploaded_at TIMESTAMP DEFAULT NOW(),
    classificacao VARCHAR(50),
    status VARCHAR(50),
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    CONSTRAINT fk_documentos_solicitacao FOREIGN KEY (solicitacao_id) REFERENCES solicitacoes(id) ON DELETE CASCADE
);

CREATE INDEX ix_documentos_solicitacao_id ON documentos(solicitacao_id);

CREATE TABLE document_extractions (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    documento_id UUID NOT NULL UNIQUE,
    document_type VARCHAR(100) NOT NULL,
    extracted_payload JSONB NOT NULL,
    created_at TIMESTAMP DEFAULT NOW(),
    CONSTRAINT fk_extractions_documento FOREIGN KEY (documento_id) REFERENCES documentos(id) ON DELETE CASCADE
);

CREATE TABLE eligibility_results (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    solicitacao_id UUID NOT NULL UNIQUE,
    status VARCHAR(50) NOT NULL,
    score_texto VARCHAR(20) NOT NULL,
    pendencias JSONB,
    created_at TIMESTAMP DEFAULT NOW(),
    CONSTRAINT fk_eligibility_solicitacao FOREIGN KEY (solicitacao_id) REFERENCES solicitacoes(id) ON DELETE CASCADE
);

CREATE TABLE scheduler_locks (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    lock_name VARCHAR(128) NOT NULL UNIQUE,
    acquired_at TIMESTAMP NOT NULL DEFAULT NOW(),
    expires_at TIMESTAMP NOT NULL
);