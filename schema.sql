CREATE TABLE Currencies
(
    ID       INTEGER PRIMARY KEY,
    Code     VARCHAR(3) UNIQUE,
    FullName VARCHAR(30),
    Sign     VARCHAR(1)
);

CREATE TABLE ExchangeRates
(
    ID               INTEGER PRIMARY KEY,
    BaseCurrencyId   INTEGER REFERENCES currencies (id),
    TargetCurrencyId INTEGER REFERENCES currencies (id),
    rate             DECIMAL(6),
    UNIQUE (BaseCurrencyId, TargetCurrencyId)
);

INSERT INTO currencies (Code, FullName, Sign)
VALUES ('USD', 'Dollar', '$'),
       ('EUR', 'Euro', '€'),
       ('RUB', 'Ruble', '₽');

INSERT INTO ExchangeRates (BaseCurrencyId, TargetCurrencyId, rate)
VALUES (1, 3, 90.5),
       (2, 3, 98.2);

SELECT *
FROM currencies;
SELECT *
FROM exchangeRates;
