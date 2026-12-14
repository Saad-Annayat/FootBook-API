package com.devoam27.footbook.service

import com.devoam27.footbook.entity.User
import com.devoam27.footbook.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val repository: UserRepository) {

    fun getAll(): List<User> {
        return repository.findAll()
    }

    fun getById(id: Long): User {
        return repository.findById(id)
            .orElseThrow { RuntimeException("User not found") }
    }

    fun create(user: User): User {
        return repository.save(user)
    }

    fun update(id: Long, user: User): User {
        val oldUser = getById(id)
        oldUser.nom = user.nom
        oldUser.email = user.email
        oldUser.password = user.password
        return repository.save(oldUser)
    }

    fun delete(id: Long) {
        repository.deleteById(id)
    }
}