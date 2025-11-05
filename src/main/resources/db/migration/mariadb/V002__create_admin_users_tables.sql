CREATE TABLE admins
(
    id       BIGINT AUTO_INCREMENT NOT NULL,
    username VARCHAR(255)          NULL,
    email    VARCHAR(255)          NULL,
    password VARCHAR(255)          NULL,
    CONSTRAINT pk_admins PRIMARY KEY (id)
);

CREATE TABLE admins_authorities
(
    admin_id  BIGINT       NOT NULL,
    authority VARCHAR(255) NULL
);

ALTER TABLE admins_authorities
    ADD CONSTRAINT fk_admins_authorities_on_admin FOREIGN KEY (admin_id) REFERENCES admins (id);