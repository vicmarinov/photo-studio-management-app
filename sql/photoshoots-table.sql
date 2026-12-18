BEGIN TRANSACTION;

CREATE TABLE IF NOT EXISTS photoshoots (
    id               INTEGER  NOT NULL PRIMARY KEY AUTOINCREMENT,
    name             TEXT     NOT NULL,
    type             TEXT     NOT NULL,
    date_time        DATETIME NOT NULL,
    location         TEXT     NOT NULL,
    client_name      TEXT     NOT NULL,
    client_phone     TEXT     NOT NULL,
    client_email     TEXT,
    client_town      TEXT,
    client_address   TEXT,
    price            REAL     NOT NULL CHECK(price >= 0),
    is_paid          BIT      NOT NULL DEFAULT FALSE,
    is_completed     BIT      NOT NULL DEFAULT FALSE,
    photographer_id  INTEGER  REFERENCES photographers(id) ON DELETE SET NULL,
    notes            TEXT
);

CREATE INDEX IF NOT EXISTS index_photoshoots_photographer_id_fk
ON photoshoots(photographer_id);

COMMIT;