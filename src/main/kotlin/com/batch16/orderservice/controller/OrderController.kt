package com.batch16.orderservice.controller

import com.batch16.orderservice.domain.BaseResponse
import com.batch16.orderservice.domain.dto.req.ReqCreateOrderDto
import com.batch16.orderservice.domain.dto.res.ResCreateOrderDto
import com.batch16.orderservice.domain.dto.res.ResOrderHistoryDto
import com.batch16.orderservice.service.OrderService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/order")
class OrderController(
    private val orderService: OrderService
) {
    @PostMapping
    fun buyProduct(
        @RequestHeader("X-USER-ID") userId: Int,
        @Valid @RequestBody req: ReqCreateOrderDto
    ): ResponseEntity<BaseResponse<ResCreateOrderDto>> {
        return ResponseEntity(
            BaseResponse(
                message = "Success buy product",
                data = orderService.buyProduct(req, userId),
                status = 201
            ),
            HttpStatus.CREATED
        )
    }

    @GetMapping("/history")
    fun getOrderHistory(
        @RequestHeader("X-USER-ID") userId: Int
    ): ResponseEntity<BaseResponse<List<ResOrderHistoryDto>>> {
        return ResponseEntity.ok(
            BaseResponse(
                message = "Success get order history",
                data = orderService.getOrderHistory(userId)
            )
        )
    }
}