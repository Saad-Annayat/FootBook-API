package com.devoam27.footbook.service

import com.devoam27.footbook.entity.Reservation
import com.devoam27.footbook.repository.ReservationRepository
import com.devoam27.footbook.repository.TerrainRepository
import com.devoam27.footbook.repository.UserRepository
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.LocalTime

@Service
class ReservationService(
    private val reservationRepository: ReservationRepository,
    private val userRepository: UserRepository,
    private val terrainRepository: TerrainRepository
) {

    fun getAll(): List<Reservation> {
        return reservationRepository.findAll()
    }

    fun getById(id: Long): Reservation {
        return reservationRepository.findById(id)
            .orElseThrow { RuntimeException("Reservation not found") }
    }

    fun create(reservation: Reservation): Reservation {

        val userId = reservation.user?.id ?:
        throw RuntimeException("User ID obligatoire")

        val terrainId = reservation.terrain?.id ?:
        throw RuntimeException("Terrain ID obligatoire")

        val user = userRepository.findById(userId)
            .orElseThrow { RuntimeException("User not found") }

        val terrain = terrainRepository.findById(terrainId)
            .orElseThrow { RuntimeException("Terrain not found") }

        reservation.user = user
        reservation.terrain = terrain

        return reservationRepository.save(reservation)
    }

    fun update(id: Long, reservation: Reservation): Reservation {
        val old = getById(id)
        old.dateReservation = reservation.dateReservation
        old.heureDebut = reservation.heureDebut
        old.heureFin = reservation.heureFin
        old.statut = reservation.statut
        old.modePaiement = reservation.modePaiement
        return reservationRepository.save(old)
    }

    fun delete(id: Long) {
        reservationRepository.deleteById(id)
    }

    fun isDisponible(
        terrainId: Long,
        dateReservation: LocalDate,
        heureDebut: LocalTime,
        heureFin: LocalTime
    ): String {

        if (!terrainRepository.existsById(terrainId)) {
            throw RuntimeException("Terrain not found")
        }

        if (!heureDebut.isBefore(heureFin)) {
            throw RuntimeException("Invalid time")
        }

        val existe = reservationRepository
            .existsByTerrainIdAndDateReservationAndHeureDebutLessThanAndHeureFinGreaterThan(
                terrainId,
                dateReservation,
                heureFin,
                heureDebut
            )

        return if(existe){
            "Réservation déjà existante"
        }else{
            "Réservation disponible"
        }
    }
}