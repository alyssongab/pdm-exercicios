package ifam.pdm.ex1

import java.io.File

fun salvarTarefas(tarefas: List<String>, nomeArquivo: String) {
    val arquivo = File(nomeArquivo);

    arquivo.writeText(tarefas.joinToString("\n"));
    println("Tarefas salvas em '$nomeArquivo'.");
}


fun lerTarefas(nomeArquivo: String) {
    val arquivo = File(nomeArquivo);
    if (!arquivo.exists()) {
        println("Arquivo '$nomeArquivo' não encontrado.");
        return;
    }

    println("\nLista de tarefs");
    arquivo.readLines().forEachIndexed { index, tarefa ->
        println("${index + 1}. $tarefa");
    }
}

fun adicionarTarefa(tarefa: String, nomeArquivo: String) {
    val arquivo = File(nomeArquivo);
    arquivo.appendText("\n$tarefa");
    println("$tarefa'adicionada ao arquivo '$nomeArquivo'.");
}

fun main() {
    val nomeArquivo = "src/main/kotlin/ex1/tarefas.txt";
    val tarefasIniciais = listOf(
        "corrida",
        "academia",
        "comida para os gatos"
    );

    salvarTarefas(tarefasIniciais, nomeArquivo);
    lerTarefas(nomeArquivo);
    adicionarTarefa("preparar janta", nomeArquivo);
    lerTarefas(nomeArquivo);
}
