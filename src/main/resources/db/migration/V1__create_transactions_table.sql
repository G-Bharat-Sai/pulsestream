CREATE TABLE transactions (
    id              UUID PRIMARY KEY,
    account_id      VARCHAR(64)     NOT NULL,
    merchant        VARCHAR(128)    NOT NULL,
    category        VARCHAR(64)     NOT NULL,
    amount          NUMERIC(19,4)   NOT NULL,
    currency        VARCHAR(3)      NOT NULL,
    region          VARCHAR(64)     NOT NULL,
    status          VARCHAR(16)     NOT NULL,
    created_at      TIMESTAMPTZ     NOT NULL DEFAULT now()
);

CREATE INDEX idx_transactions_account_id ON transactions (account_id);
CREATE INDEX idx_transactions_created_at ON transactions (created_at);
CREATE INDEX idx_transactions_region_created_at ON transactions (region, created_at);