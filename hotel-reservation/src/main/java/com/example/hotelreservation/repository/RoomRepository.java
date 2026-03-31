package com.example.hotelreservation.repository;

import com.example.hotelreservation.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
    List<Room> findByHotelCity(String city);

    @Query("""
        SELECT r FROM Room r
        WHERE r.hotel.city = :city
        AND r.id NOT IN (
        SELECT res.room.id FROM Reservation res
        )
    """)
    List<Room> findAvailableRoomsByCity(String city);
}