CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       username VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       role ENUM('ADMIN', 'STUDENT') NOT NULL,
                       is_active               TINYINT         DEFAULT 0 NOT NULL,
                       created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                       created_by              VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL ,
                       modified_at             TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                       modified_by             VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL,
                       deleted_at              TIMESTAMP       comment 'deleted at' NULL,
                       deleted_by              VARCHAR(32)     comment 'deleted by' NULL
);

CREATE TABLE students (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nim VARCHAR(20) UNIQUE ,
                          name VARCHAR(150) NOT NULL,
                          user_id BIGINT UNIQUE,
                          FOREIGN KEY (user_id) REFERENCES users(id),
                          is_active               TINYINT         DEFAULT 0 NOT NULL,
                          created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                          created_by              VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL ,
                          modified_at             TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                          modified_by             VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL,
                          deleted_at              TIMESTAMP       comment 'deleted at' NULL,
                          deleted_by              VARCHAR(32)     comment 'deleted by' NULL
);

CREATE TABLE courses (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         code VARCHAR(50) NOT NULL UNIQUE,
                         name VARCHAR(150) NOT NULL,
                         is_active               TINYINT         DEFAULT 0 NOT NULL,
                         created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'created at',
                         created_by              VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL ,
                         modified_at             TIMESTAMP       DEFAULT CURRENT_TIMESTAMP NOT NULL comment 'modified at',
                         modified_by             VARCHAR(32)     DEFAULT 'NgeKost server'     NOT NULL,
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
                                qr_token VARCHAR(255),
                                FOREIGN KEY (course_id) REFERENCES courses(id)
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
