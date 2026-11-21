# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 (w tym tabele łączące @ManyToMany: event_event_tag) · kolumny: 40 · relacje: 3 × @ManyToOne, 3 × @OneToMany, 1 × @OneToOne, 1 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| event | Event | 11 | organizer_id |
| event_tag | EventTag | 5 | — |
| organizer | Organizer | 7 | user_account_id |
| reservation | Reservation | 7 | event_id |
| ticket | Ticket | 5 | reservation_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    event {
        Long id PK
        Integer capacity
        EventCategory category
        String city
        Long organizer_id FK
        String postal_code
        LocalDateTime starts_at
        String street
        BigDecimal ticket_price
        String title
        String venue_name
    }
    event_tag {
        Long id PK
        LocalDateTime created_at
        String description
        String name
        String slug
    }
    organizer {
        Long id PK
        String email
        String name
        String phone
        LocalDate registered_on
        Long user_account_id FK
        Boolean verified
    }
    reservation {
        Long id PK
        String customer_email
        String customer_name
        Long event_id FK
        LocalDateTime reserved_at
        Integer seats
        ReservationStatus status
    }
    ticket {
        Long id PK
        String code
        BigDecimal price
        Long reservation_id FK
        Integer seat_number
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    event ||--o{ reservation : "event_id"
    event }o--o{ event_tag : "event_event_tag"
    organizer ||--o{ event : "organizer_id"
    reservation ||--o{ ticket : "reservation_id"
    user_account ||--o| organizer : "user_account_id"
```
