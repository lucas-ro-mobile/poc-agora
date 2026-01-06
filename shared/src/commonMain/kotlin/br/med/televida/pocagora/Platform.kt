package br.med.televida.pocagora

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform