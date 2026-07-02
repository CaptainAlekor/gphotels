package com.alekor.gphotels.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@Embeddable
public class ArrivalTime {
    @Column(name = "arrival_check_in", nullable = false)
    private LocalTime checkIn;

    @Column(name = "arrival_check_out")
    private LocalTime checkOut;
}
