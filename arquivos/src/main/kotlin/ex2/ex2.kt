package ifam.pdm.ex2

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File


@Serializable
data class ConfiguracaoUsuario(
    val nome: String,
    val idioma: String,
    val tema: String
)


fun salvarConfiguracao(configuracao: ConfiguracaoUsuario, nomeArquivo: String) {

    val jsonFormatado = Json;

    val jsonString = jsonFormatado.encodeToString(configuracao);

    File(nomeArquivo).writeText(jsonString);
    println("Configuração salva em '$nomeArquivo'.");
    println(jsonString);
}

fun lerConfiguracao(nomeArquivo: String): ConfiguracaoUsuario? {
    val arquivo = File(nomeArquivo);
    if (!arquivo.exists()) {
        println("$nomeArquivo nao encontrado.");
        return null;
    }

    try {
        val jsonString = arquivo.readText();
        val configuracao = Json.decodeFromString<ConfiguracaoUsuario>(jsonString);
        return configuracao;
    } catch (e: Exception) {
        println("Erro ao ler ou desserializar o arquivo: ${e.message}");
        return null;
    }
}

fun main() {
    val nomeArquivo = "src/main/kotlin/ex2/config.json";

    val cfg = ConfiguracaoUsuario(
        nome = "alysson",
        idioma = "pt-BR",
        tema = "escuro"
    );

    salvarConfiguracao(cfg, nomeArquivo);

    println("\nConfiguracao do arquivo");
    val configLida = lerConfiguracao(nomeArquivo);

    if (configLida != null) {
        println("\n--- Configurações Lidas ---");
        println("Nome: ${configLida.nome}");
        println("Idioma: ${configLida.idioma}");
        println("Tema: ${configLida.tema}");
    }
}

