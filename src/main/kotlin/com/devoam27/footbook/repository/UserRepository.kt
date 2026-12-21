package com.devoam27.footbook.repository

import com.devoam27.footbook.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long>{
    fun existsByEmail(email: String): Boolean
}
