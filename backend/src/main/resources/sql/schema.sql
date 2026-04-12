CREATE DATABASE IF NOT EXISTS game_trade DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE game_trade;

DROP TABLE IF EXISTS cart;
CREATE TABLE cart (
  id INT PRIMARY KEY AUTO_INCREMENT,
  yonghu_id INT,
  shangpin_id INT,
  buy_number INT,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  update_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_cart_user (yonghu_id),
  INDEX idx_cart_product (shangpin_id)
);

DROP TABLE IF EXISTS gonggao;
CREATE TABLE gonggao (
  id INT PRIMARY KEY AUTO_INCREMENT,
  gonggao_name VARCHAR(200),
  gonggao_photo VARCHAR(200),
  gonggao_types INT NOT NULL,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  gonggao_content TEXT,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS shangpin;
CREATE TABLE shangpin (
  id INT PRIMARY KEY AUTO_INCREMENT,
  shangpin_name VARCHAR(200),
  shangpin_uuid_number VARCHAR(200),
  shangpin_photo VARCHAR(200),
  shangpin_types INT,
  youxiwanfa_types INT,
  jiaoyileixing_types INT,
  caozuofangshi_types INT,
  remen_types INT,
  shangpin_kucun_number INT,
  shangpin_price INT,
  shangpin_old_money DECIMAL(10,2),
  shangpin_new_money DECIMAL(10,2),
  shangpin_clicknum INT,
  shangpin_content TEXT,
  shangxia_types INT,
  shangpin_delete INT,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_shangpin_name (shangpin_name),
  INDEX idx_shangpin_uuid (shangpin_uuid_number)
);

DROP TABLE IF EXISTS shangpin_collection;
CREATE TABLE shangpin_collection (
  id INT PRIMARY KEY AUTO_INCREMENT,
  shangpin_id INT,
  yonghu_id INT,
  shangpin_collection_types INT,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_collection_user (yonghu_id),
  INDEX idx_collection_product (shangpin_id)
);

DROP TABLE IF EXISTS shangpin_commentback;
CREATE TABLE shangpin_commentback (
  id INT PRIMARY KEY AUTO_INCREMENT,
  shangpin_id INT,
  yonghu_id INT,
  shangpin_commentback_text TEXT,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  reply_text TEXT,
  update_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_comment_user (yonghu_id),
  INDEX idx_comment_product (shangpin_id)
);

DROP TABLE IF EXISTS shangpin_order;
CREATE TABLE shangpin_order (
  id INT PRIMARY KEY AUTO_INCREMENT,
  shangpin_order_uuid_number VARCHAR(200),
  shangpin_id INT,
  yonghu_id INT,
  buy_number INT,
  shangpin_order_true_price DECIMAL(10,2),
  shangpin_order_courier_name VARCHAR(200),
  shangpin_order_courier_number VARCHAR(200),
  shangpin_order_types INT,
  shangpin_order_payment_types INT,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_order_user (yonghu_id),
  INDEX idx_order_product (shangpin_id),
  INDEX idx_order_uuid (shangpin_order_uuid_number)
);

DROP TABLE IF EXISTS tousu;
CREATE TABLE tousu (
  id INT PRIMARY KEY AUTO_INCREMENT,
  yonghu_id INT,
  shangpin_order_id INT,
  tousu_uuid_number VARCHAR(200),
  tousu_name VARCHAR(200),
  tousu_types INT NOT NULL,
  tousu_content TEXT,
  insert_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  chuli_types INT NOT NULL,
  chuli_content TEXT,
  update_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_tousu_user (yonghu_id),
  INDEX idx_tousu_order (shangpin_order_id)
);

DROP TABLE IF EXISTS users;
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(100),
  addtime TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS yonghu;
CREATE TABLE yonghu (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(200) UNIQUE,
  password VARCHAR(200),
  yonghu_name VARCHAR(200),
  yonghu_phone VARCHAR(200),
  yonghu_id_number VARCHAR(200),
  yonghu_photo VARCHAR(200),
  sex_types INT,
  yonghu_email VARCHAR(200),
  new_money DECIMAL(10,2),
  yonghu_sum_jifen DECIMAL(10,2),
  yonghu_new_jifen DECIMAL(10,2),
  huiyuandengji_types INT,
  yonghu_types INT,
  create_time TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP
);
