-- 1. USERS (Akun Login)
CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       role ENUM('HR', 'STAFF') NOT NULL,
                       is_active TINYINT DEFAULT 0 NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       created_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                       modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                       modified_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                       deleted_at TIMESTAMP NULL,
                       deleted_by VARCHAR(32) NULL
);

-- 2. EMPLOYEES (Data Karyawan)
CREATE TABLE employees (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           employee_code VARCHAR(50) UNIQUE NOT NULL,
                           full_name VARCHAR(150) NOT NULL,
                           department VARCHAR(100) NOT NULL,
                           position VARCHAR(100) NOT NULL,
                           user_id BIGINT UNIQUE,
                           is_active TINYINT DEFAULT 0 NOT NULL,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           created_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                           modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           modified_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                           deleted_at TIMESTAMP NULL,
                           deleted_by VARCHAR(32) NULL,
                           FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 3. QR TOKENS (Untuk Dynamic QR di Layar Kantor)
CREATE TABLE qr_tokens (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           token_code VARCHAR(255) NOT NULL,
                           valid_until DATETIME NOT NULL,
                           is_active TINYINT DEFAULT 0 NOT NULL,
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           created_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                           modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                           modified_by VARCHAR(32) DEFAULT 'System' NOT NULL,
                           deleted_at TIMESTAMP NULL,
                           deleted_by VARCHAR(32) NULL
);

-- 4. DAILY ATTENDANCES (Rekap Absen Harian)
CREATE TABLE daily_attendances (
                                   id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                   employee_code VARCHAR(50) NOT NULL,
                                   attendance_date DATE NOT NULL,

    -- Clock In
                                   clock_in_time DATETIME NULL,
                                   clock_in_latitude DOUBLE NULL,
                                   clock_in_longitude DOUBLE NULL,
                                   clock_in_qr_token VARCHAR(255) NULL, -- Bukti Token

    -- Clock Out
                                   clock_out_time DATETIME NULL,
                                   clock_out_latitude DOUBLE NULL,
                                   clock_out_longitude DOUBLE NULL,
                                   clock_out_qr_token VARCHAR(255) NULL, -- Bukti Token

                                   notes TEXT NULL,
                                   FOREIGN KEY (employee_code) REFERENCES employees(employee_code),
                                   UNIQUE KEY unique_daily_attendance (employee_code, attendance_date)
);
INSERT INTO users (username, password, role, is_active) VALUES
-- HR Users (IDs 1-10)
('hr_admin01', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin02', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin03', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin04', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin05', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin06', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin07', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin08', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin09', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),
('hr_admin10', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'HR', 1),

-- Staff Users (IDs 11-20)
('staff001', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff002', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff003', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff004', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff005', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff006', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff007', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff008', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff009', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1),
('staff010', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STAFF', 1);

-- 2. Insert Employees (Total 20 Employees, mapping ke user_id 1-20)
INSERT INTO employees (employee_code, full_name, department, position, user_id, is_active) VALUES
-- HR Employees (Mapping ke User ID 1-10)
('EMP-HR-001', 'Budi Santoso', 'Human Resources', 'HR Manager', 1, 1),
('EMP-HR-002', 'Siti Aminah', 'Human Resources', 'Recruitment Specialist', 2, 1),
('EMP-HR-003', 'Andi Pratama', 'Human Resources', 'Payroll Officer', 3, 1),
('EMP-HR-004', 'Dewi Lestari', 'Human Resources', 'Training Coordinator', 4, 1),
('EMP-HR-005', 'Eko Wijaya', 'Human Resources', 'HR Generalist', 5, 1),
('EMP-HR-006', 'Fajar Nugroho', 'Human Resources', 'Industrial Relations', 6, 1),
('EMP-HR-007', 'Gita Pertiwi', 'Human Resources', 'HR Admin', 7, 1),
('EMP-HR-008', 'Hendra Gunawan', 'Human Resources', 'Benefits Specialist', 8, 1),
('EMP-HR-009', 'Indah Sari', 'Human Resources', 'HR Supervisor', 9, 1),
('EMP-HR-010', 'Joko Susilo', 'Human Resources', 'HR Director', 10, 1),

-- Staff Employees (Mapping ke User ID 11-20)
('EMP-ST-001', 'Kevin Sanjaya', 'IT Development', 'Backend Developer', 11, 1),
('EMP-ST-002', 'Lina Marlina', 'IT Development', 'Frontend Developer', 12, 1),
('EMP-ST-003', 'Muhammad Rizky', 'Finance', 'Accountant', 13, 1),
('EMP-ST-004', 'Nadia Safitri', 'Finance', 'Tax Specialist', 14, 1),
('EMP-ST-005', 'Oscar Pratama', 'Marketing', 'Content Creator', 15, 1),
('EMP-ST-006', 'Putri Ayu', 'Marketing', 'Social Media Specialist', 16, 1),
('EMP-ST-007', 'Qori Iskandar', 'Operations', 'Operations Manager', 17, 1),
('EMP-ST-008', 'Rina Wati', 'Operations', 'Admin Staff', 18, 1),
('EMP-ST-009', 'Surya Saputra', 'Sales', 'Sales Executive', 19, 1),
('EMP-ST-010', 'Tono Sudiro', 'Sales', 'Sales Support', 20, 1);

INSERT INTO qr_tokens (token_code, valid_until, is_active, created_at) VALUES
('QR-SUPER-WEEKLY-PASS', '2026-02-11 23:59:59', 1, '2026-02-04 00:00:00');