CREATE TABLE hotel (
        id BIGSERIAL PRIMARY KEY,
        name VARCHAR(255) NOT NULL,
        city VARCHAR(100) NOT NULL,
        address VARCHAR(255) NOT NULL,
        price_per_night NUMERIC(10, 2) NOT NULL,
        rooms_available INT NOT NULL,
        rating NUMERIC(2, 1) NOT NULL
);

CREATE TABLE hotel_booking (
        id BIGSERIAL PRIMARY KEY,
        username VARCHAR(255) NOT NULL,
        hotel_id BIGINT NOT NULL REFERENCES hotel (id),
        check_in DATE NOT NULL,
        check_out DATE NOT NULL,
        status VARCHAR(50) NOT NULL,
        created_at TIMESTAMP NOT NULL
);
