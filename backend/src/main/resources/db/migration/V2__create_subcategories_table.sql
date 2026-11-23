CREATE TABLE subcategories
(
    adding_category_id BIGINT NOT NULL,
    added_category_id  BIGINT NOT NULL,
    PRIMARY KEY (adding_category_id, added_category_id),
    CONSTRAINT uk_subcategories_added_category
        UNIQUE (added_category_id),
    CONSTRAINT fk_subcategories_adding_category
        FOREIGN KEY (adding_category_id)
            REFERENCES categories (category_id),
    CONSTRAINT fk_subcategories_added_category
        FOREIGN KEY (added_category_id)
            REFERENCES categories (category_id)
);