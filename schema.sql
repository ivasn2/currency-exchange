CREATE TABLE currencies
(
    id   INTEGER PRIMARY KEY,
    name VARCHAR(30) UNIQUE NOT NULL,
    code VARCHAR(3) UNIQUE  NOT NULL,
    sign VARCHAR(1) UNIQUE  NOT NULL
);

CREATE TABLE exchangeRates
(
    id                 INTEGER PRIMARY KEY,
    baseCurrency   INTEGER REFERENCES currencies (id),
    targetCurrency INTEGER REFERENCES currencies (id),
    rate               NUMERIC,
    UNIQUE (baseCurrency, targetCurrency)
);

INSERT INTO currencies (name, code, sign)
VALUES ('Dollar', 'USD', '$'),
       ('Euro', 'EUR', '€'),
       ('Ruble', 'RUB', '₽');

INSERT INTO exchangeRates (baseCurrency, targetCurrency, rate)
VALUES (1, 3, 90.5),
       (2, 3, 98.2);

SELECT *
FROM currencies;
SELECT *
FROM exchangeRates;