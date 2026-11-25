INSERT IGNORE INTO BANK_USER (id, full_name, email)
VALUES
    (1, 'Ion Popescu', 'ion.popescu@example.com'),
    (2, 'Maria Ionescu', 'maria.ionescu@example.com'),
    (3, 'Andrei Dumitrescu', 'andrei.dumitrescu@example.com');

INSERT IGNORE INTO BANK_ACCOUNT (id, account_number, account_owner_name, account_balance)
VALUES
    (1, 'RO49AAAA1B31007593840001', 'Ion Popescu', 1500.50),
    (2, 'RO49AAAA1B31007593840002', 'Maria Ionescu', 3200.00),
    (3, 'RO49AAAA1B31007593840003', 'Andrei Dumitrescu', 750.25);

UPDATE BANK_ACCOUNT account
JOIN BANK_USER bank_user ON bank_user.full_name = account.account_owner_name
SET account.user_id = bank_user.id
WHERE account.user_id IS NULL;