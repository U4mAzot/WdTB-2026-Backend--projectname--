-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
-- LAB 03: najpierw konta i organizatorzy, potem wydarzenia, rezerwacje, bilety i przypisania tagów.
insert into user_account (email, display_name, role, created_at) values
    ('wrx81889@student.wroclaw.merito.pl',   'Patryk',   'USER',    current_timestamp),
    ('wrx82004@student.wroclaw.merito.pl',  'Rafał',  'USER',    current_timestamp),
    ('wrx83664@student.wroclaw.merito.pl',       'Aleksandra', 'USER', current_timestamp),
    ('konto@wck.example.com',        'Konto Wrocławskiego Centrum Kultury', 'PARTNER', current_timestamp),
    ('konto@backenddays.example.com', 'Konto Backend Days',                 'PARTNER', current_timestamp),
    ('konto@foto.example.com',        'Konto Anna Zielińska Foto',           'PARTNER', current_timestamp);

-- ===== LAB 02–03 · organizer =====
insert into organizer (name, email, phone, verified, registered_on, user_account_id) values
    ('Wrocławskie Centrum Kultury', 'kontakt@wck.example.com', '713001200', true,  '2026-09-15',
        (select id from user_account where email = 'konto@wck.example.com')),
    ('Backend Days sp. z o.o.', 'biuro@backenddays.example.com', null, true, '2026-10-02',
        (select id from user_account where email = 'konto@backenddays.example.com')),
    ('Anna Zielińska Foto', 'anna.foto@example.com', '600700800', false, '2026-10-20',
        (select id from user_account where email = 'konto@foto.example.com'));

-- ===== LAB 02–03 · event =====
insert into event (title, category, starts_at, capacity, ticket_price, venue_name, street, city, postal_code, organizer_id) values
    ('Koncert jazzowy na Rynku', 'CONCERT', '2026-11-14 19:00:00', 300, 79.00, 'Scena na Rynku', 'Rynek 1', 'Wrocław', '50-106',
        (select id from organizer where email = 'kontakt@wck.example.com')),
    ('Konferencja Backend Days', 'CONFERENCE', '2026-11-21 09:00:00', 450, 249.00, 'Hala Stulecia', 'Wystawowa 1', 'Wrocław', '51-618',
        (select id from organizer where email = 'biuro@backenddays.example.com')),
    ('Warsztaty fotografii mobilnej', 'WORKSHOP', '2026-12-05 11:00:00', 20, 120.00, 'Pracownia Kadr', null, 'Wrocław', null,
        (select id from organizer where email = 'anna.foto@example.com')),
    ('Bieg Mikołajkowy 5 km', 'SPORT', '2026-12-06 10:00:00', 800, 45.50, 'Park Szczytnicki', 'Adama Mickiewicza', 'Wrocław', '51-133',
        (select id from organizer where email = 'kontakt@wck.example.com'));

-- ===== LAB 02–03 · reservation =====
insert into reservation (customer_name, customer_email, seats, reserved_at, status, event_id) values
    ('Marek Lis', 'marek.lis@example.com', 2, '2026-10-25 12:30:00', 'CONFIRMED',
        (select id from event where title = 'Koncert jazzowy na Rynku')),
    ('Karolina Wójcik', 'k.wojcik@example.com', 4, '2026-10-26 18:05:00', 'PENDING',
        (select id from event where title = 'Konferencja Backend Days')),
    ('Tomasz Kaczmarek', 'tomek.k@example.com', 1, '2026-10-27 09:45:00', 'CANCELLED',
        (select id from event where title = 'Warsztaty fotografii mobilnej'));

-- ===== LAB 03 · ticket =====
-- Jeden rekord biletu na miejsce w rezerwacji. Ważność biletu wynika ze statusu rezerwacji.
insert into ticket (code, seat_number, price, reservation_id) values
    ('JAZZ-01', 1, 79.00, (select id from reservation where customer_email = 'marek.lis@example.com')),
    ('JAZZ-02', 2, 79.00, (select id from reservation where customer_email = 'marek.lis@example.com')),
    ('BACKEND-01', 1, 249.00, (select id from reservation where customer_email = 'k.wojcik@example.com')),
    ('BACKEND-02', 2, 249.00, (select id from reservation where customer_email = 'k.wojcik@example.com')),
    ('BACKEND-03', 3, 249.00, (select id from reservation where customer_email = 'k.wojcik@example.com')),
    ('BACKEND-04', 4, 249.00, (select id from reservation where customer_email = 'k.wojcik@example.com')),
    ('FOTO-01', 1, 120.00, (select id from reservation where customer_email = 'tomek.k@example.com'));

-- ===== LAB 03 · event_tag =====
insert into event_tag (name, slug, description, created_at) values
    ('Plener', 'plener', 'Wydarzenia na świeżym powietrzu', '2026-10-21 12:00:00'),
    ('Edukacja', 'edukacja', 'Wydarzenia rozwijające umiejętności', '2026-10-21 12:00:00'),
    ('Dla początkujących', 'dla-poczatkujacych', 'Wydarzenia bez wymogu wcześniejszego doświadczenia', '2026-10-21 12:00:00');

-- ===== LAB 03 · event_event_tag =====
insert into event_event_tag (event_id, event_tag_id) values
    ((select id from event where title = 'Koncert jazzowy na Rynku'), (select id from event_tag where slug = 'plener')),
    ((select id from event where title = 'Konferencja Backend Days'), (select id from event_tag where slug = 'edukacja')),
    ((select id from event where title = 'Warsztaty fotografii mobilnej'), (select id from event_tag where slug = 'edukacja')),
    ((select id from event where title = 'Warsztaty fotografii mobilnej'), (select id from event_tag where slug = 'dla-poczatkujacych')),
    ((select id from event where title = 'Bieg Mikołajkowy 5 km'), (select id from event_tag where slug = 'plener'));
