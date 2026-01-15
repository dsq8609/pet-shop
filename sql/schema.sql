CREATE DATABASE IF NOT EXISTS jpetstore DEFAULT CHARACTER SET utf8mb4;
USE jpetstore;

DROP TABLE IF EXISTS user_log;
DROP TABLE IF EXISTS cart_item;
DROP TABLE IF EXISTS order_line;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS account;
DROP TABLE IF EXISTS item;
DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS category;

CREATE TABLE category (
  category_id VARCHAR(20) PRIMARY KEY,
  name VARCHAR(80) NOT NULL,
  description VARCHAR(255)
);

CREATE TABLE product (
  product_id VARCHAR(20) PRIMARY KEY,
  category_id VARCHAR(20) NOT NULL,
  name VARCHAR(80) NOT NULL,
  description VARCHAR(255),
  CONSTRAINT fk_product_category FOREIGN KEY (category_id) REFERENCES category(category_id)
);

CREATE TABLE item (
  item_id VARCHAR(20) PRIMARY KEY,
  product_id VARCHAR(20) NOT NULL,
  name VARCHAR(80) NOT NULL,
  description VARCHAR(255),
  image_url VARCHAR(255),
  list_price DECIMAL(10,2) NOT NULL,
  quantity INT NOT NULL,
  CONSTRAINT fk_item_product FOREIGN KEY (product_id) REFERENCES product(product_id)
);

CREATE TABLE account (
  username VARCHAR(30) PRIMARY KEY,
  password_hash VARCHAR(64) NOT NULL,
  email VARCHAR(80),
  phone VARCHAR(40),
  address1 VARCHAR(100),
  address2 VARCHAR(100)
);

CREATE TABLE orders (
  order_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(30) NOT NULL,
  total_amount DECIMAL(12,2) NOT NULL,
  ship_address1 VARCHAR(100),
  ship_address2 VARCHAR(100),
  created_at DATETIME NOT NULL,
  CONSTRAINT fk_orders_account FOREIGN KEY (username) REFERENCES account(username)
);

CREATE TABLE order_line (
  order_id BIGINT NOT NULL,
  line_no INT NOT NULL,
  item_id VARCHAR(20) NOT NULL,
  quantity INT NOT NULL,
  unit_price DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (order_id, line_no),
  CONSTRAINT fk_order_line_orders FOREIGN KEY (order_id) REFERENCES orders(order_id),
  CONSTRAINT fk_order_line_item FOREIGN KEY (item_id) REFERENCES item(item_id)
);

CREATE TABLE cart_item (
  username VARCHAR(30) NOT NULL,
  item_id VARCHAR(20) NOT NULL,
  quantity INT NOT NULL,
  unit_price DECIMAL(10,2) NOT NULL,
  updated_at DATETIME NOT NULL,
  PRIMARY KEY (username, item_id),
  CONSTRAINT fk_cart_item_account FOREIGN KEY (username) REFERENCES account(username),
  CONSTRAINT fk_cart_item_item FOREIGN KEY (item_id) REFERENCES item(item_id)
);

CREATE TABLE user_log (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(30),
  action VARCHAR(40) NOT NULL,
  target_type VARCHAR(40),
  target_id VARCHAR(60),
  request_uri VARCHAR(200) NOT NULL,
  method VARCHAR(10) NOT NULL,
  ip VARCHAR(60),
  user_agent VARCHAR(255),
  created_at DATETIME NOT NULL
);
