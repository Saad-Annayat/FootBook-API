package com.devoam27.footbook.service

import com.devoam27.footbook.entity.Terrain
import com.devoam27.footbook.repository.TerrainRepository
import org.springframework.stereotype.Service

@Service
class TerrainService(private val repository: TerrainRepository) {

    fun getAll(): List<Terrain> {
        return repository.findAll()
    }

    fun getById(id: Long): Terrain {
        return repository.findById(id)
            .orElseThrow { RuntimeException("Terrain not found") }
    }

    fun create(terrain: Terrain): Terrain {
        return repository.save(terrain)
    }

    fun update(id: Long, terrain: Terrain): Terrain {
        val oldTerrain = getById(id)
        oldTerrain.nom = terrain.nom
        oldTerrain.adresse = terrain.adresse
        oldTerrain.description = terrain.description
        return repository.save(oldTerrain)
    }

    fun delete(id: Long) {
        repository.deleteById(id)
    }
}