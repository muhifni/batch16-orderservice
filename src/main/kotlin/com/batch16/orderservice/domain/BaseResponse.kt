package com.batch16.orderservice.domain

data class BaseResponse<T>( //T merupakan tipe data generik (fleksibel)
    val message: String,
    val status: Int = 200,
    val success: Boolean = true,
    val data: T? = null
)