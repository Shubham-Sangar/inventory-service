CREATE TABLE inventory (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sku_code VARCHAR(255) NOT NULL UNIQUE,
    quantity INT NOT NULL
);

INSERT INTO inventory (sku_code, quantity) VALUES
('iphone_15', 100),
('samsung_s23', 0),
('pixel_8', 50);
