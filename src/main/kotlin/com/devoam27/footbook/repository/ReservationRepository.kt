package com.devoam27.footbook.repository

import com.devoam27.footbook.entity.Reservation
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate
import java.time.LocalTime

interface ReservationRepository : JpaRepository<Reservation, Long>{
    fun
    existsByTerrain_IdAndDateReservationAndHeureDebutLessThanAndHeureFinGreaterThan(
        terrainId: Long,
        dateReservation: LocalDate,
        heureDebut: LocalTime,
        heureFin: LocalTime
    ): Boolean
}