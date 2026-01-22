CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       role ENUM('ADMIN', 'STUDENT') NOT NULL,
                       is_active               TINYINT         DEFAULT 0 NOT NULL,
                       created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                       created_by              VARCHAR(32)     DEFAULT 'Attendances System Server'     NOT NULL ,
                       modified_at             TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                       modified_by             VARCHAR(32)     DEFAULT 'Attendances System Server'     NOT NULL,
                       deleted_at              TIMESTAMP       comment 'deleted at' NULL,
                       deleted_by              VARCHAR(32)     comment 'deleted by' NULL
);

CREATE TABLE students (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nim VARCHAR(20) UNIQUE,
                          name VARCHAR(150) NOT NULL,
                          major VARCHAR(100) NOT NULL,
                          user_id BIGINT UNIQUE,
                          is_active TINYINT DEFAULT 0 NOT NULL,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                          created_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                          modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
                          modified_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                          deleted_at TIMESTAMP NULL,
                          deleted_by VARCHAR(32) NULL,
                          FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE courses (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         code VARCHAR(50) NOT NULL UNIQUE,
                         name VARCHAR(150) NOT NULL,
                         is_active               TINYINT         DEFAULT 0 NOT NULL,
                         created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                         created_by              VARCHAR(32)     DEFAULT 'Attendances System Server'     NOT NULL ,
                         modified_at             TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                         modified_by             VARCHAR(32)     DEFAULT 'Attendances System Server'     NOT NULL,
                         deleted_at              TIMESTAMP       comment 'deleted at' NULL,
                         deleted_by              VARCHAR(32)     comment 'deleted by' NULL
);

CREATE TABLE class_sessions (
                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                course_id BIGINT NOT NULL,
                                start_time DATETIME NOT NULL,
                                end_time DATETIME NOT NULL,
                                latitude DOUBLE NOT NULL,
                                longitude DOUBLE NOT NULL,
                                lecturer VARCHAR(150),
                                place VARCHAR(150),
                                qr_token VARCHAR(255),
                                is_active TINYINT DEFAULT 0 NOT NULL,
                                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                                created_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                                modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                                modified_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                                deleted_at TIMESTAMP comment 'deleted at' NULL,
                                deleted_by VARCHAR(32) comment 'deleted by' NULL,
                                FOREIGN KEY (course_id) REFERENCES courses(id),
                                UNIQUE KEY unique_student_course (course_id, start_time, end_time)
);

CREATE TABLE attendances (
                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             class_session_id BIGINT NOT NULL,
                             student_nim VARCHAR(20) NOT NULL,
                             timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
                             latitude DOUBLE,
                             longitude DOUBLE,
                             valid BOOLEAN DEFAULT FALSE,
                             FOREIGN KEY (class_session_id) REFERENCES class_sessions(id),
                             FOREIGN KEY (student_nim) REFERENCES students(nim),
                             UNIQUE (class_session_id, student_nim)
);

CREATE TABLE studentcourse (
                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                               student_nim VARCHAR(20) NOT NULL,
                               course_id BIGINT NOT NULL,
                               enrolled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                               is_active TINYINT DEFAULT 0 NOT NULL,
                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                               created_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                               modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                               modified_by VARCHAR(32) DEFAULT 'Attendances System Server' NOT NULL,
                               deleted_at TIMESTAMP comment 'deleted at' NULL,
                               deleted_by VARCHAR(32) comment 'deleted by' NULL,
                               FOREIGN KEY (student_nim) REFERENCES students(nim),
                               FOREIGN KEY (course_id) REFERENCES courses(id),
                               UNIQUE KEY unique_student_course (student_nim, course_id)
);

INSERT INTO users (username, password, role, is_active) VALUES
                                                            ('admin1', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'ADMIN', 1),
                                                            ('admin2', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'ADMIN', 1),
                                                            ('student001', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student002', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student003', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student004', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student005', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student006', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student007', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1),
                                                            ('student008', '$2a$10$E90kcajHaZ06MTrXPHqph./vJ4YAQAEfhA8r.83ZEKGTMJEXU9tXK', 'STUDENT', 1);

INSERT INTO students (nim, name, major, user_id, is_active) VALUES
                                                                ('220511001', 'Ahmad Santoso', 'Teknik Informatika', 3, 1),
                                                                ('220511002', 'Siti Nurhaliza', 'Sistem Informasi', 4, 1),
                                                                ('220511003', 'Budi Wijaya', 'Teknik Informatika', 5, 1),
                                                                ('220511004', 'Dewi Sartika', 'Sains Data', 6, 1),
                                                                ('220511005', 'Eko Prasetyo', 'Teknik Informatika', 7, 1),
                                                                ('220511006', 'Fitriani Rahman', 'Desain Komunikasi Visual', 8, 1),
                                                                ('220511007', 'Guntur Hidayat', 'Teknik Informatika', 9, 1),
                                                                ('220511008', 'Hindun Lestari', 'Sistem Informasi', 10, 1);

INSERT INTO courses (code, name, is_active) VALUES
                                                ('TI101', 'Pemrograman Web', 1),
                                                ('TI102', 'Basis Data', 1),
                                                ('TI103', 'Jaringan Komputer', 1),
                                                ('TI104', 'Sistem Operasi', 1),
                                                ('TI105', 'Algoritma', 1),
                                                ('TI106', 'UI/UX Design', 1),
                                                ('TI107', 'Keamanan Siber', 1),
                                                ('TI108', 'Machine Learning', 1),
                                                ('TI109', 'Cloud Computing', 1),
                                                ('TI110', 'Big Data', 1);

INSERT INTO studentcourse (student_nim, course_id, is_active) VALUES
                                                                  ('220511001', 1, 1),
                                                                  ('220511001', 2, 1),
                                                                  ('220511002', 1, 1),
                                                                  ('220511002', 3, 1),
                                                                  ('220511003', 2, 1),
                                                                  ('220511003', 4, 1),
                                                                  ('220511004', 3, 1),
                                                                  ('220511004', 5, 1),
                                                                  ('220511005', 1, 1),
                                                                  ('220511006', 6, 1);

INSERT INTO class_sessions (course_id, start_time, end_time, latitude, longitude, lecturer, place, qr_token, is_active) VALUES
(1, '2026-01-17 01:00:00', '2026-01-17 02:00:00', -6.2088, 106.8456, 'Dr. Budi Santoso', 'Lab A101', 'qr_ti101_1701', 1),
(2, '2026-01-17 01:00:00', '2026-01-17 02:00:00', -6.2090, 106.8460, 'Prof. Siti Aisyah', 'Lab B102', 'qr_ti102_1701', 1),
(3, '2026-01-17 01:00:00', '2026-01-17 02:00:00', -6.2100, 106.8470, 'Ir. Ahmad Rahman', 'Ruang C203', 'qr_ti103_1701', 1),
(4, '2026-01-20 08:00:00', '2026-01-20 10:00:00', -6.2110, 106.8480, 'Dr. Eko Wijaya', 'Auditorium', 'qr_ti104_2001', 1),
(5, '2026-01-20 14:00:00', '2026-01-20 16:00:00', -6.2120, 106.8490, 'Dr. Fitri Lestari', 'Lab D204', 'qr_ti105_2001', 1),
(6, '2026-01-21 09:30:00', '2026-01-21 11:30:00', -6.2130, 106.8500, 'Dewi Sartika', 'Ruang E305', 'qr_ti106_2101', 1),
(1, '2026-01-22 13:00:00', '2026-01-22 15:00:00', -6.2070, 106.8440, 'Dr. Budi Santoso', 'Lab A101', 'qr_ti101_2201', 1),
(7, '2026-01-22 16:00:00', '2026-01-22 18:00:00', -6.2060, 106.8430, 'Guru Keamanan', 'Lab F406', 'qr_ti107_2201', 1),
(2, '2026-01-23 10:00:00', '2026-01-23 12:00:00', -6.2140, 106.8510, 'Prof. Siti Aisyah', 'Lab B102', 'qr_ti102_2301', 1);