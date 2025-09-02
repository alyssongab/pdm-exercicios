package ex5

import java.io.File

fun main() {
    val nomeArquivo = "src/main/kotlin/ex5/meu_texto.txt";
    val linhas = mutableListOf<String>();

    println("digite várias linhas de texto. Digite 'OK' para terminar");

    while (true) {
        val linha = readlnOrNull();

        if (linha == null || linha.equals("OK", ignoreCase = true)) {
            break;
        }
        linhas.add(linha);
    }

    try {
        File(nomeArquivo).writeText(linhas.joinToString("\n"));
        println("\ntexto salv em '$nomeArquivo'.");
    } catch (e: Exception) {
        println("erro ao salvar o arquivo: ${e.message}");
        return;
    }

    println("\nConteudo de: '$nomeArquivo' ---");
    try {
        val conteudoLido = File(nomeArquivo).readText();
        println(conteudoLido);
    } catch (e: Exception) {
        println("erro ao ler o arquivo: ${e.message}");
    }
}
