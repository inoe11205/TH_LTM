CREATE DATABASE IF NOT EXISTS quanlytaikhoan
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE quanlytaikhoan;

CREATE TABLE IF NOT EXISTS taikhoan (
  username VARCHAR(50) NOT NULL PRIMARY KEY,
  password VARCHAR(50) NOT NULL,
  path VARCHAR(200) NOT NULL,
  per INT NOT NULL
);
