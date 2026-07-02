package com.alekor.gphotels.dto;

public record ShortHotelDto(
    Long id,
    String name,
    String description,
    String address,
    String phone
) {

}