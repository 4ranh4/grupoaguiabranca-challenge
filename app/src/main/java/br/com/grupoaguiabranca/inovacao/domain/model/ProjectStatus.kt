package br.com.grupoaguiabranca.inovacao.domain.model

enum class ProjectStatus(val displayName: String) {
    Planning("Planejamento"),
    Running("Em execução"),
    Validation("Validação"),
    Completed("Concluído"),
    Paused("Pausado"),
    Canceled("Cancelado"),
}
