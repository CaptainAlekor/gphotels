package com.alekor.gphotels.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Contacts {
    @Column(name = "contacts_phone", nullable = false)
    private String phone;

    @Column(name = "contacts_email", nullable = false)
    private String email;
}
