package com.batch16.orderservice.repository

import com.batch16.orderservice.domain.entity.TrxOrderEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface TrxOrderRepository : JpaRepository<TrxOrderEntity, Int> {

    @Query("""
        SELECT o FROM TrxOrderEntity o
        WHERE o.userId = :userId
        AND o.isDelete = false
        ORDER BY o.orderDate DESC
    """, nativeQuery = false)
    fun findByUserId(userId: Int): List<TrxOrderEntity>
}