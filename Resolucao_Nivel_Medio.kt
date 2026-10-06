fun main() {
    val biografia: String? = null
    
    // Uso da chamada segura (?.) com o Operador Elvis (?:) para fallback em 0
    val totalCaracteres = biografia?.length ?: 0
    
    println("Quantidade de caracteres na bio: $totalCaracteres")
}