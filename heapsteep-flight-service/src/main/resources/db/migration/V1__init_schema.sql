CREATE TABLE flight (
        id BIGSERIAL PRIMARY KEY,
        flight_number VARCHAR(20) NOT NULL UNIQUE,
        origin VARCHAR(100) NOT NULL,
        destination VARCHAR(100) NOT NULL,
        departure_time TIME NOT NULL,
        arrival_time TIME NOT NULL,
        price NUMERIC(10, 2) NOT NULL,
        seats_available INT NOT NULL
);

CREATE TABLE flight_booking (
        id BIGSERIAL PRIMARY KEY,
        username VARCHAR(255) NOT NULL,
        flight_id BIGINT NOT NULL REFERENCES flight (id),
        travel_date DATE NOT NULL,
        status VARCHAR(50) NOT NULL,
        created_at TIMESTAMP NOT NULL
);
