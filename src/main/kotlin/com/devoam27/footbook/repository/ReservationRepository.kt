package com.devoam27.footbook.repository

import com.devoam27.footbook.entity.Reservation
import org.springframework.data.jpa.repository.JpaRepository

interface ReservationRepository : JpaRepository<Reservation, Long>