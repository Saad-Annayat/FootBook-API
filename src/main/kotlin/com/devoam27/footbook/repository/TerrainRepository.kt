package com.devoam27.footbook.repository

import com.devoam27.footbook.entity.Terrain
import org.springframework.data.jpa.repository.JpaRepository

interface TerrainRepository : JpaRepository<Terrain, Long>