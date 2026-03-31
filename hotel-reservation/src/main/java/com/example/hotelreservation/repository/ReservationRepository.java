package com.example.hotelreservation.repository;

import com.example.hotelreservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserId(Long userId);
    List<Reservation> findByRoomId(Long roomId);
    List<Reservation> findByRoomHotelCity(String city);
    List<Reservation> findByRoomHotelId(Long hotelId);
    @Query("SELECT r FROM Reservation r WHERE r.room.id = :roomId " +
            "AND r.checkInDate < :checkOutDate AND r.checkOutDate > :checkInDate")
    List<Reservation> findConflictingReservations(@Param("roomId") Long roomId,
                                                  @Param("checkInDate") LocalDate checkInDate,
                                                  @Param("checkOutDate") LocalDate checkOutDate);
}