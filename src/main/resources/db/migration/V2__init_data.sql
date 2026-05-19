INSERT INTO country(name, continent)
VALUES
    ('Germany', 'Europe'),
    ('Italy', 'Europe'),
    ('USA', 'North America');

INSERT INTO host(created_at, updated_at, name, surname, country_id)
VALUES
    (NOW(), NOW(), 'John', 'Doe', 1),
    (NOW(), NOW(), 'Mario', 'Rossi', 2),
    (NOW(), NOW(), 'Mike', 'Smith', 3);

INSERT INTO accommodation(created_at, updated_at, name, category, condition, host_id, num_rooms, rented)
VALUES
    (NOW(), NOW(), 'City Apartment', 'APARTMENT', 'GOOD', 1, 3, false),
    (NOW(), NOW(), 'Beach House', 'HOUSE', 'GOOD', 2, 5, false),
    (NOW(), NOW(), 'Mountain Motel', 'MOTEL', 'GOOD', 3, 10, false);