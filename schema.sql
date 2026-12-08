CREATE TABLE currency(
                         id INTEGER PRIMARY KEY ,
                         name VARCHAR(3) UNIQUE NOT NULL
);

CREATE TABLE exchange_rates(
                               id INTEGER PRIMARY KEY,
                               base_currency_id INTEGER REFERENCES currency(id),
                               target_currency_id INTEGER REFERENCES currency(id),
                               course NUMERIC,
                               UNIQUE(base_currency_id, target_currency_id)
);

INSERT INTO currency (id, name) VALUES (1, 'USD'), (2, 'EUR'), (3, 'RUB');

INSERT INTO exchange_rates (base_currency_id, target_currency_id, course) VALUES (1, 3, 90.5);
INSERT INTO exchange_rates (base_currency_id, target_currency_id, course) VALUES (2, 3, 98.2);

SELECT * FROM currency;
SELECT * FROM exchange_rates;