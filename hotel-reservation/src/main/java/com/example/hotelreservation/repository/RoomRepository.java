package com.example.hotelreservation.repository;

import com.example.hotelreservation.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {}