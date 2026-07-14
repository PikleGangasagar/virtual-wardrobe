CREATE TABLE categories (

    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(50) NOT NULL,

    description VARCHAR(255),

    icon VARCHAR(50),

    color VARCHAR(20),

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME,

    updated_at DATETIME,

    user_id BIGINT NOT NULL,

    CONSTRAINT fk_category_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),

    CONSTRAINT uk_category_name_user
        UNIQUE(user_id, name)
);