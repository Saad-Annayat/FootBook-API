package com.devoam27.footbook.controller

import com.devoam27.footbook.entity.User
import com.devoam27.footbook.repository.UserRepository
import com.devoam27.footbook.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val service: UserService) {

    @GetMapping
    fun getAll(): ResponseEntity<List<User>> {
        return ResponseEntity.ok(service.getAll())
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<User> {
        return ResponseEntity.ok(service.getById(id))
    }

    @PostMapping
    fun create(@RequestBody user: User): ResponseEntity<User> {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(user))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody user: User
    ): ResponseEntity<User> {
        return ResponseEntity.ok(service.update(id, user))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}