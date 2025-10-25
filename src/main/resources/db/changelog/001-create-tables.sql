--liquibase formatted sql
--changeset dev:001
CREATE TABLE IF NOT EXISTS accounts (
  account_id BIGSERIAL PRIMARY KEY,
  document_number VARCHAR(32) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS operation_types (
  operation_type_id SMALLINT PRIMARY KEY,
  description VARCHAR(64) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS transactions (
  transaction_id BIGSERIAL PRIMARY KEY,
  account_id BIGINT NOT NULL REFERENCES accounts(account_id),
  operation_type_id SMALLINT NOT NULL REFERENCES operation_types(operation_type_id),
  amount NUMERIC(18,2) NOT NULL,
  event_date TIMESTAMP NOT NULL DEFAULT now()
);
