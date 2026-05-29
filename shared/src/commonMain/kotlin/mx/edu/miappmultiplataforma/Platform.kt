package mx.edu.miappmultiplataforma

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform