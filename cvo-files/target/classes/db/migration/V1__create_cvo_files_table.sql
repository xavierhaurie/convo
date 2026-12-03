-- database/schema should already exist: cvo_files

CREATE TABLE cvo_files (
                         id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                         name  VARCHAR(255),
                         description VARCHAR(1000),
                         uuid VARCHAR(36)
);
