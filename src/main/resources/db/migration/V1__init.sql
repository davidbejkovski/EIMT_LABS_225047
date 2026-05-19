CREATE TABLE country(
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        continent VARCHAR(100) NOT NULL
);

CREATE TABLE host(
                     id BIGSERIAL PRIMARY KEY,
                     created_at TIMESTAMP DEFAULT NOW(),
                     updated_at TIMESTAMP DEFAULT NOW(),
                     name VARCHAR(100) NOT NULL,
                     surname VARCHAR(100) NOT NULL,
                     country_id BIGINT REFERENCES country(id)
);

CREATE TABLE accommodation(
                              id BIGSERIAL PRIMARY KEY,
                              created_at TIMESTAMP DEFAULT NOW(),
                              updated_at TIMESTAMP DEFAULT NOW(),
                              name VARCHAR(100) NOT NULL,
                              category VARCHAR(50),
                              condition VARCHAR(50),
                              host_id BIGINT REFERENCES host(id),
                              num_rooms INT,
                              rented BOOLEAN DEFAULT false
);