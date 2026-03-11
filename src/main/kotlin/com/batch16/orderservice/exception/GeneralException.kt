package com.batch16.orderservice.exception

import org.springframework.http.HttpStatus

class GeneralException(
    val httpStatus: HttpStatus,
    override val message: String
): RuntimeException(message){
}