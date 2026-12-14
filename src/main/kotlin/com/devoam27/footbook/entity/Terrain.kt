package com.devoam27.footbook.entity

import jakarta.persistence.*

@Entity
@Table(name = "terrains")
class Terrain(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var nom: String = "",
    var adresse: String = "",
    var description: String = ""
)