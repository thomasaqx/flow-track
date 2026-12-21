CREATE TABLE transaction(
    id UUID PRIMARY KEY,
    account_id UUID NOT NULL REFERENCES account(id),
    amount NUMERIC(19, 2) NOT NULL CHECK (amount > 0),
    type VARCHAR(6) NOT NULL CHECK (type IN ('DEBIT', 'CREDIT')),
    occurred_at DATE NOT NULL,
    description VARCHAR(255)
);