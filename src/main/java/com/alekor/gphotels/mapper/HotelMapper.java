package com.alekor.gphotels.mapper;

import com.alekor.gphotels.dto.*;
import com.alekor.gphotels.entity.Address;
import com.alekor.gphotels.entity.ArrivalTime;
import com.alekor.gphotels.entity.Contacts;
import com.alekor.gphotels.entity.Hotel;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Component
public class HotelMapper {
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    public Hotel toEntity(HotelDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.name());
        hotel.setDescription(dto.description());
        hotel.setBrand(dto.brand());
        hotel.setAddress(toAddress(dto.address()));
        hotel.setContacts(toContacts(dto.contacts()));
        hotel.setArrivalTime(toArrivalTime(dto.arrivalTime()));
        return hotel;
    }

    public ShortHotelDto toShortDto(Hotel hotel) {
        if (hotel == null) {
            return null;
        }
        return new ShortHotelDto(
            hotel.getId(),
            hotel.getName(),
            hotel.getDescription(),
            formatDate(hotel.getAddress()),
            hotel.getContacts().getPhone()
        );
    }

    public HotelDto toHotelDto(Hotel hotel) {
        if (hotel == null) {
            return null;
        }
        return new HotelDto(
            hotel.getId(),
            hotel.getName(),
            hotel.getDescription(),
            hotel.getBrand(),
            toAddressDto(hotel.getAddress()),
            toContactsDto(hotel.getContacts()),
            toArrivalTime(hotel.getArrivalTime()),
            hotel.getAmenities()
        );
    }

    private AddressDto toAddressDto(Address address) {
        return new AddressDto(
            address.getHouseNumber(),
            address.getStreet(),
            address.getCity(),
            address.getCountry(),
            address.getPostCode()
        );
    }

    private ContactsDto toContactsDto(Contacts contacts) {
        return new ContactsDto(contacts.getPhone(), contacts.getEmail());
    }

    private ArrivalTimeDto toArrivalTime(ArrivalTime arrivalTime) {
        return new ArrivalTimeDto(
            arrivalTime.getCheckIn().format(TIME_FORMATTER),
            Optional.ofNullable(arrivalTime.getCheckOut())
                .map(time -> time.format(TIME_FORMATTER))
                .orElse(null)
        );
    }

    private String formatDate(Address address) {
        return "%d %s, %s, %s, %s".formatted(
            address.getHouseNumber(),
            address.getStreet(),
            address.getCity(),
            address.getPostCode(),
            address.getCountry()
        );
    }

    private Address toAddress(AddressDto dto) {
        Address address = new Address();
        address.setHouseNumber(dto.houseNumber());
        address.setStreet(dto.street());
        address.setCity(dto.city());
        address.setCountry(dto.country());
        address.setPostCode(dto.postCode());
        return address;
    }

    private Contacts toContacts(ContactsDto dto) {
        Contacts contacts = new Contacts();
        contacts.setPhone(dto.phone());
        contacts.setEmail(dto.email());
        return contacts;
    }

    private ArrivalTime toArrivalTime(ArrivalTimeDto dto) {
        ArrivalTime arrivalTime = new ArrivalTime();
        arrivalTime.setCheckIn(LocalTime.parse(dto.checkIn(), TIME_FORMATTER));
        if (dto.checkOut() != null) {
            arrivalTime.setCheckOut(LocalTime.parse(dto.checkOut(), TIME_FORMATTER));
        }
        return arrivalTime;
    }
}
