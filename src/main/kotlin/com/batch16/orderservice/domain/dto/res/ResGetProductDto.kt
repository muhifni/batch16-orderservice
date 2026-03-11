package com.batch16.orderservice.domain.dto.res

data class ResGetProductDto(
    val productId: Int,
    val name: String,
    val price: Long,
    val stock: Int
)