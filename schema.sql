CREATE SEQUENCE IF NOT EXISTS child_id_seq START 1;

CREATE TABLE IF NOT EXISTS groups (
    number VARCHAR(50)  PRIMARY KEY,
    name   VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS children (
    id           INT          PRIMARY KEY,
    full_name    VARCHAR(200) NOT NULL,
    gender       VARCHAR(1)   NOT NULL,
    age          INT          NOT NULL,
    group_number VARCHAR(50)  NOT NULL REFERENCES groups(number) ON DELETE CASCADE ON UPDATE CASCADE
);
