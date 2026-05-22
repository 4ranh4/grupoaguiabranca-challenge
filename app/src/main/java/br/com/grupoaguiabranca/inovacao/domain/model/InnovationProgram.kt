package br.com.grupoaguiabranca.inovacao.domain.model

enum class InnovationProgram(val displayName: String, val description: String) {
    ImovaSe(
        displayName = "Imova-se",
        description = "Ideias com potencial ainda em desenvolvimento.",
    ),
    Demoday(
        displayName = "Demoday",
        description = "Projetos que saíram do papel e já demonstram resultados.",
    ),
    PremioInovacao(
        displayName = "Prêmio Inovação Águia Branca",
        description = "Reconhecimento anual para iniciativas de alto impacto.",
    ),
}
