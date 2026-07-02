package com.alekor.gphotels.dto;

import java.util.List;

public record HotelDto(
    Long id,
    String name,
    String description,
    String brand,
    AddressDto address,
    ContactsDto contacts,
    ArrivalTimeDto arrivalTime,
    List<String> amenities
) {
}
