package br.com.grupoaguiabranca.inovacao.domain.model

enum class UserRole(val displayName: String, val description: String) {
    Operator(
        displayName = "Operador",
        description = "Registra dores, oportunidades e acompanha suas ideias.",
    ),
    Manager(
        displayName = "Gestor",
        description = "Prioriza ideias, aprova iniciativas e acompanha projetos.",
    ),
    Leader(
        displayName = "Liderança",
        description = "Define estratégias e acompanha valor gerado pela inovação.",
    ),
}
