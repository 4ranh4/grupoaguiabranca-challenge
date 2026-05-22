package br.com.grupoaguiabranca.inovacao.domain.model

enum class IdeaStatus(val displayName: String) {
    Submitted("Enviada"),
    InReview("Em análise"),
    Prioritized("Priorizada"),
    Approved("Aprovada"),
    Rejected("Reprovada"),
    ConvertedToProject("Convertida em projeto"),
}
