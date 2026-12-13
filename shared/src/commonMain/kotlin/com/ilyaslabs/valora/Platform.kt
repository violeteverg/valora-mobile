package com.ilyaslabs.valora

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
