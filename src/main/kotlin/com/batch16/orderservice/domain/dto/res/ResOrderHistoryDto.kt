package com.batch16.orderservice.domain.dto.res

import java.sql.Timestamp

data class ResOrderHistoryDto(
    val orderId: Int,
    val productName: String,
    val price: Long,
    val quantity: Int,
    val totalPrice: Long,
    val orderDate: Timestamp
)