# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 · kolumny: 35 · relacje: 4 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| event | Event | 8 | organizer_id, venue_id |
| organizer | Organizer | 6 | — |
| participant | Participant | 5 | user_account_id |
| reservation | Reservation | 6 | event_id, participant_id |
| user_account | UserAccount | 5 | — |
| venue | Venue | 5 | — |

```mermaid
erDiagram
    event {
        Long id PK
        Integer capacity
        EventCategory category
        Long organizer_id FK
        LocalDateTime starts_at
        BigDecimal ticket_price
        String title
        Long venue_id FK
    }
    organizer {
        Long id PK
        String email
        String name
        String phone
        LocalDate registered_on
        Boolean verified
    }
    participant {
        Long id PK
        String email
        String full_name
        String phone
        Long user_account_id FK
    }
    reservation {
        Long id PK
        Long event_id FK
        Long participant_id FK
        LocalDateTime reserved_at
        Integer seats
        ReservationStatus status
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    venue {
        Long id PK
        String city
        String name
        String postal_code
        String street
    }
    event ||--o{ reservation : "event_id"
    organizer ||--o{ event : "organizer_id"
    participant ||--o{ reservation : "participant_id"
    user_account |o--o| participant : "user_account_id"
    venue ||--o{ event : "venue_id"
```
