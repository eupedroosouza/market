CREATE TABLE IF NOT EXISTS products
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    name          VARCHAR(512)          NOT NULL,
    `description` TEXT                  NOT NULL,
    image         VARCHAR(2048)         NOT NULL,
    price         DECIMAL(12, 2)        NOT NULL,
    enabled       BIT(1)                NOT NULL,
    CONSTRAINT pk_product PRIMARY KEY (id)
);