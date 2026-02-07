import com.ansiflow.parser.AnsiParser

fun main() {
    val parser = AnsiParser()
    val text = "\u001b[31mERROR\u001b[0m \u001b[32mcode\u001b[33m:\u001b[0m0"
    
    println("Input text: $text")
    println("Input bytes: ${text.toByteArray().joinToString(" ") { "%02x".format(it) }}")
    
    val tokens = parser.parse(text)
    println("\nParsed ${tokens.size} tokens:")
    tokens.forEach { token ->
        println("  Text: '${token.text}' | FG: ${token.foreground} | BG: ${token.background}")
    }
}
