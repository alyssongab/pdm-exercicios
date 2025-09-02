package ex4
import java.io.File

fun lerDadosDoArquivo(caminho: String): Map<String, String>? {
    val resultado: Result<Map<String, String>> = runCatching {

        val linhas = File(caminho).readLines();

        linhas.associate { linha ->
            val (chave, valor) = linha.split(":", limit = 2);
            chave.trim() to valor.trim();
        }
    }

    return resultado.getOrNull();
}

fun main() {
    val caminhoValido = "src/main/kotlin/ex4/dados.txt";
    val caminhoInvalido = "src/main/kotlin/ex4/arquivo_inexistente.txt";

    val conteudoArquivo = """
        nome:Alysson
        idade:22
        cidade:Manaus
    """.trimIndent();
    File(caminhoValido).writeText(conteudoArquivo);

    println(" -> Teste com um caminho de arquivo válido");
    val dados = lerDadosDoArquivo(caminhoValido);
    if (dados != null) {
        println("dados lidos com sucesso:");
        dados.forEach { (chave, valor) -> println("$chave -> $valor") }
    } else {
        println("erro ao ler os dados do arquivo.")
    }

    println("\n -> Teste com caminho invaliudo ");
    val dadosInvalidos = lerDadosDoArquivo(caminhoInvalido);
    if (dadosInvalidos == null) {
        println("falha ao ler arquivo.");
    } else {
        println("erro");
    }

    // File(caminhoValido).delete();
}
