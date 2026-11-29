-- Campus Market - schema.sql (create the database and tables)
-- Run this first, then data.sql

DROP DATABASE IF EXISTS campus_market_db;
CREATE DATABASE campus_market_db;
USE campus_market_db;

CREATE TABLE users (
    user_id       INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(30)  NOT NULL UNIQUE,
    email         VARCHAR(100) NOT NULL UNIQUE,
    password_hash CHAR(60)     NOT NULL,          -- BCrypt hash, never the real password
    full_name     VARCHAR(100) NOT NULL,
    role          VARCHAR(10)  NOT NULL,          -- STUDENT or ADMIN
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE categories (
    category_id   INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(60) NOT NULL UNIQUE
);

CREATE TABLE products (
    product_id     INT AUTO_INCREMENT PRIMARY KEY,
    seller_id      INT NOT NULL,
    category_id    INT NOT NULL,
    title          VARCHAR(150)  NOT NULL,
    description    TEXT          NOT NULL,
    price          DECIMAL(10,2) NOT NULL,
    item_condition VARCHAR(20)   NOT NULL,        -- NEW, LIKE_NEW, GOOD, FAIR
    status         VARCHAR(20)   NOT NULL,        -- PENDING, AVAILABLE, SOLD, REJECTED
    created_at     TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (seller_id)   REFERENCES users(user_id),
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE purchase_requests (
    request_id     INT AUTO_INCREMENT PRIMARY KEY,
    product_id     INT NOT NULL,
    buyer_id       INT NOT NULL,
    offered_price  DECIMAL(10,2) NULL,            -- NULL = buy at the listed price
    request_status VARCHAR(20)   NOT NULL,        -- PENDING, ACCEPTED, REJECTED
    request_date   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE,
    FOREIGN KEY (buyer_id)   REFERENCES users(user_id)
);

CREATE TABLE meeting_arrangements (
    meeting_id        INT AUTO_INCREMENT PRIMARY KEY,
    request_id        INT NOT NULL,
    proposed_location VARCHAR(100) NOT NULL,
    proposed_time     DATETIME     NOT NULL,
    meeting_status    VARCHAR(20)  NOT NULL,      -- PROPOSED, CONFIRMED, REJECTED
    FOREIGN KEY (request_id) REFERENCES purchase_requests(request_id) ON DELETE CASCADE
);
