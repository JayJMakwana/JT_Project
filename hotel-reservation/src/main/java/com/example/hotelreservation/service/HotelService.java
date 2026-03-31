package com.example.hotelreservation.service;

import com.example.hotelreservation.entity.Hotel;
import com.example.hotelreservation.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public Hotel createHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found!"));
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public List<Hotel> getHotelsByCity(String city) {
        return hotelRepository.findByCity(city);
    }

    public Hotel updateHotel(Long id, Hotel hotelDetails) {
        Hotel hotel = getHotelById(id);
        hotel.setName(hotelDetails.getName());
        hotel.setCity(hotelDetails.getCity());
        hotel.setTotalRooms(hotelDetails.getTotalRooms());
        return hotelRepository.save(hotel);
    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }

    // Getters for Hotel
    public Long getHotelId(Hotel hotel) {
        return hotel.getId();
    }

    public String getHotelName(Hotel hotel) {
        return hotel.getName();
    }

    public String getHotelCity(Hotel hotel) {
        return hotel.getCity();
    }

    public Integer getHotelTotalRooms(Hotel hotel) {
        return hotel.getTotalRooms();
    }
}