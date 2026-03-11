package com.batch16.orderservice.service.impl

import com.batch16.orderservice.domain.dto.req.ReqCreateOrderDto
import com.batch16.orderservice.domain.dto.req.ReqReduceStockDto
import com.batch16.orderservice.domain.dto.res.ResCreateOrderDto
import com.batch16.orderservice.domain.dto.res.ResOrderHistoryDto
import com.batch16.orderservice.domain.entity.TrxOrderEntity
import com.batch16.orderservice.exception.GeneralException
import com.batch16.orderservice.rest.ProductServiceClient
import com.batch16.orderservice.service.OrderService
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service

@Service
class OrderServiceImpl(
    private val orderRepository: TrxOrderRepository,
    private val productServiceClient: ProductServiceClient
) : OrderService {

    override fun buyProduct(req: ReqCreateOrderDto, userId: Int): ResCreateOrderDto {
        // 1. Get product dari Product Service
        val product = productServiceClient.getProductById(req.productId).body?.data
            ?: throw GeneralException(HttpStatus.NOT_FOUND, "Product with id ${req.productId} not found")

        // 2. Cek stock
        if (product.stock < req.quantity) {
            throw GeneralException(HttpStatus.BAD_REQUEST, "Insufficient stock")
        }

        // 3. Hitung total price
        val totalPrice = product.price * req.quantity

        // 4. Simpan order
        val order = TrxOrderEntity(
            userId = userId,
            productId = product.productId,
            productName = product.name,
            price = product.price,
            quantity = req.quantity,
            totalPrice = totalPrice
        )
        order.createdBy = userId.toString()
        val savedOrder = orderRepository.save(order)

        // 5. Kurangi stock via Feign
        productServiceClient.reduceStock(req.productId, ReqReduceStockDto(req.quantity))

        return ResCreateOrderDto(
            orderId = savedOrder.id!!,
            productName = savedOrder.productName,
            price = savedOrder.price,
            quantity = savedOrder.quantity,
            totalPrice = savedOrder.totalPrice,
            orderDate = savedOrder.orderDate
        )
    }

    override fun getOrderHistory(userId: Int): List<ResOrderHistoryDto> {
        return orderRepository.findByUserId(userId).map { order ->
            ResOrderHistoryDto(
                orderId = order.id!!,
                productName = order.productName,
                price = order.price,
                quantity = order.quantity,
                totalPrice = order.totalPrice,
                orderDate = order.orderDate
            )
        }
    }
}