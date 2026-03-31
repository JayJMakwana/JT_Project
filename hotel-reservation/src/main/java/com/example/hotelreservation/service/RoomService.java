package com.example.hotelreservation.service;

import com.example.hotelreservation.entity.Room;
import com.example.hotelreservation.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class RoomService {

    @Autowired
    private RoomRepository roomRepository;

    public Room createRoom(Room room) {
        room.setStatus("AVAILABLE");
        return roomRepository.save(room);
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found!"));
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> getRoomsByHotelId(Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    public List<Room> getAvailableRooms(Long hotelId, LocalDate checkInDate,
                                        LocalDate checkOutDate, Integer guestCount) {
        return roomRepository.findAvailableRooms(hotelId, checkInDate, checkOutDate, guestCount);
    }

    public Room updateRoom(Long id, Room roomDetails) {
        Room room = getRoomById(id);
        room.setNumber(roomDetails.getNumber());
        room.setType(roomDetails.getType());
        room.setCapacity(roomDetails.getCapacity());
        room.setPrice(roomDetails.getPrice());
        room.setStatus(roomDetails.getStatus());
        return roomRepository.save(room);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    // Getters for Room
    public Long getRoomId(Room room) {
        return room.getId();
    }

    public String getRoomNumber(Room room) {
        return room.getNumber();
    }

    public String getRoomType(Room room) {
        return room.getType();
    }

    public Integer getRoomCapacity(Room room) {
        return room.getCapacity();
    }

    public Double getRoomPrice(Room room) {
        return room.getPrice();
    }

    public String getRoomStatus(Room room) {
        return room.getStatus();
    }
}