package com.devoam27.footbook.controller

import com.devoam27.footbook.entity.Terrain
import com.devoam27.footbook.service.TerrainService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/terrains")
class TerrainController(private val service: TerrainService) {

    @GetMapping
    fun getAll(): ResponseEntity<List<Terrain>> {
        return ResponseEntity.ok(service.getAll())
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Terrain> {
        return ResponseEntity.ok(service.getById(id))
    }

    @PostMapping
    fun create(@RequestBody terrain: Terrain): ResponseEntity<Terrain> {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(terrain))
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody terrain: Terrain
    ): ResponseEntity<Terrain> {
        return ResponseEntity.ok(service.update(id, terrain))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}