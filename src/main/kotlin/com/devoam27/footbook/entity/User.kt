package com.devoam27.footbook.entity

import jakarta.persistence.*

@Entity
@Table(name = "users")
class User(

    @Id
    @GeneratedValue( GenerationType.IDENTITY)
    var id: Long? = null,

    var nom: String = "",

    var email: String = "",

    var password: String = ""
)