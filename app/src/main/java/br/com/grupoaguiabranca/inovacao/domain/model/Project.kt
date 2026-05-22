package br.com.grupoaguiabranca.inovacao.domain.model

data class Project(
    val id: String,
    val title: String,
    val sourceIdeaTitle: String,
    val division: BusinessDivision,
    val responsible: String,
    val status: ProjectStatus,
    val investment: Double,
    val expectedReturn: Double,
    val costReduction: Double,
    val productivityGain: Int,
    val progress: Int,
)
