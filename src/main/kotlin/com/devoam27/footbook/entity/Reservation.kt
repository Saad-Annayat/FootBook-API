package com.devoam27.footbook.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalTime
import java.time.LocalDateTime

@Entity
@Table(name = "reservations")
class Reservation(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var dateReservation: LocalDate = LocalDate.now(),

    var heureDebut: LocalTime = LocalTime.of(16, 0),

    var heureFin: LocalTime = LocalTime.of(17, 0),

    var statut: String = "EN_ATTENTE",

    var modePaiement: String = "SUR_PLACE",

    var dateCreation: LocalDateTime = LocalDateTime.now(),

    var dateExpiration: LocalDateTime? = null,

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User? = null,

    @ManyToOne
    @JoinColumn(name = "terrain_id")
    var terrain: Terrain? = null
)