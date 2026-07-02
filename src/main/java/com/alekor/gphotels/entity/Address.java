package com.alekor.gphotels.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Address {
    @Column(name = "address_house_number", nullable = false)
    private Integer houseNumber;

    @Column(name = "address_street", nullable = false)
    private String street;

    @Column(name = "address_city", nullable = false)
    private String city;

    @Column(name = "address_country", nullable = false)
    private String country;

    @Column(name = "address_post_code", nullable = false)
    private String postCode;
}
