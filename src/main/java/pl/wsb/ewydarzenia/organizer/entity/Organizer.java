package pl.wsb.ewydarzenia.organizer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import pl.wsb.ewydarzenia.account.domain.UserAccount;
import pl.wsb.ewydarzenia.event.entity.Event;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Organizator wydarzeń: firma albo osoba, która wystawia wydarzenia w serwisie.
 */
@Entity
@Table(name = "organizer")
public class Organizer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 80)
    private String name;

    @Column(name = "email", nullable = false, unique = true, length = 120)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "verified", nullable = false)
    private Boolean verified;

    @Column(name = "registered_on", nullable = false)
    private LocalDate registeredOn;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false, unique = true)
    private UserAccount account;

    @OneToMany(mappedBy = "organizer", fetch = FetchType.LAZY)
    private List<Event> events = new ArrayList<>();

    protected Organizer() {
    }

    public Organizer(String name, String email, String phone, Boolean verified, LocalDate registeredOn,
                     UserAccount account) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.verified = verified;
        this.registeredOn = registeredOn;
        this.account = Objects.requireNonNull(account);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public Boolean getVerified() {
        return verified;
    }

    public LocalDate getRegisteredOn() {
        return registeredOn;
    }

    public UserAccount getAccount() {
        return account;
    }

    public List<Event> getEvents() {
        return Collections.unmodifiableList(events);
    }

    public void addEvent(Event event) {
        Organizer eventOrganizer = event.getOrganizer();
        if (eventOrganizer != this && (id == null || !id.equals(eventOrganizer.getId()))) {
            throw new IllegalArgumentException("Wydarzenie należy do innego organizatora");
        }
        if (!events.contains(event)) {
            events.add(event);
        }
    }
}
