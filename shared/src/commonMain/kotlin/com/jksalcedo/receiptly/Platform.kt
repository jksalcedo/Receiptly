package com.jksalcedo.receiptly

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform