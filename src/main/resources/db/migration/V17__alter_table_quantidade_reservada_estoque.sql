ALTER TABLE estoque_deposito ADD COLUMN quantidade_reservada INTEGER NOT NULL DEFAULT 0;

ALTER TABLE estoque_deposito
ADD CONSTRAINT chk_estoque_reservada_valida
CHECK ( quantidade_reservada >= 0 AND quantidade_reservada <= quantidade);