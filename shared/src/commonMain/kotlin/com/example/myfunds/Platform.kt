package com.example.myfunds

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
