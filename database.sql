USE bank_management;

-- ==========================================
-- CUSTOMER TABLE
-- ==========================================
CREATE TABLE IF NOT EXISTS customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_code VARCHAR(20) UNIQUE NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    email VARCHAR(100),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ==========================================
-- ACCOUNT TABLE
-- ==========================================
CREATE TABLE IF NOT EXISTS account (
    account_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(20) UNIQUE NOT NULL,
    customer_id INT NOT NULL,
    account_type ENUM('Savings','Current') NOT NULL,
    branch VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) DEFAULT 0,
    opening_date DATE,
    status ENUM('Active','Inactive') DEFAULT 'Active',

    CONSTRAINT fk_customer
    FOREIGN KEY(customer_id)
    REFERENCES customer(customer_id)
    ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS savings_account (
    account_id INT PRIMARY KEY,
    interest_rate DOUBLE,
    CONSTRAINT fk_savings_account
    FOREIGN KEY(account_id)
    REFERENCES account(account_id)
    ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS current_account (
    account_id INT PRIMARY KEY,
    overdraft_limit DOUBLE,
    CONSTRAINT fk_current_account
    FOREIGN KEY(account_id)
    REFERENCES account(account_id)
    ON DELETE CASCADE
);

-- ==========================================
-- TRANSACTION TABLE
-- ==========================================
CREATE TABLE IF NOT EXISTS transactions (

    transaction_id INT AUTO_INCREMENT PRIMARY KEY,

    account_id INT NOT NULL,

    transaction_type ENUM(
        'Deposit',
        'Withdraw',
        'Transfer'
    ) NOT NULL,

    amount DECIMAL(12,2) NOT NULL,

    remarks VARCHAR(255),

    transaction_date TIMESTAMP
    DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_account
    FOREIGN KEY(account_id)
    REFERENCES account(account_id)
    ON DELETE CASCADE
);