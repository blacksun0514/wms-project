CREATE TABLE IF NOT EXISTS warehouse_type (
    type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(32) NOT NULL,
    remark VARCHAR(128) DEFAULT ''
);

CREATE TABLE IF NOT EXISTS warehouse (
    warehouse_id INT AUTO_INCREMENT PRIMARY KEY,
    warehouse_name VARCHAR(32) NOT NULL,
    type_id INT NOT NULL,
    max_capacity DOUBLE DEFAULT 0
);

CREATE TABLE IF NOT EXISTS location (
    loc_id INT AUTO_INCREMENT PRIMARY KEY,
    warehouse_id INT NOT NULL,
    loc_name VARCHAR(32) NOT NULL,
    single_max_num DOUBLE DEFAULT 0,
    area_type VARCHAR(16)
);

CREATE TABLE IF NOT EXISTS product_param (
    product_code VARCHAR(64) PRIMARY KEY,
    min_stock DOUBLE DEFAULT 0,
    max_stock DOUBLE DEFAULT 0,
    store_deadline INT DEFAULT 30
);

CREATE TABLE IF NOT EXISTS cost_param (
    id INT AUTO_INCREMENT PRIMARY KEY,
    global_coeff DECIMAL(5,2) DEFAULT 1.00,
    product_code VARCHAR(64),
    product_coeff DECIMAL(5,2) DEFAULT 1.00
);

CREATE TABLE IF NOT EXISTS in_stock_order (
    order_no VARCHAR(32) PRIMARY KEY,
    warehouse_id INT NOT NULL,
    product_code VARCHAR(64) NOT NULL,
    num DOUBLE DEFAULT 0,
    price DECIMAL(10,2) DEFAULT 0,
    check_result VARCHAR(16),
    status VARCHAR(16),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS out_stock_order (
    order_no VARCHAR(32) PRIMARY KEY,
    warehouse_id INT NOT NULL,
    product_code VARCHAR(64) NOT NULL,
    num DOUBLE DEFAULT 0,
    price DECIMAL(10,2) DEFAULT 0,
    batch_no VARCHAR(32),
    out_type VARCHAR(16),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NULL
);

CREATE TABLE IF NOT EXISTS return_stock_order (
    return_no VARCHAR(32) PRIMARY KEY,
    warehouse_id INT NOT NULL,
    product_code VARCHAR(64) NOT NULL,
    num DOUBLE DEFAULT 0,
    origin_order_no VARCHAR(32),
    return_type VARCHAR(16),
    check_result VARCHAR(16),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS stock_ledger (
    id INT AUTO_INCREMENT PRIMARY KEY,
    warehouse_id INT NOT NULL,
    product_code VARCHAR(64) NOT NULL,
    batch_no VARCHAR(32),
    stock_num DOUBLE DEFAULT 0,
    unit_price DECIMAL(10,2) DEFAULT 0,
    stock_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NULL
);

CREATE TABLE IF NOT EXISTS stock_warn_record (
    warn_id INT AUTO_INCREMENT PRIMARY KEY,
    product_code VARCHAR(64) NOT NULL,
    warehouse_id INT NOT NULL,
    warn_type VARCHAR(16),
    stock_num DOUBLE DEFAULT 0,
    warn_status VARCHAR(16),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    handle_time TIMESTAMP NULL
);

CREATE TABLE IF NOT EXISTS sys_user (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(32) NOT NULL,
    password VARCHAR(64) NOT NULL,
    real_name VARCHAR(32) NOT NULL,
    role_type VARCHAR(16),
    phone VARCHAR(11) DEFAULT '',
    status VARCHAR(16),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login_time TIMESTAMP NULL
);