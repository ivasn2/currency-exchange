CREATE TABLE  IF NOT EXISTS Currencies
(
    ID       INTEGER PRIMARY KEY,
    Code     VARCHAR(3) UNIQUE,
    FullName VARCHAR(30),
    Sign     VARCHAR(1)
);

CREATE TABLE  IF NOT EXISTS ExchangeRates
(
    ID               INTEGER PRIMARY KEY,
    BaseCurrencyId   INTEGER REFERENCES currencies (id),
    TargetCurrencyId INTEGER REFERENCES currencies (id),
    rate             DECIMAL(6),
    UNIQUE (BaseCurrencyId, TargetCurrencyId)
);

INSERT OR IGNORE INTO Currencies (Code, FullName, Sign)
VALUES ('USD', 'Dollar', '$'),
       ('EUR', 'Euro', '€'),
       ('RUB', 'Ruble', '₽');

INSERT OR IGNORE INTO ExchangeRates (BaseCurrencyId, TargetCurrencyId, rate)
VALUES (1, 3, 90.5),
       (2, 3, 98.2);
