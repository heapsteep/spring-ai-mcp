CREATE TABLE cab (
        id BIGSERIAL PRIMARY KEY,
        driver_name VARCHAR(255) NOT NULL,
        cab_type VARCHAR(50) NOT NULL,
        city VARCHAR(100) NOT NULL,
        available BOOLEAN NOT NULL
);

CREATE TABLE cab_booking (
        id BIGSERIAL PRIMARY KEY,
        username VARCHAR(255) NOT NULL,
        cab_id BIGINT NOT NULL REFERENCES cab (id),
        pickup_location VARCHAR(255) NOT NULL,
        drop_location VARCHAR(255) NOT NULL,
        pickup_time TIMESTAMP NOT NULL,
        status VARCHAR(50) NOT NULL,
        created_at TIMESTAMP NOT NULL
);
