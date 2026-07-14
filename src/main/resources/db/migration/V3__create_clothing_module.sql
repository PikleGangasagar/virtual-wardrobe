CREATE TABLE brands (

    brand_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_brand_name UNIQUE (name)

);

CREATE TABLE seasons (

    season_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(50) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_season_name UNIQUE (name)

);

CREATE TABLE occasions (

    occasion_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT uk_occasion_name UNIQUE (name)

);

CREATE TABLE clothing_items (

    clothing_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    category_id BIGINT NOT NULL,

    brand_id BIGINT,

    name VARCHAR(150) NOT NULL,

    description VARCHAR(255),

    primary_color VARCHAR(50) NOT NULL,

    secondary_color VARCHAR(50),

    pattern VARCHAR(30),

    material VARCHAR(50),

    sleeve_type VARCHAR(30),

    fit VARCHAR(30),

    laundry_status VARCHAR(30),

    favorite BOOLEAN NOT NULL DEFAULT FALSE,

    wear_count INT NOT NULL DEFAULT 0,

    last_worn DATETIME,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_clothing_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),

    CONSTRAINT fk_clothing_category
        FOREIGN KEY (category_id)
        REFERENCES categories(id),

    CONSTRAINT fk_clothing_brand
        FOREIGN KEY (brand_id)
        REFERENCES brands(brand_id)

);

CREATE TABLE clothing_images (

    image_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    clothing_id BIGINT NOT NULL,

    image_url VARCHAR(500) NOT NULL,

    display_order INT NOT NULL DEFAULT 1,

    primary_image BOOLEAN NOT NULL DEFAULT FALSE,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_image_clothing
        FOREIGN KEY (clothing_id)
        REFERENCES clothing_items(clothing_id)

);

CREATE TABLE clothing_item_seasons (

    clothing_id BIGINT NOT NULL,

    season_id BIGINT NOT NULL,

    PRIMARY KEY (clothing_id, season_id),

    CONSTRAINT fk_clothing_season_clothing
        FOREIGN KEY (clothing_id)
        REFERENCES clothing_items(clothing_id),

    CONSTRAINT fk_clothing_season_season
        FOREIGN KEY (season_id)
        REFERENCES seasons(season_id)

);
CREATE TABLE clothing_item_occasions (

    clothing_id BIGINT NOT NULL,

    occasion_id BIGINT NOT NULL,

    PRIMARY KEY (clothing_id, occasion_id),

    CONSTRAINT fk_clothing_occasion_clothing
        FOREIGN KEY (clothing_id)
        REFERENCES clothing_items(clothing_id),

    CONSTRAINT fk_clothing_occasion_occasion
        FOREIGN KEY (occasion_id)
        REFERENCES occasions(occasion_id)

);	
    