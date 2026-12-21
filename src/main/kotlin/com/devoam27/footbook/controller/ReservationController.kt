package com.devoam27.footbook.controller

import com.devoam27.footbook.entity.Reservation
import com.devoam27.footbook.service.ReservationService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.time.LocalTime

@RestController
@RequestMapping("/api/reservations")
class ReservationController(private val service: ReservationService) {

    @GetMapping
    fun getAll(): ResponseEntity<List<Reservation>> {
        return ResponseEntity.ok(service.getAll())
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Reservation> {
        return ResponseEntity.ok(service.getById(id))
    }

    @PostMapping
    fun create(@RequestBody reservation: Reservation): ResponseEntity<Reservation> {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(reservation))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody reservation: Reservation
    ): ResponseEntity<Reservation> {
        return ResponseEntity.ok(service.update(id, reservation))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/disponibilite")
    fun isDisponible(
        @RequestParam terrainId: Long,
        @RequestParam dateReservation: LocalDate,
        @RequestParam heureDebut: LocalTime,
        @RequestParam heureFin: LocalTime
    ): ResponseEntity<Boolean> {

        return ResponseEntity.ok(
            service.isDisponible(
                terrainId,
                dateReservation,
                heureDebut,
                heureFin
            )
        )
    }
}