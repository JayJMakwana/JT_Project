package com.example.hotelreservation.controller;

import com.example.hotelreservation.entity.Hotel;
import com.example.hotelreservation.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelService service;

    public HotelController(HotelService service) {
        this.service = service;
    }

    @PostMapping
    public Hotel addHotel(@RequestBody Hotel hotel) {
        return service.save(hotel);
    }

    @GetMapping
    public List<Hotel> getHotels() {
        return service.getAll();
    }
}