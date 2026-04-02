package com.hotel.backend.repository;

import com.hotel.backend.entity.Reservation;
import com.hotel.backend.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("SELECT r FROM Reservation r WHERE r.room = :room AND " +
           "((r.checkInDate <= :checkOut AND r.checkOutDate >= :checkIn))")
    List<Reservation> findOverlappingReservations(@Param("room") Room room,
                                                  @Param("checkIn") LocalDate checkIn,
                                                  @Param("checkOut") LocalDate checkOut);
    @Query("SELECT r FROM Reservation r WHERE r.room = :room AND r.checkInDate > :today")
    List<Reservation> findFutureReservations(@Param("room") Room room, @Param("today") LocalDate today);
}