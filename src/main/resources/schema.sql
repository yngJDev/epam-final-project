
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE IF NOT EXISTS users
(
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    firstname    VARCHAR(255),
    lastname     VARCHAR(255),
    middlename   VARCHAR(255),
    password     VARCHAR(255),
    phone_number VARCHAR(20) UNIQUE,
    email        VARCHAR(255) NOT NULL UNIQUE,
    role         VARCHAR(50)  NOT NULL,
    birth_date   DATE,
    balance      DECIMAL(10, 2)
);


CREATE TABLE IF NOT EXISTS authors
(
    id         VARCHAR(10) PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    bio        TEXT,
    photo_path VARCHAR(255)
);


CREATE TABLE IF NOT EXISTS books
(
    id               UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name             VARCHAR(255)   NOT NULL,
    genre            VARCHAR(255)   NOT NULL,
    age_group        VARCHAR(25),
    price            DECIMAL(10, 2) NOT NULL,
    publication_year INT,
    author_id        VARCHAR(10)    NOT NULL,
    number_of_pages  SMALLINT,
    characteristics  TEXT,
    description      TEXT,
    lang             VARCHAR(255)   NOT NULL,
    cover_path       VARCHAR(255)   NOT NULL,
    FOREIGN KEY (author_id) REFERENCES authors (id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS orders
(
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id      UUID NOT NULL,
    order_date   TIMESTAMP,
    order_price  DECIMAL(10, 2),
    order_status VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE
);


CREATE TABLE IF NOT EXISTS book_items
(
    id       UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID NOT NULL,
    book_id  UUID NOT NULL,
    quantity INT  NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books (id) ON DELETE CASCADE
);