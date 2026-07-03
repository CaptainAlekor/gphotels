package com.alekor.gphotels.service;

import com.alekor.gphotels.dto.HotelDto;
import com.alekor.gphotels.dto.ShortHotelDto;
import com.alekor.gphotels.entity.Hotel;
import com.alekor.gphotels.exception.HotelNotFoundException;
import com.alekor.gphotels.mapper.HotelMapper;
import com.alekor.gphotels.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Transactional(readOnly = true)
    public List<ShortHotelDto> getAllHotels() {
        return hotelRepository.findAll()
            .stream()
            .map(hotelMapper::toShortDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public HotelDto getHotel(Long id) {
        return hotelRepository.findById(id)
            .map(hotelMapper::toHotelDto)
            .orElseThrow(() -> new HotelNotFoundException(id));
    }

    @Transactional
    public ShortHotelDto createHotel(HotelDto hotelDto) {
        Hotel hotel = hotelMapper.toEntity(hotelDto);
        Hotel saved = hotelRepository.save(hotel);
        return hotelMapper.toShortDto(saved);
    }

    @Transactional
    public ShortHotelDto addAmenities(Long id, List<String> amenities) {
        Hotel hotel = hotelRepository.findById(id)
            .orElseThrow(() -> new HotelNotFoundException(id));

        if (hotel.getAmenities() == null) {
            hotel.setAmenities(new ArrayList<>());
        }

        for (String amenity : amenities) {
            if (!hotel.getAmenities().contains(amenity)) {
                hotel.getAmenities().add(amenity);
            }
        }

        return hotelMapper.toShortDto(hotel);
    }

    @Transactional(readOnly = true)
    public List<ShortHotelDto> searchHotels(
        String name,
        String brand,
        String city,
        String country,
        List<String> amenities
    ) {
        List<String> amenitiesParam = (amenities == null || amenities.isEmpty()) ? null : amenities;
        long amenitiesCount = (amenitiesParam == null) ? 0L : amenitiesParam.size();

        return hotelRepository.search(
                blankToNull(name),
                blankToNull(brand),
                blankToNull(city),
                blankToNull(country),
                amenitiesParam,
                amenitiesCount
            )
            .stream()
            .map(hotelMapper::toShortDto)
            .toList();
    }

    private static String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }
}
