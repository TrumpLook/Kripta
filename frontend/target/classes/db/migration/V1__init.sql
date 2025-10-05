CREATE TABLE IF NOT EXISTS sessions
(
    id          UUID PRIMARY KEY,
    sender      TEXT NOT NULL,
    recipient   TEXT NOT NULL,
    padding     TEXT NOT NULL CHECK (padding IN ('ZEROS', 'ANSIX923', 'PKCS7', 'ISO10126')),
    cipher_mode TEXT NOT NULL CHECK (cipher_mode IN ('ECB', 'CBC', 'PCBC', 'CFB', 'CTR', 'RD', 'OFB')),
    cipher_name TEXT NOT NULL CHECK (cipher_name IN ('MAGENTA', 'LOKI97', 'MARS', 'TWOFISH')),
    iv          BLOB,
    key         BLOB NOT NULL
);