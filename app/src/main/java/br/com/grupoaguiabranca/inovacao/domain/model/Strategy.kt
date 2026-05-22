package br.com.grupoaguiabranca.inovacao.domain.model

data class Strategy(
    val id: String,
    val title: String,
    val description: String,
    val division: BusinessDivision?,
    val active: Boolean = true,
)
