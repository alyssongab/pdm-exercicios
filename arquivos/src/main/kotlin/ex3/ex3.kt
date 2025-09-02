package ex3

import java.io.File
import java.io.IOException

fun salvarCabecalho(nomeArquivo: String) {
    val cabecalho = byteArrayOf(0x4B, 0x4F, 0x54, 0x4C, 0x4E);

    try {
        File(nomeArquivo).writeBytes(cabecalho);
        println("cabeçalho salvo '$nomeArquivo'.");
    } catch (e: IOException) {
        println("erro ao salvar o arquivo: ${e.message}");
    }
}

fun verificarCabecalho(nomeArquivo: String): Boolean {
    val cabecalhoEsperado = byteArrayOf(0x4B, 0x4F, 0x54, 0x4C, 0x4E);
    val arquivo = File(nomeArquivo);

    if (!arquivo.exists()) {
        println("$nomeArquivo nao encontrado.");
        return false;
    }

    try {
        val bytesLidos = arquivo.readBytes();
        val valido = bytesLidos.contentEquals(cabecalhoEsperado);

        if (valido) {
            println("verificacao de cabecalho ok: arquivo valido");
        } else {
            println("verificacao de cabecalho falhou: arquivo corrompido.");
        }
        return valido;
    } catch (e: IOException) {
        println("erro ao ler o arquivo: ${e.message}");
        return false;
    }
}


fun main() {
    val nomeArquivoBinario = "src/main/kotlin/ex3/app.dat";
    salvarCabecalho(nomeArquivoBinario);
    verificarCabecalho(nomeArquivoBinario);
}
