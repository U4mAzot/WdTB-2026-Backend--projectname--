package pl.wsb.ewydarzenia.event.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Miejsce, w którym mogą odbywać się różne wydarzenia.
 */
@Entity
@Table(name = "venue")
public class Venue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 80)
    private String name;

    @Embedded
    private VenueAddress address;

    protected Venue() {
    }

    public Venue(String name, String street, String city, String postalCode) {
        this.name = name;
        this.address = new VenueAddress(street, city, postalCode);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStreet() {
        return address.getStreet();
    }

    public String getCity() {
        return address.getCity();
    }

    public String getPostalCode() {
        return address.getPostalCode();
    }
}
