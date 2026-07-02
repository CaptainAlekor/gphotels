package com.alekor.gphotels.service;

import com.alekor.gphotels.dto.HotelDto;
import com.alekor.gphotels.dto.ShortHotelDto;
import com.alekor.gphotels.exception.HotelNotFoundException;
import com.alekor.gphotels.mapper.HotelMapper;
import com.alekor.gphotels.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
}
