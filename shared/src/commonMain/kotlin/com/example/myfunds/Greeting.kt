package com.example.myfunds

class Greeting {
    private val platform = getPlatform()

    fun greet(): String = sayHello(platform.name)
}
