package com.swagatmali.kmpsampleapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform