package com.batch16.orderservice.domain.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.sql.Timestamp

@Entity
@Table(name = "trx_order")
data class TrxOrderEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(nullable = false)
    var userId: Int,

    @Column(nullable = false)
    var productId: Int,

    @Column(nullable = false)
    var productName: String,

    @Column(nullable = false)
    var price: Long,

    @Column(nullable = false)
    var quantity: Int,

    @Column(nullable = false)
    var totalPrice: Long,

    @Column(nullable = false)
    var orderDate: Timestamp = Timestamp(System.currentTimeMillis())

) : BaseEntity()