package com.example.zd5_laptev.data

//модель данных маркетплейса
data class Marketplace(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val deliverySpeed: String,
    val rating: String,
    val commission: String,
    val supportPhone: String
)
