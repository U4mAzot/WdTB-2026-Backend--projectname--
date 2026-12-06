-- Wydarzenie poza Wrocławiem: w data.sql wszystkie obiekty są we Wrocławiu, a test ma pokazać, że miasto filtruje wynik.
insert into venue (name, street, city, postal_code) values
    ('Klub Studio', 'Budryka 4', 'Kraków', '30-072');

insert into event (title, category, starts_at, capacity, ticket_price, venue_id, organizer_id) values
    ('Koncert rockowy w Krakowie', 'CONCERT', '2026-11-10 20:00:00', 600, 99.00,
     (select id from venue where name = 'Klub Studio'), 1);
