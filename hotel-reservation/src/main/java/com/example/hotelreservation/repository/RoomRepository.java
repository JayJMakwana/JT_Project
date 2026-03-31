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
    List<Room> findByStatus(String status);

    @Query("SELECT r FROM Room r WHERE r.hotel.id = :hotelId AND r.status = 'AVAILABLE' " +
            "AND r.capacity >= :guestCount AND r NOT IN " +
            "(SELECT res.room FROM Reservation res WHERE " +
            "(res.checkInDate < :checkOutDate AND res.checkOutDate > :checkInDate))")
    List<Room> findAvailableRooms(@Param("hotelId") Long hotelId,
                                  @Param("checkInDate") LocalDate checkInDate,
                                  @Param("checkOutDate") LocalDate checkOutDate,
                                  @Param("guestCount") Integer guestCount);
}