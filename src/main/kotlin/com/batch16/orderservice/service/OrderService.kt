package com.batch16.orderservice.service

import com.batch16.orderservice.domain.dto.req.ReqCreateOrderDto
import com.batch16.orderservice.domain.dto.res.ResCreateOrderDto
import com.batch16.orderservice.domain.dto.res.ResOrderHistoryDto

interface OrderService {
    fun buyProduct(req: ReqCreateOrderDto, userId: Int): ResCreateOrderDto
    fun getOrderHistory(userId: Int): List<ResOrderHistoryDto>
}