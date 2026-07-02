package com.alekor.gphotels.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class Arrival {
    @Column(name = "arrival_check_in", nullable = false)
    private String checkIn;

    @Column(name = "arrival_check_out")
    private String checkOut;
}
