BEGIN TRANSACTION;

CREATE TABLE IF NOT EXISTS photographers (
    id      INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT,
    name    TEXT    NOT NULL,
    surname TEXT    NOT NULL,
    phone   TEXT    NOT NULL UNIQUE,
    email   TEXT    NOT NULL UNIQUE,
    town    TEXT    NOT NULL,
    address TEXT    NOT NULL
);

COMMIT;