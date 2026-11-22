package pl.wsb.ewydarzenia.event.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class VenueAddress {

    @Column(name = "street", length = 80)
    private String street;

    @Column(name = "city", nullable = false, length = 40)
    private String city;

    @Column(name = "postal_code", length = 6)
    private String postalCode;

    protected VenueAddress() {
    }

    VenueAddress(String street, String city, String postalCode) {
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }
}
