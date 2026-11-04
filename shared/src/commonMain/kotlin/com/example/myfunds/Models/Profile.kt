package com.example.myfunds.Models

import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    val name: String,
    val email: String,
    val phone: String,
    val about: String,
)