package com.example.hotelreservation.service;

import com.example.hotelreservation.entity.Hotel;
import com.example.hotelreservation.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    private final HotelRepository repo;

    public HotelService(HotelRepository repo) {
        this.repo = repo;
    }

    public Hotel save(Hotel hotel) {
        return repo.save(hotel);
    }

    public List<Hotel> getAll() {
        return repo.findAll();
    }
}