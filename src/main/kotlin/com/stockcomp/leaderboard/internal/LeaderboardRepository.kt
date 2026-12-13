package com.stockcomp.leaderboard.internal

import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface LeaderboardRepository : JpaRepository<Leaderboard, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT leaderboard FROM Leaderboard leaderboard")
    fun findAllForUpdate(): List<Leaderboard>
}
