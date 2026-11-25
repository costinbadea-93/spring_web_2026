CREATE TABLE IF NOT EXISTS BANK_USER
(
    id                 INT AUTO_INCREMENT PRIMARY KEY,
    full_name          VARCHAR(255),
    email              VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS BANK_ACCOUNT
(
    id                 INT AUTO_INCREMENT PRIMARY KEY,
    account_number     VARCHAR(100),
    account_owner_name VARCHAR(100),
    account_balance    DOUBLE PRECISION,
    user_id            INT,
    CONSTRAINT fk_bank_account_user FOREIGN KEY (user_id) REFERENCES BANK_USER (id)
);
