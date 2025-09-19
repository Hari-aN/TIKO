package org.harian.cmp_project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform