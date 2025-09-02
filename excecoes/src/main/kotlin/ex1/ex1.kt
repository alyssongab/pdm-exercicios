package ex1

import java.lang.NumberFormatException

fun lerIdade() {
    print("digite a sua idade: ");
    val entrada = readLine();

    try {
        val idade = entrada?.toInt();
        if (idade != null) {
            println("sua idade: $idade")
        } else {
            println("nenhum valor fornecido.");
        }
    } catch (e: NumberFormatException) {
        println("valor informado não é um número válido. por favor, digite apenas números.");
    }
}

fun main() {
    println("teste entrada de dados");
    lerIdade();
}
