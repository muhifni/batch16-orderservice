package com.batch16.orderservice.domain.dto.req

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull

data class ReqCreateOrderDto(
    @field:NotNull(message = "productId is required")
    val productId: Int,

    @field:NotNull(message = "quantity is required")
    @field:Min(value = 1, message = "quantity must be at least 1")
    val quantity: Int
)