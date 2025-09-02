package ex4

import java.io.File

fun criarEstruturaDeDiretorios(caminhoBase: String) {
    val backupDir = File(caminhoBase, "backup")
    val fotosDir = File(backupDir, "fotos")
    val documentosDir = File(backupDir, "documentos")

    if (documentosDir.mkdirs() && fotosDir.mkdirs()) {
        println("Estrutura de diretórios criada em '${backupDir.path}'.")
    } else {
        println("Falha ao criar a estrutura de diretórios ou ela já existe.")
    }
}

fun gerenciarBackup(caminhoBase: String) {
    val backupDir = File(caminhoBase, "backup")

    if (!backupDir.exists() || !backupDir.isDirectory) {
        println("Diretório de backup não encontrado em '$caminhoBase'.")
        return
    }

    println("\nLista de subdiretórios em '${backupDir.path}':")

    val subdiretorios = backupDir.listFiles { file -> file.isDirectory }
    if (subdiretorios.isNullOrEmpty()) {
        println("nenhum subdiretório fncontrado.")
    } else {
        subdiretorios.forEach { println("- ${it.name}") }
    }

    val arquivoNotas = File(backupDir, "documentos/notas.txt")
    try {
        if (arquivoNotas.createNewFile()) {
            println("\nArquivo '${arquivoNotas.path}' criado com sucesso.")
        } else {
            println("\nArquivo '${arquivoNotas.path}' já existe.")
        }
    } catch (e: Exception) {
        println("Erro ao criar o arquivo: ${e.message}")
    }
}

fun excluirBackup(caminhoBase: String) {
    val backupDir = File(caminhoBase, "backup")

    if (!backupDir.exists()) {
        println("\ndiretório de backup não encontrado para exclusão.")
        return
    }

    if (backupDir.deleteRecursively()) {
        println("\ndiretorio '${backupDir.path}' e seu conteudo foram excluidos.")
    } else {
        println("\nfalha ao excluir o diretorio '${backupDir.path}'.")
    }
}


fun main() {
    val diretorioBase = "src/main/kotlin/ex4/temp_exercicio4";

    File(diretorioBase).mkdir()

    criarEstruturaDeDiretorios(diretorioBase)

    gerenciarBackup(diretorioBase)

    excluirBackup(diretorioBase)

    File(diretorioBase).delete()
}
