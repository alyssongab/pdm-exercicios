package ex3

class SenhaInvalidaException(message: String) : IllegalArgumentException(message)

fun validarSenha(senha: String) {
    if (senha.length < 8) {
        throw SenhaInvalidaException("a senha deve ter pelo menos 8 caracteres.")
    }

    if (!senha.any { it.isDigit() }) {
        throw SenhaInvalidaException("a senha deve conter pelo menos um número.")
    }

    println("senha valida!")
}

fun main() {
    println("*** teste de senhas ***");

    try {
        println("\nteste senha curta:");
        validarSenha("curta");
    } catch (e: SenhaInvalidaException) {
        println("-> Erro: ${e.message}");
    }

    try {
        println("\nteste de senha sem numeros':");
        validarSenha("senhasemnumeros");
    } catch (e: SenhaInvalidaException) {
        println("-> Erro: ${e.message}");
    }

    try {
        println("\nteste senha com 1 numero:");
        validarSenha("senhaCom1Numero");
    } catch (e: SenhaInvalidaException) {
        println("-> Erro: ${e.message}");
    }
}
