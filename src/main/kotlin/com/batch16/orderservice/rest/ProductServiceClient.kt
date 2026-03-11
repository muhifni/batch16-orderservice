package com.batch16.orderservice.rest

import com.batch16.orderservice.domain.BaseResponse
import com.batch16.orderservice.domain.dto.req.ReqReduceStockDto
import com.batch16.orderservice.domain.dto.res.ResGetProductDto
import org.springframework.cloud.openfeign.FeignClient
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody

@FeignClient(name = "productmanagementservice")
interface ProductServiceClient {

    @GetMapping("/product-management/api/product/{id}")
    fun getProductById(
        @PathVariable id: Int
    ): ResponseEntity<BaseResponse<ResGetProductDto>>

    @PutMapping("/product-management/api/product/{id}/reduce-stock")
    fun reduceStock(
        @PathVariable id: Int,
        @RequestBody req: ReqReduceStockDto
    ): ResponseEntity<BaseResponse<Any>>
}