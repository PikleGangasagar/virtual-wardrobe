
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),

    email VARCHAR(255) NOT NULL UNIQUE,

    password_hash VARCHAR(255) NOT NULL,

    profile_image_url VARCHAR(500),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    is_deleted BOOLEAN DEFAULT FALSE
);


CREATE TABLE clothing_items (

    clothing_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    name VARCHAR(150) NOT NULL,

    category VARCHAR(50) NOT NULL,

    color VARCHAR(50),

    brand VARCHAR(100),

    season VARCHAR(30),

    image_url VARCHAR(500),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    is_deleted BOOLEAN DEFAULT FALSE,

    CONSTRAINT fk_clothing_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
);


CREATE TABLE outfits (

    outfit_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    outfit_name VARCHAR(150) NOT NULL,

    description VARCHAR(500),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    is_deleted BOOLEAN DEFAULT FALSE,

    CONSTRAINT fk_outfit_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
);


CREATE TABLE outfit_items (

    outfit_item_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    outfit_id BIGINT NOT NULL,

    clothing_id BIGINT NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_outfititem_outfit
        FOREIGN KEY (outfit_id)
        REFERENCES outfits(outfit_id),

    CONSTRAINT fk_outfititem_clothing
        FOREIGN KEY (clothing_id)
        REFERENCES clothing_items(clothing_id)
);

CREATE INDEX idx_user_email
ON users(email);

CREATE INDEX idx_clothing_user
ON clothing_items(user_id);

CREATE INDEX idx_outfit_user
ON outfits(user_id);

CREATE INDEX idx_outfititem_outfit
ON outfit_items(outfit_id);

ALTER TABLE users
ADD COLUMN last_login_at TIMESTAMP NULL;

ALTER TABLE users
ADD COLUMN account_status VARCHAR(20)
DEFAULT 'ACTIVE';

ALTER TABLE outfit_items
ADD CONSTRAINT uk_outfit_clothing
UNIQUE(outfit_id, clothing_id);

CREATE INDEX idx_clothing_category
ON clothing_items(category);

