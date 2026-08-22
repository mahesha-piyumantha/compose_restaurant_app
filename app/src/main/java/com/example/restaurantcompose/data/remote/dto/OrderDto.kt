package com.example.restaurantcompose.data.remote.dto

data class OrderLineDto(val itemName: String, val quantity: Int)
data class OrderRequestDto(val menuDTO: List<OrderLineDto>)

data class OrderRecordDto(
    val orderID: Int,
    val itemName: String,
    val quantity: Int,
    val itemPrice: Double,
    val totalPrice: Double,
    val masterID: Int
)

data class OrderResponseDto(val fullorder: List<OrderRecordDto>, val grandTotal: Double)

data class DeleteSingleOrderResponseDto(val message: String, val orderexits: OrderRecordDto)
data class DeleteMasterOrderResponseDto(val message: String)